# QA Automation Backlog – PhenoHunter

## Security & Configuration
- [ ] Secure test credentials: Move sensitive data (e.g., passwords) out of plain text files. Use environment variables, encrypted secrets, or a secure vault solution.

## Stretch Goals
- [ ] Set up GitHub Actions workflow for PR (@smoke, Chrome headless)
- [ ] Nightly job for @core (Chrome, Firefox)
- [ ] Pre-release: @regression full matrix
- [ ] Quality gates: PR merge requires green @smoke; release ≥98% pass
- [ ] Add Firefox and Edge browser support
- [ ] Implement mobile viewport/emulation testing
- [ ] Integrate accessibility spot checks (WCAG, ARIA)
- [ ] Add advanced reporting and dashboard for test results
- [ ] Implement API/DB seeding hooks for test data
- [ ] Add parallel test execution and CI matrix

---

_Last updated: August 8, 2025_
