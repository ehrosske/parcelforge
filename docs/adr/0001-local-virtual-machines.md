# ADR-0001: Use local virtual machines for the runtime environment

- **Status:** Accepted
- **Date:** 2026-12-29
- **Decision makers:** Eugene Hrosske

## Context

ParcelForge is a portfolio project for a Junior DevOps role. It must be
reproducible, safe to experiment with, and free to run.

The project also needs to demonstrate infrastructure as code and
configuration management. Cloud providers would add cost and account
setup without improving the core learning goal.

## Decision

Run ParcelForge on two local Multipass virtual machines:

- `parcelforge-app` hosts the Java API, PostgreSQL, and Nginx.
- `parcelforge-ops` hosts Prometheus and Grafana.

Terraform creates and destroys the machines. Ansible configures the
operating system and deploys the application with Docker Compose.

GitHub Actions is limited to continuous integration: it builds, tests,
and scans the application. Deployment is triggered locally through
Ansible because GitHub-hosted runners cannot reach private local VMs.

## Consequences

### Positive

- The project has no cloud costs.
- The full environment can be recreated from code.
- Infrastructure changes are reviewable in Git.
- The setup demonstrates Terraform, Ansible, Docker, and CI in one project.

### Negative

- The application is not publicly accessible by default.
- Local VMs consume laptop CPU, RAM, and disk space.
- Deployment is not fully automated from GitHub.
- User must manage VM lifecycle and cleanup manually.

## Follow-up

- Add a `make destroy` command to remove all local resources.
- Document VM sizing and minimum laptop requirements.