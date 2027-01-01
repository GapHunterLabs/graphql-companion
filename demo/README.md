# Demo content

- `services/users-service/schema/users.graphqls`,
  `services/orders-service/schema/orders.graphqls`,
  `shared/schema/common.graphqls`, plus `.graphqlconfig` declaring two
  named projects (`users`, `orders`) each spanning its own service schema
  plus the shared one: a realistic multi-schema layout.
- `large-schema/generated-large.graphqls`: a 4200-line, syntactically
  valid (but repetitive/generated) schema file, used to confirm typing
  latency stays acceptable during manual `runIde` inspection.
  `GraphqlLexerTest` has its own automated check, on 3000 generated lines.
