# GraphQL Companion

Fast syntax highlighting for `.graphql`/`.graphqls` files, and
multi-schema discovery that works out of the box, with or without a
`.graphqlconfig` file. For IntelliJ IDEA and the other JetBrains IDEs.
Free, with no account and no telemetry.

![GraphQL Companion: fast GraphQL schema highlighting, multi-schema projects mapped](docs/media/hero.gif)

On its own:
[Schema groups](docs/media/01-schema-groups.gif)

## Why it exists

A project with several services often has several GraphQL schemas, and
some of those files run to thousands of lines. I wanted two things from
the IDE: schema files that stay readable at that size, and a clear answer
to "which files belong to which schema".

## How it works

- **A purpose-built, single-pass lexer.** GraphQL's schema grammar is
  small and stable: keywords, punctuation, strings, block strings, numbers
  and names. The plugin scans it in one pass, without backtracking. An
  automated test checks that a generated schema of 3000 lines is read in
  less than a second (see `GraphqlLexerTest`).
- **Multi-schema discovery with no configuration.** Schema files are
  grouped by directory: the segment before a `schema/` or `graphql/`
  folder, or the first path segment otherwise. When the project root has a
  `.graphqlconfig` with a `projects` block, those projects are used
  instead.
- **The detected groups are visible** in Settings > Tools > GraphQL
  Companion. The page looks for them in the background each time it opens.

## Next to another GraphQL plugin

Both can stay enabled. The IDE opens each file extension with only one of
them, and you can change which one in Settings > Editor > File Types: move
the `*.graphql` and `*.graphqls` patterns to the entry you prefer. The
schema groups are listed either way.

## Usage

Open any `.graphql`/`.graphqls` file and the highlighting is automatic.
Settings > Tools > GraphQL Companion shows the schema groups detected in
the current project.

## Support

- **Bugs and feature requests:** [GitHub Issues](https://github.com/GapHunterLabs/graphql-companion/issues)
- **Questions, or custom rules for a team's codebase:** **contact@gaphunterlabs.com**
- **Security vulnerabilities:** report privately as described in [SECURITY.md](SECURITY.md), not in a public issue.
- **Privacy and network behavior:** [PRIVACY.md](PRIVACY.md)

## Development

```
./gradlew test           # unit tests
./gradlew buildPlugin    # generates build/distributions/*.zip
./gradlew verifyPlugin   # checks compatibility against real IDEs
```

`demo/` has a realistic multi-service schema layout (see `demo/README.md`)
plus a large generated schema file used both for manual inspection and
as the automated lexer-latency test's fixture.

## Support this project

If this tool saved you time, a star on GitHub helps other developers find it: https://github.com/GapHunterLabs/graphql-companion

If you want to help keep it free and maintained, you can buy me a coffee:

[![Buy Me a Coffee](https://img.shields.io/badge/Buy%20Me%20a%20Coffee-ffdd00?style=flat&logo=buy-me-a-coffee&logoColor=black)](https://www.buymeacoffee.com/gaphunterl1)

## License

Apache-2.0. See `LICENSE`.
