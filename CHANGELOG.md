# 变更记录

格式参考 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.0.0/)，版本号遵循语义化版本。

## [4.0.1] - 2026-12-25

### 修复

- fix: dev 数据源凭据对齐部署手册口径，恢复 admin 冒烟测试
- fix: IE 提示页字体栈去掉宋体，只保留免费与系统回退字体
- fix: legacy backend commons-fileupload 1.3.1 → 1.6.0
- fix: SQL 种子去若依品牌，OSS 凭据桶名与 SnailJob 组名改 itxinfei
- fix: 容器路径、配置、SQL 种子与前端工具去上游 RuoYi 口径
- fix: 接口 BASE_URL 由已下线的 130 改到 88

### 文档与维护

- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- chore: 环境变量示例注释路径 xfjk-web 改为现目录 itxinfei-health-web
- chore: 同步 lockfile（依赖去 ^/~ 钉版后）
- chore: 前端依赖去 ^/~，钉精确版本
- docs: 清理旧代号，前端栈说明指向现名仓库
- docs: 英文 README 补双平台演示入口、界面截图与 Overview
- chore: 补 itxinfei-health-app 缺失的 package-lock.json
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore(health): 三方授权 client-secret 明文改星号遮蔽


## [4.0.0] - 2026-12-20

本版汇集 v3.0.0（2026-11-30）之后的全部变更：管理端由若依前端迁移至 plus-ui SFC，并落地预约、订单、禁忌、报告、会员与监控等 B1–B9 批次。

### 新增

- 检查项 ext/ref 种子落库，重置逐项快照建表留痕，四链实测入册（B9，README 升 v2.20）
- B8 预约管理收尾——到诊建草稿/延期恢复回未检/项目重置+并发压测
- 报告端 B7 全量落地（判定引擎+危急值+总检链，MinIO 阻塞闭合）
- 服务监控中心关闭登录，后台 iframe 可直接打开
- 会员管理会员/档案侧（B6，17 §1.12）
- 订单导出端点与前端按钮（B5，17 §1.11）
- 取消恢复边实现并本机拉起监控栈（B4，17 §1.10）
- 禁忌规则页迁移为 plus-ui SFC 并统一后台全局布局（B3，17 §1.9）
- B2 预约设置/预约列表两页迁移 plus-ui SFC + 菜单排序与系统工具删除（17 §1.8）
- 检查项/检查组/套餐三页迁移为 plus-ui SFC（B1，17 §1.7）
- 预约设置、订单、禁忌业务模块与管理端页面

### 修复

- 移除登录后的 SSE 问候推送，避免右上角通知弹窗
- 操作日志切面对数组/标量入参解析失败导致日志丢失
- 参数管理新建默认非内置，修复新建参数无法删改
- /app/orders 不传 tab 的 NPE 修复，A3 C 端联调结果回写 13/08/15/README
- 修复检查项页白屏与订单详情弹窗组件兼容问题

### 文档

- 补充常见问题、贡献指南、安全策略与 Issue 模板
- README 重写为产品级说明，去除模板化表述
- 补充监控核验与日志切面修复记录（17 §1.13）
- 回写 401 修复与全站走查清理记录，README 升 v2.17
- 回写 B1 三页迁移与若依清理实施记录，README 升 v2.11
- A2 换栈骨架实施记录入册，六份文档口径追平（v2.10）
- A1 补测收口——Excel导入/订单五按钮/禁忌试算实测回写，补 seed 字符集执行口径并修复 E6 乱码
- e2e 浏览器实测结果回写需求文档，六页实测口径与未测子项逐条列明
- 五份文档实现现状追平至预约/订单/禁忌批次入库事实，forbid-preview 补登公开白名单
- v2.8 收口——遗留两项闭合登记、06/07/08 脚本实跑证据、实现现状追平
- 危急值分页查询口径补登 07/12/19 三份需求文档
- 需求文档一致性审计收尾，修复 15 项实现期必猜缺陷
- 15 号 AI 约束改为零拍板协议，机检脚本补前端规则

### 其他

- 替换 Swagger 联系人与代码生成器默认作者为心飞
- 许可协议由 MIT 统一为 Apache-2.0 并补 NOTICE
- 移除 Vue DevTools 开发浮窗插件
- 移除 itxinfei-health-demo 演示模块与若依前端残留（17 §1.13）
- dev 代理改指 8083（8081 被 reggie 占用导致全站 401）
- 首页改自有品牌页并删除若依演示/租户功能（17 §1.7）
- plus-ui 骨架裁剪工作流残留模块并清空登录页硬编码凭据
- itxinfei-health-web 原地替换为 plus-ui v5.6.2-v2.6.2 骨架并完成 env 对齐
- 删除 itxinfei-health-web 静态页（决策 47 原地替换第一步，历史可取回）
- 取消跟踪 legacy 旧工程、.run 与 scripts 本地脚本
- .gitignore 排除 legacy、.run、scripts 与本地工具目录

> 本文件由此前的提交历史整理，共 105 次提交。后续版本按实际发布节点追加。
