<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# jetbrains-just-plugin Changelog

## Unreleased

## 0.6.61 - 2026-12-18

### Added

- Add `[dotenv(path=".env")]` attribute support

## 0.6.60 - 2026-12-07

### Added

- Highlight variable name as param value
- Add navigation support for variable name as param value

## 0.6.59 - 2026-11-18

### Fixed

- Add new Justfile in `Shift+Insert`/`Command+N` popup menu
- Enhanced tool window w/ module support

## 0.6.58 - 2026-11-05

### Fixed

- Add icons for dark theme

## 0.6.57 - 2026-11-04

### Fixed

- Hide private recipes and empty Justfiles from tree view tool window
- Triple-quoted (indented) strings rejected as attribute arguments

## 0.6.56 - 2026-10-29

### Added

- Add `eager` keyword: `eager name := "xxxx"`

### Fixed

- Fix some bugs reported by LLM

## 0.6.55 - 2026-08-09

### Added

- Add a group node for recipes in Just toolwindow

## 0.6.54 - 2026-07-29

### Added

- Add `[timestamp]` attribute

## 0.6.53 - 2026-07-10

### Fixed

- Fix `[arg("package", min=2, max=5)]` syntax error

## 0.6.52 - 2026-07-04

### Added

- Add `indentation` setting: `set indentation :="  "`
- Parameter default value as an empty list: `hello: name=[]`
- List literal support enhancement
- Fix some bugs for conditional check

## 0.6.51 - 2026-07-01

### Added

- Add gutter icon for attribute: os icons, argument icon
- Add f-string support for attribute expression
- Add backtick string for the attribute expression
- Add code completion for `cache` attribute

## 0.6.50 - 2026-06-25

### Added

- Add `set minimum-version := "1.53.0"` setting

## 0.6.49 - 2026-06-24

### Added

- Add `[continue]` attribute
- Add `set dotenv-command := ''` support
- Optimize code completion for settings completion
- Fix error of `just fmt does not respond after 30 seconds`

## 0.6.48 - 2026-06-20

### Added

- Add the params input dialog to run a recipe

## 0.6.47 - 2026-06-18

### Added

- Add Justfile tool Window support: load Justfiles into task tree, and support Markdown files (README.md, AGENTS.md,
  CLAUDE.md).
- Fix `[arg('bar', long)]`

## 0.6.46 - 2026-06-16

### Added

- Add mapped dependency support: `build target *platform: *(compile target *platform)`
- Markdown justfile support: you can run recipe from Markdown file now.

## 0.6.45 - 2026-06-08

### Added

- Add `set lists` setting
- Add list literals `[env("ADMIN", ["Libing", "Chen"])]` in attribute

## 0.6.44 - 2026-06-08

### Added

- Add `[shell]` attribute
- Add `set default-script := true`
- Add `set default-list := true`

## 0.6.43 - 2026-05-25

### Added

- Making shell code checks more robust for syntax highlighting

## 0.6.42 - 2026-05-08

### Added

- Allow attribute to take expression: `[env("VAR_NAME", "{{var_value}}")]` or `[working-directory("{{path_value}}")]`
- High lighting for expression in attribute
- Compatible with JetBrains 2026.2

## 0.6.41 - 2026-05-02

### Added

- Add `set no-cd` setting

## 0.6.40 - 2026-04-22

### Fixed

- Fixed function declaration with spaces in
  params: [#76](https://github.com/linux-china/jetbrains-just-plugin/issues/76)

## 0.6.39 - 2026-04-22

### Added

- Add attributes: `[netbsd]` and `[android]`

## 0.6.38 - 2026-04-08

### Added

- Add icon for user defined functions
- Code completion for shell raw string: `'{{ <caret> }}'`

## 0.6.37 - 2026-04-06

### Added

- Fix function name completion in code block
- Add User-defined function support: `hello(name) := f"Hello, {{ name }}!"`

```
set unstable

hello(name) := f"Hello, {{ name }}!"

foo:
  echo '{{ hello("World") }}'
```

## 0.6.36 - 2026-03-13

### Added

- Add sub module dependency support: `baz: foo::bar`
- Add guards setting support: `set guards`

## 0.6.35 - 2026-02-11

### Added

- Add env attribute support: set environment variables for recipe by `[env(ENV_VAR, VALUE)]`

## 0.6.34 - 2025-12-21

### Added

- Compatible with JetBrains 2026.1

## 0.6.33 - 2025-12-17

### Added

- Add `unexport` statement support
- [Parenthesized expressions (multiple lines)](https://just.systems/man/en/multi-line-constructs.html#outside-recipe-bodies)
  support

## 0.6.32 - 2025-12-16

### Added

- Add `PROJECT_DIR` env variable to project's base dir (IDE only): `echo ${PROJECT_DIR}` or
  `set working-directory :=  x'${PROJECT_DIR}'`

## 0.6.31 - 2025-12-11

### Added

- `[arg('n', pattern='\d+')]` attribute support
- Adjust attribute name parser and add highlight for attribute name

## 0.6.30 - 2025-12-08

### Fixed

- Fix script with params: such as `[script('duckdb', '-f')]`
- Fix bash injection with SQL: code started with `select`, `update`, `insert`, `delete`.
- Language injection enhancement for code block

## 0.6.29 - 2025-12-07

### Fixed

- Add format strings support: `message := f'Hello, {{name}}!'`

## 0.6.28 - 2025-12-06

### Added

- Add format strings support: `message := f'Hello, {name}!'`
- Highlight variables in format string

## 0.6.27 - 2025-11-20

### Fixed

- Wrong SQL language injection for code block
- Fix rename input validation for recipe name

## 0.6.26 - 2025-11-05

### Added

- Add deno icon for shebang

### Fixed

- RuntimeExceptionWithAttachments: Read access is allowed from inside read-action only #66

## 0.6.25 - 2025-10-31

### Added

- Change run icon for default recipe: easy to recognize
- Add icon for shell `set shell := ["nu", "-c"]`: Shell, Python, Ruby, Bun, Nushell etc.
- Add icon for shebang `#!/usr/bin/env python3`: Shell, Python, Ruby, Bun, Nushell etc.
- Add `SQL` injection for DuckDB: `set shell := ['duckdb', 'demo.db', '-c']`

## 0.6.24 - 2025-10-28

### Fixed

- Fix mod file resolve problem: support `foo.just`, `foo/mod.just`, `foo/Justfile` etc.

## 0.6.23 - 2025-10-28

### Added

- Use `Justfile` instead of `justfile` because some LLMs use `Justfile` by default.
- Add name and path navigation for `mod` to
  fix [Go to definition for modules](https://github.com/linux-china/jetbrains-just-plugin/issues/67)

## 0.6.22 - 2025-09-16

### Added

- Fix `Read access is allowed from inside read-action only`
- Make "set" completion distinguish shell vs. windows-shell

## 0.6.21 - 2025-09-16

### Added

- Compatible with JetBrains Platform 202.3

## 0.6.20 - 2025-09-10

### Added

- Add `JUST_EXECUTABLE` env variable and `JUST_EXECUTABLE` path variable to locate `just` binary
- Fix path concatenation in a code block #61
- Fix attribute completion
- Add `default` attribute

## 0.6.18 - 2025-07-14

### Fixed

- Compatible with JetBrains IDE 2025.2
- Add `[metadata]` and `[parallel]` support
- Add `dotenv-override` setting
- Add `\"` escape support for String

## 0.6.17 - 2025-06-15

### Fixed

- add `--unsorted` for available recipes
- Compatible with JetBrains IDE 2025.1

## 0.6.16 - 2025-04-17

### Fixed

- Add `JUST_SH_PATH` from `Settings -> Path Variables` to run a recipe with custom PATH

## 0.6.15 - 2025-04-08

### Fixed

- Fixed syntax error for` *$ARGS` param name

## 0.6.14 - 2025-04-05

### Fixed

- Fix x-string for recipe attribute
- Fix WSL working directory problem

## 0.6.13 - 2025-03-24

### Added

- Add submodule support in alias: `alias baz := foo::bar`

## 0.6.12 - 2025-02-08

### Added

- Rewrite lexer for conditional block: **nested conditional block Not Supported now**, please use two expressions
  instead
- Adjust native environment variables dialog to set recipe's env
- Add multi attributes as a single line support: `[no-cd, private]`
- Disable auto format if `# @formatter:off` found

## 0.6.11 - 2025-01-17

### Added

- Compatible with JetBrains IDE 2025.1

## 0.6.10 - 2025-01-08

### Added

- Shell highlight for param in quotation mark style: `echo "{{NICK}}"` or `echo '{{NICK}}'`

## 0.6.9 - 2025-01-05

### Added

- Add `venv` live template for Python project with virtualenv
- Add `node` live template for Node.js project
- Add global search for recipe name navigation [#41](https://github.com/linux-china/jetbrains-just-plugin/issues/41)

### Fixed

- Fix region folding problem [#38](https://github.com/linux-china/jetbrains-just-plugin/issues/38)

## 0.6.8 - 2024-11-04

### Added

- Add macro support for Just run configuration: recipe args could
  be [macros](https://www.jetbrains.com/help/idea/built-in-macros.html).

### Fixed

- Fix just formatter long-running issue

## 0.6.7 - 2024-11-01

### Added

- Shell language injection with exported variable names: `export foo := 'hello'` or `hello $foo:`
- Add `&&` and `||` for logical operators : `foo := '' || 'goodbye'`
- Add folding support for custom-defined regions [#38](https://github.com/linux-china/jetbrains-just-plugin/issues/38)
- Add [devenv](https://devenv.sh/) support: load just from `{PROJECT_ROOT}/.devenv/profile/bin/just`

### Fixed

- Fix error for inline comment

## 0.6.6 - 2024-10-20

### Fixed

- Support function call as parameter value: `a b=f('a'):`
- Adjust color output to `auto` mode

## 0.6.5 - 2024-10-17

### Added

- Highlight for x-string(shell expanded): `home_bin := x"${HOME}/bin`
- inlay hints for recipe param and backtick

## 0.6.4 - 2024-10-15

### Fixed

- `import` and `export` could be recipe names.

## 0.6.3 - 2024-10-14

### Fixed

- Fix PATH environment variable injection with project SDK

## 0.6.2 - 2024-10-09

### Added

- Code format for justfile
- Pair Match for `()` and `[]`
- Go To Symbol for recipe names
- live templates: `var`, `exp`, `script`.
- Add project SDK bin directory to PATH env for running justfile
- Enhancement for syntax highlight

## 0.6.1 - 2024-10-08

### Fixed

- Fix justfile name not saved in run configuration
- Change env variable to text area for multiline
- Use 16x16 icon for justfile

### Added

- Structure view: add import and export support
- New justfile for uv, zig projects

## 0.6.0 - 2024-10-06

### Added

- Rewrite lexer and parser to support more features
- Add Just run configuration: `Run -> Edit Configurations -> Just` or right click on recipe name
- Enhance shell language injection with `shell` detection
- Disable shell language injection if the code is not legal shell script

## 0.5.3 - 2024-09-29

### Added

- Fix variable with function call: `foo := env("FOO","default")`

## 0.5.2 - 2024-09-26

### Added

- Shell expended string support: `foobar := x'~/$FOO/${BAR}'`
- Add conditionals support: `foo := if "hello" =~ 'hel+o' { "match" } else { "mismatch" }`
- Add more functions for code completion
- Compatible with JetBrains IDE 2024.3

## 0.5.1 - 2024-07-19

### Added

- Add `JUST_UNSTABLE` environment variable to run recipe

## 0.5.0 - 2024-07-18

### Added

- Refactor `attribute` lexer

## 0.4.4 - 2024-06-15

### Fixed

- Add `[doc('hello')]` attribute support
- Add `set dotenv-required`

## 0.4.3 - 2024-02-28

### Fixed

- Syntax highlighting fails with double quotes inside triple
  quotes [#23](https://github.com/linux-china/jetbrains-just-plugin/issues/23)
- Understand escaped line breaks in dependencies [#24](https://github.com/linux-china/jetbrains-just-plugin/issues/24)

## 0.4.2 - 2024-02-24

### Fixed

- Import statement causes syntax error [#19](https://github.com/linux-china/jetbrains-just-plugin/issues/19)
- Highlighting for `mod` keyword

## 0.4.1 - 2024-02-17

### Changed

- Compatible with JetBrains IDE 2024.1

## 0.4.0 - 2023-12-30

### Changed

- Module support
- Allow to run recipe for `*.just`
- Justfile name pattern updated to `justfile`, `Justfile`, `.justfile`, `*.just`

## 0.3.7 - 2023-10-29

### Changed

- Compatible with JetBrains IDE 2023.3
- Bug fix for expressions in recipe dependencies

## 0.3.6 - 2023-05-13

### Changed

- Compatible with JetBrains IDE 2023.2

## 0.3.5 - 2023-04-25

### Changed

- Fix match pattern for Strings

## 0.3.4 - 2023-01-26

- Compatible with JetBrains IDE 2023.1

## 0.3.3 - 2022-11-26

- Add attributes: `[private]`, `[no-cd]`, `[no-exit-message]`
- Code completion for `set fallback := true`

## 0.3.2 - 2022-11-06

- Use command line `just -l` for recipe list on popup menu

## 0.3.1 - 2022-11-03

- Popup menu for executing Just recipes: `Run Menu -> Run Just Recipe on Root Module` or `ctrl shift alt J` #7

## 0.3.0 - 2022-11-03

### Added

- OS Recipe Attributes support

## 0.2.8 - 2022-10-30

### Changed

- NPE bug fix when shell language not found
- Code completion for `set fallback := false`

## 0.2.7 - 2022-09-25

### Changed

- Compatible with JetBrains IDE 2022.3

## 0.2.6 - 2022-06-21

### Changed

- Shell language injection: sh, bash, zsh and nu
- Justfile template for Node.js app

## 0.2.5 - 2022-06-17

### Changed

- Folding support for recipe and variable
- Justfile structure view
- Fix blank line in recipe's code block

## 0.2.4 - 2022-06-16

### Changed

- Shell language injection
- windows-shell completion

## 0.2.3 - 2022-05-31

### Changed

- Adjust justfile icon in file explorer to 12x12
- Bug fix syntax error for export statement

## 0.2.2 - 2022-05-20

### Changed

- Compatible with JetBrains IDEs 2022.*

## 0.2.1 - 2022-03-27

### Added

- `&&` support for "Running Recipes at the End of a Recipe" syntax

## 0.2.0 - 2022-03-26

### Added

- Adjust title and icon for command console
- Run Anything Support:  Input `just ` then choose recipe name

## 0.1.0 - 2022-02-18

### Added

- Just language
- Line marker to run Just recipe
- Justfile high light
- New justfile action by project type: Maven, Gradle etc
- Code completion: settings name, recipe dependencies, variables
- Navigation for dependency name
