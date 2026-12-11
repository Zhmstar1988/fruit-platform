# 安全测试

## OWASP Top 10 覆盖

| # | 风险 | 测试 | 工具 |
|---|------|------|------|
| A01 | 断裂访问控制 | 越权访问 Admin API | OWASP ZAP |
| A02 | 加密失败 | 密码明文/弱 JWT 密钥 | Trivy + Semgrep |
| A03 | 注入 | SQL 注入 / NoSQL / LDAP | ZAP |
| A04 | 不安全设计 | 风控 8 规则覆盖边界 | 人工审查 |
| A05 | 安全配置错误 | 默认密钥/Nacos 密码 | Trivy |
| A06 | 易受攻击组件 | 第三方库 CVE | Trivy + dependabot |
| A07 | 身份认证失败 | 暴力破解/JWT 过期/SSO | OWASP ZAP |
| A08 | 软件和数据完整性 | Log4j/Spring4Shell 等 | Trivy |
| A09 | 安全日志监控 | 审计日志完整性 | 人工 |
| A10 | SSRF | 内部端口探测 | ZAP |
