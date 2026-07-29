---
id: no-sql-injection
title: No SQL injection
severity: error
scope:
  languages: [java]
  include_paths: ["src/main/java/**"]
---

## Rule

Do not concatenate untrusted input into SQL.

## Rationale

SQL injection compromises data integrity.

## Violating examples

Building SQL with string concatenation.

## Acceptable examples

Using parameterized queries.
