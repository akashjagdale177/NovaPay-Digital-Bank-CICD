# NovaPay Digital Bank
## Zero-Downtime CI/CD Pipeline with Compliance Gates

**Project:** ZeTheta DevOps & Cloud Engineer - Project 1A  
**Role:** DevOps Lead Engineer  
**Author:** Akash Santosh Jagdale  
**Client:** NovaPay Digital Bank  
**Project Duration:** 15-Day Assessment  
**Category:** Cloud Engineering | DevSecOps | CI/CD

---

## Executive Summary

NovaPay Digital Bank currently relies on manual SSH-based production
deployments. Its deployment cycle is limited to one release every two
weeks, with a Mean Time to Recovery of approximately 4.5 hours.

The existing environment also lacks automated security scanning,
consistent deployment verification and comprehensive compliance
evidence.

This project proposes a modern DevSecOps delivery platform that
integrates automated testing, security analysis, compliance controls,
progressive delivery and continuous observability.

The solution is designed around eight canonical CI/CD stages,
Blue-Green and Canary deployment strategies, automated rollback
controls and backward-compatible database migrations.

The objective is to reduce commit-to-production time below two hours
while designing for 99.999% service availability.

These are target objectives. Actual performance and compliance
must be validated through implementation and evidence.

---

## Business Challenges

| Existing challenge | Proposed improvement |
|---|---|
| Manual SSH deployment | Automated CI/CD |
| 4.5-hour MTTR | Automated detection and rollback |
| Fortnightly releases | Frequent controlled releases |
| No automated security scanning | Integrated DevSecOps |
| 17 audit non-conformances | Traceable compliance controls |
| Maintenance-window migrations | Expand-Contract strategy |
| Limited observability | Metrics, logs and tracing |

---

## Architecture Overview

```text
Developer
    |
    v
GitHub Repository
    |
    v
GitHub Actions
    |
    +---- Source Control
    +---- Build & Unit Tests
    +---- SAST
    +---- Dependency & Container Scanning
    +---- Integration & Contract Tests
    +---- DAST
    +---- Policy & Compliance Gates
    |
    v
Container Registry
    |
    v
Cosign Signed Image
    |
    v
ArgoCD / Kubernetes / Istio
    |
    +---- Blue-Green Deployment
    +---- Canary Deployment
    +---- Health Verification
    +---- Automated Rollback
    |
    v
NovaPay Application

Observability:
Prometheus | Grafana | Loki | OpenTelemetry
```

## Technology Stack

| Area | Technology |
|---|---|
| Application | Java 21, Spring Boot 3 |
| Database | PostgreSQL 16 |
| Cache | Redis 7 |
| Messaging | RabbitMQ 3.13 |
| CI/CD | GitHub Actions |
| Containerization | Docker |
| SAST | SonarQube |
| Vulnerability scanning | Trivy |
| DAST | OWASP ZAP |
| SBOM | CycloneDX |
| Image signing | Cosign |
| Policy as Code | OPA / Kyverno |
| Infrastructure | Terraform |
| Orchestration | Kubernetes |
| GitOps | ArgoCD |
| Traffic management | Istio |
| Monitoring | Prometheus, Grafana, Loki |
| Tracing | OpenTelemetry |

---

## Project Deliverables

1. [Pipeline Architecture](docs/01-pipeline-architecture/architecture.md)
2. [Deployment Strategies](docs/02-deployment-strategies/README.md)
3. [Compliance Gates](docs/03-compliance-gates/README.md)
4. [Database Migration](docs/04-database-migration/README.md)
5. [Environment Promotion](docs/05-environment-promotion/README.md)
6. [Rollback Specification](docs/06-rollback-specification/README.md)
7. [Runbook and Playbook](docs/07-runbook-playbook/README.md)
8. [Observability](docs/08-observability/README.md)

Additional deliverables:
- Terraform infrastructure modules
- Helm deployment charts
- ArgoCD application manifests
- OPA policies
- Incident simulation and postmortem
- TRC presentation
- Compliance evidence
- Self-assessment and reflections

---

## Repository Navigation

- `docs/` - Architecture and technical documentation
- `pipeline/` - Application, automation and infrastructure code
- `dashboards/` - Monitoring dashboard definitions
- `runbooks/` - Operational procedures
- `simulation/` - Incident and business simulation
- `presentation/` - Technology Risk Committee presentation
- `evidence/` - Test results and assessment evidence

---

## Engineering Principles

1. Security controls must block releases when mandatory thresholds fail.
2. Production deployment must require independent authorization.
3. Production images must use immutable version identifiers.
4. Database migrations must preserve backward compatibility.
5. Rollback must be independently executable.
6. Secrets must never be committed to source control.
7. Every production change must be traceable.
8. No unverified implementation should be represented as completed.

---

## Assessment Integrity

This repository distinguishes between:
- Implemented and locally validated components
- Configuration and architecture reference implementations
- Simulated test results
- Infrastructure requiring external deployment

Regulatory mappings are engineering control mappings, not legal
certification or an independent PCI-DSS/RBI compliance attestation.

---

**Prepared by Akash Santosh Jagdale**  
DevOps & Cloud Engineering Portfolio
