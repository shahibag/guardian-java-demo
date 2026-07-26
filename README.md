# guardian-java-demo

A minimal Java service used for end-to-end testing of the [Invariant Guardian](https://github.com/shahibag/architecture-invariant-guardian) GitHub Action.

## Structure

- `src/main/java/com/example/` — minimal Spring/JPA service with controller, entity, and DTO.
- `.guardian/invariants/` — repository-owned architecture invariants that the Action evaluates.

## Invariants

See `.guardian/invariants/` for the enforced rules:
- `no-temporary-monitoring` — no scheduled/retry workarounds masking root-cause fixes
- `no-domain-leak` — public boundaries must not expose persistence entities

## Usage

The Invariant Guardian workflow runs on every pull request. See `.github/workflows/guardian.yml`.
