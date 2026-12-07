package org.mvnsearch.plugins.just.lang.psi

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.project.guessProjectDir
import com.intellij.openapi.util.io.FileUtil
import com.intellij.openapi.util.text.StringUtil
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiFile
import com.intellij.psi.PsiManager
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.util.SystemProperties
import org.mvnsearch.plugins.just.lang.JustLanguage
import org.mvnsearch.plugins.just.parseRecipeName

class JustFile(viewProvider: FileViewProvider?) : PsiFileBase(viewProvider!!, JustLanguage) {
    override fun getFileType() = JustFileType
    override fun toString() = "Justfile"


    fun findRecipeElement(recipe: String, visited: MutableSet<VirtualFile> = mutableSetOf()): JustRecipeStatement? {
        // guard against circular imports
        originalFile.virtualFile?.let {
            if (!visited.add(it)) return null
        }
        val currentRecipes = this.children
            .filterIsInstance<JustRecipeStatement>()
            .firstOrNull {
                val recipeName = it.recipeName.text
                recipeName == recipe || recipeName == "@${recipe}"
            }

        if (currentRecipes != null) {
            return currentRecipes
        }

        parseIncludedFiles().forEach { file ->
            val recipeElement = file.findRecipeElement(recipe, visited)
            if (recipeElement != null) {
                return recipeElement
            }
        }

        return null
    }

    fun findVariableElement(
        variableName: String,
        visited: MutableSet<VirtualFile> = mutableSetOf()
    ): JustVariableStatement? {
        // guard against circular imports
        originalFile.virtualFile?.let {
            if (!visited.add(it)) return null
        }
        val currentVariables = this.children
            .filterIsInstance<JustVariableStatement>()
            .firstOrNull {
                it.variable.text == variableName
            }
        if (currentVariables != null) {
            return currentVariables
        }
        return null
    }


    fun findAllRecipes(): List<String> {
        return this.children
            .filterIsInstance<JustRecipeStatement>()
            .map {
                it.recipeName.text.replace("@", "")
            }.toList()
    }

    fun isBashAlike(): Boolean {
        val shellItem = this.children
            .filterIsInstance<JustSetStatement>().firstOrNull {
                it.setting.text == "shell"
            } ?: return true
        // shell := ["bash", "-c"], take the first element and compare its basename
        val command = shellItem.setStatementValue?.stringList?.textItemList?.firstOrNull()?.text ?: return true
        val program = command.trimStart('x', 'f').trim('"', '\'').trim()
            .substringAfterLast('/').substringAfterLast('\\')
            .removeSuffix(".exe")
        return program in BASH_ALIKE_SHELLS
    }

    fun hasShellConfig(): Boolean {
        return this.children
            .filterIsInstance<JustSetStatement>().any {
                it.setting.text == "shell" || it.setting.text == "windows-shell" || it.setting.text == "script-interpreter"
            }
    }

    fun isSQLAlike(): Boolean {
        val shellItem = this.children
            .filterIsInstance<JustSetStatement>().firstOrNull() {
                it.setting.text == "shell"
            }
        return shellItem?.text?.contains("duckdb") ?: false
    }

    fun getExportedVariables(): List<String> {
        return this.children
            .filterIsInstance<JustExportStatement>()
            .map { it.exportName.text }
            .toList()
    }

    fun getUserDefinedFunctions(): List<String> {
        return this.children
            .filterIsInstance<JustFunctionStatement>()
            .map { it.functionDeclName.text }
            .toList()
    }

    fun parseMetadata(loadDotenv: Boolean): JustfileMetadata {
        val justfileMetadata = JustfileMetadata()
        text.lines().forEach { line ->
            if (!line.startsWith("#")) {  //skip comments
                if (line.startsWith("export ") && line.contains(":=")) { //export
                    val variable = line.substring(7, line.indexOf(":=")).trim()
                    justfileMetadata.envVariables.add(variable)
                } else if (line.startsWith("set ")) { //set
                    if (line.contains("dotenv-load")) {
                        justfileMetadata.dotenvLoad = line.contains("dotenv-load") && !line.contains("false")
                    } else if (line.contains("export")) {
                        justfileMetadata.variablesExported = !line.contains("false")
                    }
                } else if (line.startsWith("alias ") && line.contains(":=")) {
                    val aliasRecipeName = line.substring(6, line.indexOf(":=")).trim()
                    justfileMetadata.recipes.add(aliasRecipeName)
                } else if (!(line.startsWith(" ") || line.startsWith("\t")) && line.contains(":")) { //recipe or variable
                    if (line.contains(":=")) { // variable or function
                        val variable = line.substring(0, line.indexOf(":=")).trim()
                        if (variable.contains("(")) {
                            val functionName = variable.substring(0, variable.indexOf("(")).trim()
                            justfileMetadata.userDefinedFunctions.add(functionName)
                        } else {
                            justfileMetadata.variables.add(variable)
                        }
                    } else { // recipe
                        justfileMetadata.recipes.add(parseRecipeName(line))
                    }
                }
            }
        }
        if (justfileMetadata.variablesExported) {
            justfileMetadata.envVariables.addAll(justfileMetadata.variables)
            justfileMetadata.variables.clear()
        }
        if (loadDotenv && justfileMetadata.dotenvLoad) {
            val projectDir = project.guessProjectDir()
            projectDir?.findChild(".env")?.let {
                val envFile = PsiManager.getInstance(project).findFile(projectDir.findChild(".env")!!)!!
                envFile.text.lines().forEach { line ->
                    if (!line.startsWith("#") && line.contains("=")) {
                        val variable = line.substring(0, line.indexOf('='))
                        justfileMetadata.envVariables.add(variable)
                    }
                }
            }
        }

        justfileMetadata.imports.addAll(parseIncludedFiles())

        return justfileMetadata
    }

    fun parseIncludedFiles(): List<JustFile> {
        val includedFiles = mutableListOf<JustFile>()
        val importStatements = PsiTreeUtil.getChildrenOfType(this, JustImportStatement::class.java)

        importStatements?.forEach { importStatement ->
            if (importStatement.justfilePath?.importPath != null) {
                val importPath = StringUtil.unquoteString(importStatement.justfilePath?.importPath?.text ?: "")
                if (importPath != "") {
                    val resolvedFile = resolveImportPathToFile(importPath)
                    if (resolvedFile is JustFile) {
                        includedFiles.add(resolvedFile)
                    }
                }
            }
        }

        return includedFiles
    }

    /**
     * Find the `mod` statement with the given name, in this file or its imported files.
     */
    fun findModStatement(modName: String, visited: MutableSet<VirtualFile> = mutableSetOf()): JustModStatement? {
        originalFile.virtualFile?.let {
            if (!visited.add(it)) return null
        }
        PsiTreeUtil.getChildrenOfType(this, JustModStatement::class.java)
            ?.firstOrNull { it.modName?.text == modName }
            ?.let { return it }
        parseIncludedFiles().forEach { file ->
            file.findModStatement(modName, visited)?.let { return it }
        }
        return null
    }

    /**
     * Resolve the module file of a `mod` statement declared in this file.
     * `mod foo` searches foo.just, foo/mod.just, foo/justfile and foo/.justfile;
     * `mod foo 'path'` uses the path, or the same candidates inside it if the path is a directory.
     */
    fun resolveModFile(modStatement: JustModStatement): JustFile? {
        val modName = modStatement.modName?.text ?: return null
        val parentDir = originalFile.virtualFile?.parent ?: return null
        val modPath = modStatement.modPath?.text?.let { StringUtil.unquoteString(it) }
        if (modPath.isNullOrBlank()) {
            val candidates = listOf("$modName.just") + MOD_FILE_NAMES.map { "$modName/$it" }
            return candidates.firstNotNullOfOrNull { path ->
                parentDir.findFileByRelativePath(path)?.let { toJustFile(it) }
            }
        }
        val target = resolvePath(parentDir, modPath) ?: return null
        if (target.isDirectory) {
            return MOD_FILE_NAMES.firstNotNullOfOrNull { name -> target.findChild(name)?.let { toJustFile(it) } }
        }
        return toJustFile(target)
    }

    private fun toJustFile(file: VirtualFile): JustFile? {
        if (file.isDirectory) return null
        return PsiManager.getInstance(project).findFile(file) as? JustFile
    }

    private fun resolveImportPathToFile(importPath: String): PsiFile? {
        if (importPath.isBlank()) {
            return null
        }

        val parentDir = originalFile.virtualFile?.parent ?: return null
        return resolvePath(parentDir, importPath)?.let { PsiManager.getInstance(project).findFile(it) }
    }

    /**
     * Resolve an import/mod path: `~/...` is relative to the user home, absolute paths (`/...`, `C:\...`)
     * are looked up directly, others are relative to the directory of this file.
     */
    private fun resolvePath(parentDir: VirtualFile, path: String): VirtualFile? {
        val normalized = FileUtil.toSystemIndependentName(path)
        val absolutePath = when {
            normalized == "~" || normalized.startsWith("~/") -> FileUtil.toSystemIndependentName(SystemProperties.getUserHome()) + normalized.substring(
                1
            )

            FileUtil.isAbsolute(normalized) -> normalized
            else -> return parentDir.findFileByRelativePath(normalized)
        }
        return LocalFileSystem.getInstance().findFileByPath(absolutePath)
    }

    companion object {
        private val BASH_ALIKE_SHELLS = setOf("sh", "bash", "zsh", "dash", "fish")
        private val MOD_FILE_NAMES = listOf("mod.just", "justfile", "Justfile", ".justfile", ".Justfile")
    }
}


class JustfileMetadata {
    val recipes = mutableListOf<String>()
    val variables = mutableListOf<String>()
    val userDefinedFunctions = mutableListOf<String>()
    val envVariables = mutableListOf<String>()
    val imports = mutableListOf<JustFile>()
    var dotenvLoad = false
    var variablesExported = false
}
