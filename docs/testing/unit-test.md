# 单元测试

## 结构

```
src/test/java/com/fruit/{service}/
├── service/impl/{Service}ImplTest.java
├── controller/{Controller}Test.java
└── util/TraceUtilTest.java
```

## Mock 策略

```java
@ExtendWith(MockitoExtension.class)
class FruitServiceTest {
    @Mock FruitMapper mapper;
    @InjectMocks FruitServiceImpl svc;

    @Test void getById_whenExists() {
        when(mapper.selectById(1L)).thenReturn(FruitDO.builder().id(1L).name("苹果").build());
        FruitDTO dto = svc.getById(1L);
        assertEquals("苹果", dto.getName());
    }

    @Test void getById_whenMissing() {
        when(mapper.selectById(999L)).thenReturn(null);
        assertThrows(FruitNotFoundException.class, () -> svc.getById(999L));
    }
}
```
