# guardian-java-demo

A minimal Java/Spring demonstration fixture for the [Invariant Guardian](https://github.com/shahibag/architecture-invariant-guardian) GitHub Action.

**This is not a production application.** It exists only to exercise Invariant Guardian on realistic Java/Spring pull requests without executing contributor code.

## What it demonstrates

- Repository-owned architecture invariants declared in Markdown.
- Deterministic Java AST analysis that produces evidence-cited candidates.
- Constrained LLM judgment that confirms or rejects those candidates.
- Fail-closed behavior when the provider is unavailable or an invariant is unsupported.
- Idempotent, bot-owned PR comments that update after remediation.

## Source structure

```text
src/main/java/com/example/
├── OrderController.java   # public Spring boundary
├── OrderService.java      # service layer
├── OrderEntity.java       # JPA persistence entity
└── OrderResponse.java     # public DTO
```

## Supported invariants

The `.guardian/invariants/` directory owns the policy:

| Invariant | Intent |
| --- | --- |
| `no-domain-leak` | Public boundaries must not expose persistence entities or internal aggregates. |
| `no-temporary-monitoring` | Scheduled/retry/polling workarounds must not mask root-cause fixes. |

## Canonical scenario PRs

| Scenario | PR | Expected result |
| --- | --- | --- |
| Clean DTO boundary | [#13](https://github.com/shahibag/guardian-java-demo/pull/13) | Complete clean assessment |
| Nested generic domain leak | [#14](https://github.com/shahibag/guardian-java-demo/pull/14) | Domain-leak candidate |
| Temporary monitoring | [#12](https://github.com/shahibag/guardian-java-demo/pull/12) | Monitoring candidate |
| Unsupported invariant | [#9](https://github.com/shahibag/guardian-java-demo/pull/9) | Assessment incomplete |

## Expected outcomes

- **Clean change:** the bot comment reports no confirmed violations.
- **Violation:** the bot comment cites the file, line, and evidence for the confirmed invariant breach.
- **Unsupported/duplicate invariant:** the bot comment reports `assessment_incomplete` and explains why.
- **Provider unavailable:** deterministic candidates are still reported, but the assessment is incomplete rather than clean.
- **Remediation:** pushing a fix updates the existing bot comment instead of creating a duplicate.

## Comment lifecycle testing

The demo repository intentionally contains branches with bad architecture so that opening a PR produces a violation comment. A follow-up commit that remediates the issue updates the same comment to the clean state. This verifies idempotency and safe mutation ownership.

## Workflow

See [`.github/workflows/guardian.yml`](.github/workflows/guardian.yml). It pins Invariant Guardian to the immutable `v0.2.0` release and passes only the permissions it needs:

```yaml
permissions:
  contents: read
  pull-requests: write
```

Confirmed decisions require a configured LLM provider key as a repository secret.

## Related repository

- [architecture-invariant-guardian](https://github.com/shahibag/architecture-invariant-guardian) — the Action, case study, and evaluation report.
