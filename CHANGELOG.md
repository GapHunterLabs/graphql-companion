<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# GraphQL Companion Changelog

## [Unreleased]

## [0.1.3]

### Added

- **Error reports reach me.** When the IDE shows an error or a freeze that
  comes from this plugin, it can send a report to JetBrains Marketplace,
  where I read it to fix the plugin: from its error dialog, or on its own
  where the IDE's automatic error reporting is on. IntelliJ IDEA 2026.3.2
  turns that on by default until you turn it off. The IDE builds and sends
  the report; the plugin itself still makes no network calls. `PRIVACY.md`
  lists what a report carries.

### Changed

- New plugin icon.
- `PRIVACY.md` describes the values the plugin keeps in the IDE's local
  settings.

### Fixed

- **A conflict with other GraphQL plugins.** This plugin called its file
  type "GraphQL", the same name that JetBrains's GraphQL plugin uses. File
  type names are shared by the whole IDE, so with both installed the IDE
  reported a conflict between them. The file type is now called "GraphQL
  Companion" and both plugins can stay enabled. If you had added a file
  pattern to this plugin under Settings | Editor | File Types, add it
  again.
- **The schema groups no longer depend on which plugin opens the files.**
  Settings > Tools > GraphQL Companion looked only for files opened by
  this plugin. It now lists every `.graphql` and `.graphqls` file of the
  project.
- The editor colors now carry the name of this plugin. They were named
  `GRAPHQL_VARIABLE`, `GRAPHQL_COMMENT` and so on. Those names are shared
  by the whole IDE, and another GraphQL plugin uses `GRAPHQL_VARIABLE`
  with another default, which the IDE reports as an error.

## [0.1.2]

### Fixed

- Settings > Tools > GraphQL Companion always said "No schema files
  detected yet in this project": the schema discovery was never run on
  the project. The page now lists the project's schema groups -- the
  `projects` of a `.graphqlconfig` at the project root, or groups by
  directory -- computed in the background when it opens.
- A single `*` in a `.graphqlconfig` schema glob matched across
  directories; it now stays within one path segment (`**` crosses them).

## [0.1.1]

### Fixed

- Marketplace listing icon not rendering (showed a broken "plugin icon"
  placeholder) — replaced with the same icon already proven to render
  correctly on other Gap Hunter Labs listings.

## [0.1.0]

### Added

- Fast, single-pass lexer-based syntax highlighting for
  `.graphql`/`.graphqls` files that stays fast on large (4000+ line)
  schema files.
- Multi-schema discovery: groups schema files by directory automatically
  with zero configuration, or by explicit `.graphqlconfig` `projects`
  entries when present.
- Read-only Settings page showing detected schema groups.

### Known gaps

- No query validation against a schema, no autocomplete, no
  go-to-definition — deferred, not attempted in v0.1 (a full language
  server's worth of scope, out of reach for a one-night build).

[Unreleased]: https://github.com/GapHunterLabs/graphql-companion/compare/0.1.3...HEAD
[0.1.3]: https://github.com/GapHunterLabs/graphql-companion/compare/0.1.2...0.1.3
[0.1.2]: https://github.com/GapHunterLabs/graphql-companion/compare/0.1.1...0.1.2
[0.1.1]: https://github.com/GapHunterLabs/graphql-companion/compare/0.1.0...0.1.1
[0.1.0]: https://github.com/GapHunterLabs/graphql-companion/commits/0.1.0
