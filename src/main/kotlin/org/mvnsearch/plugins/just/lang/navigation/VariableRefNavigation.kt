package org.mvnsearch.plugins.just.lang.navigation

import com.intellij.navigation.DirectNavigationProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.util.elementType
import org.mvnsearch.plugins.just.lang.psi.JustFile
import org.mvnsearch.plugins.just.lang.psi.JustTypes

@Suppress("UnstableApiUsage")
class VariableRefNavigation : DirectNavigationProvider {
    val variableNameRegex = Regex("([a-zA-Z_][a-zA-Z0-9_-]*)")
    override fun getNavigationElement(element: PsiElement): PsiElement? {
        if (element.elementType == JustTypes.RECIPE_PARAM_VALUE) {
            val paramValue = element.text
            if (variableNameRegex.matches(paramValue)) {
                val justFile = element.containingFile as? JustFile ?: return null
                val target = justFile.findVariableElement(paramValue)
                if (target != null) {
                    return target
                }
            }
        }
        return null
    }

}
