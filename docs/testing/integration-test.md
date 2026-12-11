# 集成测试

## TestContainers 模式

```java
@SpringBootTest
@Testcontainers
class FruitIntegrationTest {
    @Container static MySQLContainer mysql = new MySQLContainer("mysql:8.0.33");
    @Container static GenericContainer redis = new GenericContainer("redis:7.2").withExposedPorts(6379);
    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", mysql::getJdbcUrl);
        r.add("spring.redis.host", redis::getHost);
        r.add("spring.redis.port", () -> redis.getMappedPort(6379));
    }
    @Test void createAndQueryFruit() { ... }
}
```
