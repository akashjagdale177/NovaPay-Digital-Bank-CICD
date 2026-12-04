# NovaPay CI/CD Pipeline Architecture

## Purpose
Design a secure, auditable and reliable delivery pipeline for
NovaPay Digital Bank.

## Pipeline stages

| Stage | Purpose | Main quality gate |
|---|---|---|
| 1. Source Control | Validate source and approvals | Protected branch |
| 2. Build | Compile and test | 80% line, 70% branch coverage |
| 3. SAST | Static security analysis | 0 critical, maximum 2 high |
| 4. Dependency and Container Scan | Detect vulnerable components | Block critical; block high CVSS > 8 |
| 5. Integration and Contract Tests | Validate service compatibility | All mandatory tests pass |
| 6. DAST | Runtime security analysis | No unresolved blocking findings |
| 7. Policy and Compliance | Enforce security and governance | All mandatory policies pass |
| 8. Deployment and Verification | Progressive release | Health and SLO verification |

## Execution model

Independent security and quality jobs should execute in parallel
where dependencies permit.

Production promotion requires approved artifacts, signed images,
policy compliance and an authorized release decision.

## Failure handling

A blocking quality gate prevents production promotion.
The failure must produce a traceable report and remediation guidance.

## Availability target

99.999% is the proposed service availability objective.
This requires separate capacity, resilience and operational validation.
