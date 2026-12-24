<p align="center">
  <img src="docs/brand/banner.png" alt="心飞健康 · ITXINFEI HEALTH" width="100%">
</p>

<h1 align="center">心飞健康 · itxinfei-health</h1>

<h4 align="center">体检中心业务后台：从检查项、套餐、预约排期到报告、危急值提醒与健康评估，一条链路走通</h4>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-health/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-health/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-health/members"><img src="https://gitee.com/itxinfei/itxinfei-health/badge/fork.svg?theme=gvp" alt="fork"></a>
  <img src="https://img.shields.io/badge/JDK-25-orange.svg" alt="jdk">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-6DB33F.svg?logo=springboot&logoColor=white" alt="spring boot">
  <img src="https://img.shields.io/badge/MyBatis--Plus-3.5.18.1-2176AE.svg" alt="mybatis-plus">
  <img src="https://img.shields.io/badge/MySQL-8.4.13-4479A1.svg?logo=mysql&logoColor=white" alt="mysql">
  <img src="https://img.shields.io/badge/Redis-8.10.3-DC382D.svg?logo=redis&logoColor=white" alt="redis">
  <img src="https://img.shields.io/badge/license-Apache--2.0-blue.svg" alt="license">
  <a href="https://github.com/itxinfei/itxinfei-health"><img src="https://img.shields.io/badge/GitHub-mirror-181717.svg?logo=github" alt="github"></a>
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-health/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-health/demo/admin/"><b>🖥 后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-health/demo/app/"><b>📱 用户端</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-health/demo/doctor/"><b>👨‍⚕️ 医生端</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-health.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-health.pages.dev/demo/admin/"><b>🖥 后台演示</b></a> ·
  <a href="https://itxinfei-health.pages.dev/demo/app/"><b>📱 用户端</b></a> ·
  <a href="https://itxinfei-health.pages.dev/demo/doctor/"><b>👨‍⚕️ 医生端</b></a>
</p>

<p align="center">
  <b>简体中文</b> · <a href="README.en.md">English</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-health">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-health">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-health/releases">版本发布</a>
</p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（GitHub Pages 与 Cloudflare 一致），演示账号 <code>admin / 123456</code>（租户 DEMO）已预填，各端登录页直接点「登录」即可。完整后端需按「快速启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞健康是一套面向**体检中心 / 健康管理机构**的业务管理系统，基于 RuoYi-Vue-Plus 底座二次开发，业务层按体检行业规则重写。它把「体检预约」和「健康评估」两条业务线放在同一个库里：客户一次体检的数据既能出体检报告，也能进入健康评估，不用在两套系统之间导数据。

| 你关心的 | 心飞健康怎么解 |
| --- | --- |
| 通用后台套不上体检行业 | 业务层重写：套餐按检查组组合、预约卡每日容量与禁约规则 |
| 报告出现危急值要马上通知医生 | 危急值标记与实时提醒，不走普通消息排队 |
| 体检数据既要出报告又要做评估 | 两条业务线共用一个库，一次采集两处使用，免导数据 |
| 客户看不懂专业报告 | 体检完成后生成按档输出、可直接印进报告的健康评估建议 |
| 管理端与移动端权限混在一起 | 后台与 C 端两套接口分层、鉴权独立，token 不通用 |

> 本项目是**学习与二次开发参考工程**，演示数据全部为虚构 mock；不构成医疗建议，也不替代医疗机构的合规信息系统。

## 三条主线

1. **体检预约主链路**：检查项 → 检查组 → 体检套餐 → 排期与每日容量 → 下单 / 改约 / 取消 → 到检登记 → 报告查询与统计 → 危急值标记提醒 → 短信通知 → 会员档案与历史体检记录。
2. **健康评估主链路**：量表 / 问卷 / 题目 / 选项成套管理 → 按问卷答案自动算分并归入人群分类 → 评估结果分档输出 → 每档对应一组可执行健康建议，可直接进入体检报告。
3. **平台与交付主线**：RuoYi-Vue-Plus 通用底座（用户 / 角色 / 菜单 / 字典 / 日志 / 代码生成）+ 管理后台与移动 UniApp 双前端 + 监控与调度辅助服务 + 静态演示站 / 官网（GitHub Pages 与 Cloudflare Pages 双轨）+ Dockerfile 与 compose 部署编排。

## 关键数字

以下为 2026-12-19 在本机对当前工作区的**结构与版本统计**（排除 `target/`、`node_modules/`，非压测数据）：

- **后端**：根 POM 聚合 **4 个一级 Maven 模块**（admin / common / extend / modules），共 **878 个 Java 文件**、**3 个启动类**（管理主服务、Spring Boot Admin 监控、SnailJob 调度服务端），controller 目录约 **67** 个、mapper 目录约 **86** 个。
- **业务模块**：`itxinfei-health-modules` 下含体检预约（health-appointment）、健康评估（health-assessment）、系统管理（system）、定时任务（job）、代码生成（generator）。
- **数据库脚本**：全仓 **66 个 `.sql` 文件**，合计约 **297 张 `CREATE TABLE`**、**1518 条 `INSERT`**（含建表、字典、种子与定时任务脚本，主要位于 `docs/sql/`）。
- **前端**：**2 个工程** —— `itxinfei-health-web`（Vue 3 管理后台）与 `itxinfei-health-app`（UniApp 多端移动应用）；`.nvmrc` 锁定 **24.16.0**。
- **演示与素材**：`docs/demo/` 提供 **admin / app / doctor 三端**静态演示，`docs/screenshots/` 附 **4 张**后台实拍截图，`docs/paid/` 附商业交付方案。
- **技术基线**：Spring Boot **4.0.10** / JDK **25** / MyBatis-Plus **3.5.18.1** / MySQL **8.4.13** / Redis **8.10.3**。

## 为什么选它

- **业务层是真的按体检行业磨过的**，而不是把通用 CRUD 换个皮：套餐由检查组按需组合、预约受每日人数上限与禁约规则约束、报告危急值有专门的标记与提醒链路、健康评估按问卷算分并分档给建议。
- **两条业务线共用一个数据底座**：体检报告与健康评估共享会员、检查与报告数据，避免一次体检在多个系统间反复导入导出。
- **管理端与移动端接口分层**：后台面向全部数据、可增删改；C 端只看自己的数据、只能提交。两套接口鉴权独立，避免用一堆 `if (isAdmin)` 补权限。
- **新基线工程化**：Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus 3.5.18.1，前端 Vue 3.5 + Element Plus + ECharts 6 与 UniApp 双栈，配套 Dockerfile、compose 编排、GitHub Actions 演示站部署与本地徽章 / 文档体系。
- **开源协议清晰**：本仓以 Apache-2.0 发布，可自由修改与商用；底座 RuoYi-Vue-Plus 遵循 MIT，归属声明见 [NOTICE](NOTICE)。需要部署上线或定制交付时，另有可选的商业交付方案。

## 界面预览

以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，沿用仓库内已有素材，未做修饰：

<div align="center">
  <img src="docs/screenshots/demo-admin-01.png" alt="管理后台 · 工作台" width="100%">
</div>
<p align="center"><sub>管理后台 · 工作台</sub></p>

<div align="center">
  <img src="docs/screenshots/demo-admin-02.png" alt="管理后台 · 预约管理" width="100%">
</div>
<p align="center"><sub>管理后台 · 预约管理</sub></p>

<div align="center">
  <img src="docs/screenshots/demo-admin-03.png" alt="管理后台 · 医生排班" width="100%">
</div>
<p align="center"><sub>管理后台 · 医生排班</sub></p>

<div align="center">
  <img src="docs/screenshots/demo-admin-04.png" alt="管理后台 · 处方审核" width="100%">
</div>
<p align="center"><sub>管理后台 · 处方审核</sub></p>

在线演示入口：[后台 admin](https://itxinfei.github.io/itxinfei-health/demo/admin/) · [用户端 app](https://itxinfei.github.io/itxinfei-health/demo/app/) · [医生端 doctor](https://itxinfei.github.io/itxinfei-health/demo/doctor/)（Cloudflare 镜像：[admin](https://itxinfei-health.pages.dev/demo/admin/) · [app](https://itxinfei-health.pages.dev/demo/app/) · [doctor](https://itxinfei-health.pages.dev/demo/doctor/)）。

## 系统架构

工程采用「**单体多模块 + 可选辅助服务**」形态：管理主服务由 `itxinfei-health-admin` 聚合启动，业务能力按模块拆分；监控与调度作为 `extend` 下的独立辅助服务。

```text
itxinfei-health/
├── itxinfei-health-admin            管理端启动入口（XinfeiApplication）与 Web 层
├── itxinfei-health-common           通用能力（工具、配置、基础实体等）
├── itxinfei-health-extend           扩展辅助服务
│   ├── itxinfei-health-monitor-admin   Spring Boot Admin 监控端
│   └── itxinfei-health-snailjob-server SnailJob 分布式调度服务端
├── itxinfei-health-modules          业务模块
│   ├── itxinfei-health-health-appointment  体检预约（检查项/套餐/排期/预约/报告/危急值）
│   ├── itxinfei-health-health-assessment   健康评估（量表/问卷/算分/分档建议）
│   ├── itxinfei-health-system             系统管理（沿用底座）
│   ├── itxinfei-health-job                定时任务
│   └── itxinfei-health-generator         代码生成
├── itxinfei-health-web              管理后台前端（Vue 3 + Element Plus）
├── itxinfei-health-app              移动端前端（UniApp，H5 / 微信小程序等多端）
├── docs/                            演示站、截图、SQL、商业方案与 Wiki
└── script/docker/                    容器编排
```

- **接口分层**：后端区分管理端与移动端两套接口，权限模型与数据范围不同，登录 token 不通用；移动端需走移动端登录接口重新换取 token。
- **数据与缓存**：MySQL 8.4 持久化业务数据，Redis（含 Redisson）承载会话、缓存与分布式锁；Sa-Token 会话默认存 Redis。
- **辅助服务**：`monitor-admin` 提供应用监控，`snailjob-server` 提供分布式任务调度（其客户端端口随主服务端口漂移，具体以各自配置为准）。
- **部署形态**：后端各服务提供 Dockerfile，`script/docker/docker-compose.yml` 提供编排；`docs/demo/` 为纯静态演示站，由 `.github/workflows/deploy-cf-pages.yml` 部署到 GitHub Pages / Cloudflare Pages。

## 技术栈

| 类别 | 选型（以仓库 `pom.xml` / `package.json` 实测为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**、JDK **25**、Maven 多模块 |
| 底座 | RuoYi-Vue-Plus（MIT），业务层在其上重写 |
| 认证鉴权 | Sa-Token + JWT（沿用底座体系，具体依赖以 `pom.xml` 为准） |
| ORM | MyBatis-Plus **3.5.18.1** |
| 数据库 | MySQL **8.4.13**（脚本排序规则 `utf8mb4_0900_ai_ci`） |
| 缓存 / 锁 | Redis **8.10.3** + Redisson |
| 调度 / 监控 | SnailJob（extend 服务端）、Spring Boot Admin（monitor-admin） |
| 管理后台前端 | Vue **3.5.46**、Vite、Element Plus **2.14.9**、Pinia **4.1.0**、vue-router **5.6.0**、ECharts **6.0.0**、axios **1.13.6** |
| 移动端前端 | UniApp（`@dcloudio/uni-app` 3.0.0-5020420260813003）+ Vue **3.4.x**，支持 H5 / 微信小程序等多端 |
| 前端运行时 | Node **24.16.0**（`.nvmrc` 锁定，写全版本号） |
| 演示与部署 | 静态 mock 演示站、GitHub Pages + Cloudflare Pages、Dockerfile / docker-compose |

> 版本基线与仓库约定（锁死、禁止自行回退或升降级）见 [AGENTS.md](AGENTS.md)；中间件运行版本以 `部署手册-中间件与数据.md` §2 与 192.168.20.88 实测为准。

## 快速启动

### 1. 环境准备

- JDK **25**、Maven 3.9+、Node.js **24.16.0**（前端）、MySQL **8.4.13**、Redis **8.10.3**。
- 建议使用 MySQL 8.4.x；脚本使用 `utf8mb4_0900_ai_ci` 排序规则，MySQL 5.7 无法识别。

### 2. 初始化数据库

- 建库与脚本位于 `docs/sql/`（`01-schema` 起按编号组织，含建表、字典、种子与任务脚本），按编号顺序导入；具体导入顺序与库名以 `docs/wiki/` 与脚本头部说明为准。
- 如需容器化中间件，可参考 `script/docker/docker-compose.yml`（仓内编排为开发用途，镜像版本与运行态以部署手册为准）。

### 3. 配置并启动后端

- 修改 `itxinfei-health-admin/src/main/resources/application.yml` 与 `application-dev.yml` 中的数据源、Redis、Sa-Token、SnailJob 等连接信息（默认主服务端口 **8080**、`context-path: /`；`dev` profile 示例绑定 `192.168.20.88:17888`，实际以激活的 profile 与环境变量为准）。
- 编译与启动：

```bash
# 编译（本机 2026-12-19 实测 mvn -DskipTests compile 退出码 0）
mvn -f pom.xml -DskipTests compile

# 打包并运行管理主服务
mvn clean package -DskipTests
java -jar itxinfei-health-admin/target/itxinfei-health-admin.jar
```

也可在 IDE 中直接运行 `itxinfei-health-admin` 的 `XinfeiApplication`。监控与调度辅助服务按需分别启动 `MonitorAdminApplication`、`SnailJobServerApplication`。

### 4. 启动前端

```bash
# 管理后台（Vue 3 + Element Plus）
cd itxinfei-health-web
npm install
npm run dev

# 移动端 H5（UniApp）
cd itxinfei-health-app
npm install
npm run dev:h5
```

管理后台开发服务器端口由 `.env` 中的 `VITE_APP_PORT` 决定（`vite.config.ts` 中 `server.port = Number(env.VITE_APP_PORT)`），接口代理目标以 `vite.config` 与 `.env` 为准；移动端可按 `package.json` 脚本构建微信小程序等端。

### 5. 访问在线演示（无需本地后端）

打开 [GitHub Pages 演示站](https://itxinfei.github.io/itxinfei-health/) 或 [Cloudflare 镜像](https://itxinfei-health.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 登录各端。演示站为静态 mock，不连接本地后端。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei.github.io/itxinfei-health/) · [Cloudflare 镜像](https://itxinfei-health.pages.dev/)
- [docs/wiki/](docs/wiki/)：快速开始、部署与运维等 Wiki 文档（目录）。
- [docs/demo/](docs/demo/)：admin / app / doctor 三端静态演示站源码。
- [docs/screenshots/](docs/screenshots/)：后台真实截图。
- [docs/sql/](docs/sql/)：分阶段建库与种子脚本。
- [docs/paid/](docs/paid/)：商业交付方案（Markdown / Word）。
- [DESIGN.md](DESIGN.md)：前端设计与样式约定；[AGENTS.md](AGENTS.md)：仓库级协作与版本约定。
- [README.en.md](README.en.md)：English README；[CHANGELOG.md](CHANGELOG.md)：版本变更。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-health) · [GitHub 镜像](https://github.com/itxinfei/itxinfei-health) · [Releases](https://gitee.com/itxinfei/itxinfei-health/releases)。

- [03-编码与接口规范.md](docs/requirements/03-编码与接口规范.md)
- [02-部署与运维.md](docs/wiki/02-部署与运维.md)

## 边界与限制

- **演示数据为静态 mock**：危急值实时提醒、报告生成、短信下发、会员与评估计算等在演示环境均由模拟数据驱动；接入真实后端与外部服务（短信、推送、SnailJob、Redis 等）后才具备完整能力。
- **无压测报告**：本 README 的数字是结构与版本统计，不是性能或容量测试结果；并发与容量需按实际部署压测验证。
- **业务规则为教学 / 参考实现**：体检容量、危急值、评估分档等规则需按具体机构流程二次开发；医疗健康数据涉及隐私与合规，生产上线前须完成安全审计、默认密钥 / 口令更换、数据脱敏与相应资质评估。本项目不构成医疗建议。
- **路线图不承诺时间**：体检预约与健康评估模块代码均已在仓，端到端联调、真实消息推送、小程序端与数据看板等以实际开发与验收进度为准。
- 仓内 `script/docker/docker-compose.yml` 与部分 Dockerfile 为开发 / 历史编排，中间件镜像版本可能早于全局运行基线，生产部署以 `部署手册-中间件与数据.md` 与 192.168.20.88 实测为准，不要直接照搬示例 IP 与版本。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源，可自由使用、修改与商用，不收取授权费；底座 RuoYi-Vue-Plus 的 MIT 授权继续有效，归属声明见 [NOTICE](NOTICE)。
- 若需要在开源版基础上提供**部署上线、按业务定制改造、代运维或整体交付**，可参考商业方案：
  - [在线查看方案](docs/paid/商业交付方案-health.md)　·　[下载 Word 版](docs/paid/商业交付方案-health.docx)
  - 咨询与报价：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)；第三方底座归属：[NOTICE](NOTICE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- QQ 群：661543188（技术交流与问题反馈）。
- 微信公众号「心飞为你飞」，扫码关注：

<p align="center">
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
</p>

## 常见问题（FAQ）

**1. 导入 SQL 报排序规则 / 语法错误？**
请使用 MySQL 8.4.x。脚本使用 `utf8mb4_0900_ai_ci` 排序规则，MySQL 5.7 不识别该 collation，报错信息可能指向不清；不要在 5.7 上直接导入。

**2. 账号密码正确但登录返回 401？**
Sa-Token 会话默认存 Redis。先确认 Redis 可连通、`application.yml` 中 Redis 与 `sa-token` 配置指向同一库号，再检查是否更换过密钥或多实例会话不一致。

**3. 管理端能登录，移动端登录不上？**
管理端与移动端是两套接口层，鉴权与 token 不通用。移动端必须走移动端登录接口重新换取 token，不能直接复用管理后台的 token。

**4. 能不能换成 PostgreSQL？**
底座理论上支持，但需要自行替换 JDBC 驱动、方言与建表脚本；体检业务的分页与批量写入依赖 MyBatis-Plus 数据库方言，未在 PostgreSQL 上实测，不能按「改个配置就行」估算工作量。

**5. 前端开发服务器端口是多少？**
管理后台 `itxinfei-health-web` 的端口由 `.env` 的 `VITE_APP_PORT` 决定（`vite.config` 读取该变量），接口代理目标见 `vite.config` 与 `.env`；移动端 UniApp 按 `npm run dev:h5` 等脚本启动，端口以 UniApp / Vite 输出为准。

**6. 在线演示站怎么进？**
访问 [GitHub Pages](https://itxinfei.github.io/itxinfei-health/) 或 [Cloudflare 镜像](https://itxinfei-health.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / 123456` 登录；演示数据为静态 mock，刷新后恢复初始状态。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [SECURITY.md](SECURITY.md)：安全问题披露方式；
- [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)：社区行为约定；
- [CHANGELOG.md](CHANGELOG.md)：版本变更记录；
- [AGENTS.md](AGENTS.md)：仓库结构、版本基线与协作约定。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交代码前请确保本地编译通过（`mvn -DskipTests compile`），并避免提交 `target/`、`node_modules/` 等构建产物。