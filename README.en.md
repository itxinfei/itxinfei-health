<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-health/"><b>🌐 Website</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-health/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-health/demo/app/"><b>📱 Client app</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-health/demo/doctor/"><b>👨‍⚕️ Doctor demo</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-health.pages.dev/"><b>🌐 Website</b></a> ·
  <a href="https://itxinfei-health.pages.dev/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei-health.pages.dev/demo/app/"><b>📱 Client app</b></a> ·
  <a href="https://itxinfei-health.pages.dev/demo/doctor/"><b>👨‍⚕️ Doctor demo</b></a>
</p>

# ITXINFEI HEALTH · 心飞健康

[简体中文](README.md) · **English**

<p>
  <a href="https://gitee.com/itxinfei/itxinfei-health/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-health/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-health/members"><img src="https://gitee.com/itxinfei/itxinfei-health/badge/fork.svg?theme=gvp" alt="fork"></a>
  <img src="https://img.shields.io/badge/license-Apache--2.0-blue" alt="License">
  <img src="https://img.shields.io/badge/business-medical%20exam-important" alt="Business">
  <br>
  <img src="https://img.shields.io/badge/JDK-25%20LTS-orange?logo=openjdk&logoColor=white" alt="JDK">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-brightgreen?logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Sa--Token-1.46-red" alt="Sa-Token">
  <img src="https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Redis-7-DC382D?logo=redis&logoColor=white" alt="Redis">
</p>

<p><sub>The demos use static mock data and do not connect to a real backend; access code <code>itxinfei</code>, login <code>admin / 123456</code>. Full functionality needs MySQL / Redis plus the imported schema — see §4.</sub></p>

---

## Overview

ITXINFEI HEALTH is the back office for a medical examination center, covering the full appointment chain: maintaining examination items, assembling packages and scheduling appointments, then report generation, critical-value alerts and health assessments.

The foundation is RuoYi-Vue-Plus (MIT), but the business layer was rewritten. Examination centers have their own rules: packages are assembled from item groups, appointments respect a daily capacity, any critical value in a report must reach a physician immediately, and a client who finishes a checkup expects an assessment they can actually understand. A generic admin panel gives you none of that.

## 1. Two business lines

**Examination appointments**

| Stage | Capability |
|---|---|
| Items | Examination items, item groups, packages (groups combined on demand) |
| Scheduling | Appointment settings, daily capacity, blackout rules |
| Booking | Create, reschedule, cancel, arrival check-in |
| Reports | Query and statistics |
| Critical values | Flagging and alerting |
| Notifications | SMS (confirmation, arrival reminder) |
| Members | Member profiles and examination history |

**Health assessment**

Scales, questionnaires, questions, indicators, population classification, assessment results, health recommendations — a full assessment chain from questionnaire to graded advice.

Both lines share one database: a single checkup yields both a report and assessment input.

## 2. Modules

```
itxinfei-health-admin       admin entry point and web layer
itxinfei-health-app         mobile API layer (end users)
itxinfei-health-web         web layer wrapper
itxinfei-health-common      shared utilities
itxinfei-health-extend      extensions
itxinfei-health-modules
├── itxinfei-health-health-appointment    appointments (14 controllers)
├── itxinfei-health-health-assessment     assessments (8 controllers)
├── itxinfei-health-system                system management
└── itxinfei-health-job                   scheduled jobs
```

Admin and mobile run on separate API layers because their permission models and data shapes differ: the back office sees and edits everything, end users see only their own records and can only submit.

## 3. Stack

| Layer | Choice |
|---|---|
| Foundation | RuoYi-Vue-Plus (MIT) |
| JDK | 25 |
| Framework | Spring Boot 4.0.10 |
| Auth | Sa-Token + JWT |
| ORM | MyBatis-Plus |
| Database | MySQL 8.4.13 LTS (pinned tag) |
| Cache | Redis + Redisson |

See the [upstream project](https://gitee.com/dromara/RuoYi-Vue-Plus) and [docs](https://plus-doc.dromara.org).

## 4. Getting started

```bash
mvn clean package -DskipTests
```

Setup and schema import steps are in the [Wiki · Quick Start](docs/wiki/01-快速开始.md); version baseline and repo conventions in [AGENTS.md](AGENTS.md).

## Interface preview

Real captures of the repository's own online demo site (`docs/demo/`, static mock data, no real backend):

<div align="center">
  <img src="docs/screenshots/demo-admin-01.png" alt="Admin console · dashboard" width="100%">
</div>
<p align="center"><sub>Admin console · dashboard</sub></p>

<div align="center">
  <img src="docs/screenshots/demo-admin-02.png" alt="Admin console · appointments" width="100%">
</div>
<p align="center"><sub>Admin console · appointment management</sub></p>

<div align="center">
  <img src="docs/screenshots/demo-admin-03.png" alt="Admin console · doctor shifts" width="100%">
</div>
<p align="center"><sub>Admin console · doctor shifts</sub></p>

<div align="center">
  <img src="docs/screenshots/demo-admin-04.png" alt="Admin console · prescription review" width="100%">
</div>
<p align="center"><sub>Admin console · prescription review</sub></p>

## 5. License

Apache-2.0. See [LICENSE](LICENSE). RuoYi-Vue-Plus retains its MIT license; see [NOTICE](NOTICE).

## 6. Contact

QQ 747011882 · itxinfei@gmail.com

## Contact

Questions, bug reports, cooperation and commercial licensing — reach me directly:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="ITXINFEI WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
