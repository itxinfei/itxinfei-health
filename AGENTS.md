# AGENTS.md — itxinfei-health 协作约定（AI / 人 通用）

> 全局通用规则真源：`~/.aiglobal/.rulesync/rules/`（Claude Code / Codex / 豆包等统一读，含 sql、logging、java、frontend、demo-gate、版本基线等专题）。本文件只写本项目特有约定，没覆盖到的按全局规则办；冲突时安全与数据一致性优先。

本仓库是「心飞健康」（itxinfei-health），底座 RuoYi-Vue-Plus 5.6.2。任何 agent 接手前先读这两份，再动手：

1. **`docs/技术选型与版本基线.md`** —— 版本基线，**锁死**。改 `pom.xml` / `package.json` / `docker-compose*.yml` 的版本前必读。
2. **`docs/requirements/README.md`** —— 需求与开发规范总纲索引；实现进度只看 `docs/requirements/STATUS.md`。

## 版本铁律（违反即打回）

- JDK **25**、Spring Boot **4.0.10**、Jackson **3**（`tools.jackson`）、MySQL **8.4.13**（tag 写死补丁号，不用 9.x）。
- **禁止**把 Spring Boot 改回 `4.0.9` 及更低，**禁止**擅自跨线改到 `4.1.x` / `4.2.x`（4.2 刚 GA，Spring Cloud 2026.0 仍 RC）。变更须走基线文档 §5 流程：批准 → 落地 → 回写基线表 + `17` 决策记录 + `CHANGELOG`。
- 禁止在无关业务改动里顺带升降依赖版本或改 `package-lock.json`。
- 禁止回退 Jackson 3 到 `com.fasterxml.jackson`。

## 代码与门禁

- 包路径：`com.itxinfei.health.health.<module>`；跨模块只经 `service` 接口。
- 日期用 `java.time`，禁止 `java.util.Date`（Entity 映射除外）。
- 提交前跑门禁：`powershell -ExecutionPolicy Bypass -File scripts\check-deny.ps1`，要求 **ERROR 0**。
- 新测试类须加 `@Tag("dev")`，跑测试用 `-DskipTests=false`（根 pom 默认 `skipTests=true`）。

## 工装

- JDK：`D:\Program Files\Java\jdk-25.0.5.1`；Maven：`D:\devops\apache-maven-3.9.16\bin\mvn.cmd`。
- 后端 dev：`itxinfei-health-admin` 8083（8081 常被占）；前端 dev：`itxinfei-health-web` 8080（`/dev-api` → 8083）。
- 跑含中文的 SQL 必须显式 `--default-character-set=utf8mb4`，否则菜单名会双重编码乱码。

## 提交

- 中文提交信息，格式 `type: 简述`（`feat` / `fix` / `docs` / `chore` / `build` / `refactor` / `test`）。
- 不提交构建产物、IDE 目录、备份副本、密钥文件（`.gitignore` 已覆盖，新增例外需说明）。

## 中间件地址约定（2026-11-24，禁改回）

dev/local 与共享默认配置统一指向共用中间件栈 **192.168.20.88** + 默认端口：MySQL 3306、Redis 6379、Nacos 8848/9848、MinIO 9000/9001、RabbitMQ 5672/15672、Elasticsearch 9200。

以下历史值已废弃，**禁止改回**：`192.168.20.130`、`192.168.20.131`、`192.168.20.133`、`172.168.20.222`、`192.168.200.128`、`localhost`、`127.0.0.1`；以及端口 `3307`、`3308`、`6380`、`6381`、`8858`、`9858`、`19200`、`9005`、`19005`、`19006`、`9100`、`9101`、`18080`。

原因与地址/端口映射表见 `D:\MyCode\部署手册-中间件与数据.md` §14。prod 配置由环境变量覆盖，不在此约定内。

## UI 硬约束（全局注入）

> 本节由 agent-kit/init-project.ps1 从 ~/.aiglobal/.rulesync/rules/CLAUDE.md 第 7、8 节注入。
> 改规则请改真源后重新分发，不要手改本节。工具链：~/.aiglobal/ui-kit/（体检 audit.py、安装 init.ps1）。

### UI 硬约束（细则）
设计 skill 只定视觉方向，替代不了三条铁律；多套设计理念在场以项目根 `DESIGN.md` 为准；同一任务只用一个显式 `/` 调用的设计 skill。

#### 7.1 三条铁律
1. 只用 token 不写字面量：颜色 `var(--brand)`、间距 `var(--space-4)`、圆角 `var(--radius-md)`；禁裸 `#F74346`/`padding: 18px`/`border-radius: 10px`，禁模板 `style="..."`。例外：token 定义文件（`tokens.*`/`variables.*`/`theme/*`/`src/style(s)/`）允许字面量。
2. 不跟组件库打架：TDesign 覆盖 `--td-*`、Element Plus 覆盖 `--el-*`；禁新增 `:deep()` 与 `!important`，组件不够用就在项目内包一层。
3. 先规范后页面：项目根没 `DESIGN.md` 先建，没规范不许写页面。

#### 7.2–7.3 动笔前后
动手前：读项目根 `DESIGN.md`（没有先 `pwsh ~/.aiglobal/ui-kit/init.ps1` 生成），体检 `audit.py` 得分 <60 只改当前这屏禁全局重构。写完必查：`npm run ui:check`（守卫配置 `stylelint.ui-guard.*`，按存量基线比较）本次新增裸值与 `!important` 为 0；五态齐全（空/加载/错误/超长/超多）；同一动作全站一个名字；playwright 截桌面+手机各一张看过再交付。

#### 7.4 AI 味禁止清单
渐变文字、紫蓝渐变按钮、毛玻璃、emoji 当图标、假状态徽章与闪烁小圆点、卡片套卡片超两层、左侧彩色竖条当强调、所有元素同一圆角、编造数据、「现代化/简洁/优雅」空话、「以上就是…」式结尾。

#### 7.5–7.7 布局与居中硬约束
断点看 `window.innerWidth`（Win11 150% 缩放下 1920 物理屏只有 1280 CSS 宽）；`>=1280` 侧栏完整常显。布局链每层可收缩（flex `flex: 1 1 0; min-width: 0`，grid `repeat(n, minmax(0,1fr))`）。表格先做列宽预算，超预算按「合并副字段→下沉抽屉→减列」处理，禁文字截断与横向滚动甩操作列；`el-table` 操作列不默认 `fixed="right"`。验收四档 1280/1366/1440/1920 × 125%/150% 缩放：`scrollWidth <= innerWidth`、`table.scrollWidth === table.clientWidth`；FAIL 不许交付（门禁 `layout-gate/audit.mjs`）。弹窗正文 `.ant-modal-body { overflow-x: clip }`，禁只用 `overflow: hidden` 罩溢出。
整屏分栏两栏各自独立居中（flex/grid），禁 `position: absolute` 硬顶坐标、禁写死 `height: 440px`（用 min-height + 自适应），居中容器外包 `margin-block: auto` 内层；验收 Playwright 量内容块中心 = 栏中心，误差 ≤2px，四档都量。模板复制到新项目必须重新量（事故留档：心飞呼叫左栏空 470px、心飞权限表单偏低 40px）。完整代码模板与案例见 `frontend.md`「整屏页与分栏页必须真居中」。

### 8. 冻结快照
改 pom 版本、支付接入、中间件镜像 tag 前：读 `~/.aiglobal/.rulesync/rules/版本基线.md`（全局规则目录，含支付技术栈锁定）「当前定版」表（版本号唯一副本，2026-12-23 起，其他文档一律引用它），要现场取证时按 `D:\MyCode\部署手册-中间件与数据.md` §2.3 实测，不凭记忆、不按其他组件版本号类推。改完跑 sync-rules.ps1 分发。

# 9. 双形态同步（微服务 ↔ 单体）
心飞物流TMS 有两套部署形态：微服务版（`D:\MyCode\itxinfei-logistics`，11 服务 + 网关 8760）与单体版（`D:\MyCode\itxinfei-logistics-monolith`，单进程 8080）。**微服务新增的每一个功能，单体版必须有同等能力；两边只允许差部署形态，不允许差功能。**

动手细节读同目录 `monolith.md`（BFF 类名前缀、配置类排除、页面入口、网关前缀、三端产物构建），同步后按其中「验收」逐项跑，缺一项算没做完。

## 文档入口（全局注入）

> 若项目根存在 `.ai/ENTRY.md`，开工前先读它：按任务类型给路由表、列禁读史料清单、定冲突裁决顺序（定案 > 规格 > 字典 > 接口 > 代码）。
> 不要遍历 `docs/` 全目录找资料；`docs/需求文档/_archive/`、`docs/new/`、`docs/architecture/` 是史料，禁止作为实现依据。
> 机器可读契约在 `.ai/contracts/`（如 `schema.sql`），按需 grep 定位，不要通读全文。
