# 契约测试

## Feign Client 契约

```java
@SpringBootTest
class FruitFeignContractTest {
    @Test void getFruitById_contract() {
        FruitFeign feign = mock(FruitFeign.class);
        when(feign.ping()).thenReturn(Result.ok("pong"));
        ServiceResponse sr = new ServiceResponse<>(feign).matches(mockMvc);
        assertThat(sr.isSuccess()).isTrue();
    }
}
```

## RocketMQ Topic 契约

生产者 EventBuilder.build() 和消费者 @RocketMQMessageListener 之间的数据结构必须保持兼容。变更前用 Consumer 消费老版本消息确认向后兼容。
