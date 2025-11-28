# Spring Batch + JUnit 5 学习项目

## 项目目标
- 基于 `Spring Batch` 的最小可运行示例，使用 `Maven` 管理依赖。
- 覆盖 `JUnit 5` 的核心与进阶特性，通过完整、可运行的测试示例学习。
- 提供清晰的学习路径与步骤说明，可供学生逐章练习与查阅。

## 环境与快速开始
- 要求 `JDK 17+` 与 `Maven 3.9+`
- 在项目根目录运行：`mvn test`
- 启动应用（不需要运行批处理作业）：`mvn spring-boot:run`

## 项目结构
- 应用入口：`src/main/java/com/example/batchdemo/BatchDemoApplication.java`
- 批处理作业配置：`src/main/java/com/example/batchdemo/config/JobConfig.java`
- 批处理写入器：`src/main/java/com/example/batchdemo/batch/CollectingItemWriter.java`
- 应用配置：`src/main/resources/application.yml`
- 批处理测试：`src/test/java/com/example/batchdemo/batch/BatchJobTest.java`
- JUnit 5 示例：`src/test/java/com/example/batchdemo/junit5/` 目录下各类示例

## 学习路径（建议顺序）
1. 运行全部测试，建立整体直觉
   - 命令：`mvn test`
   - 观察报告：所有测试通过，验证环境正常

2. Spring Batch 入门：理解一个最小作业
   - 阅读作业配置：`src/main/java/com/example/batchdemo/config/JobConfig.java`
   - 要点：`demoJob`、`demoStep`，`ListItemReader` 读取内存数据，`ItemProcessor` 大写转换，`CollectingItemWriter` 写入集合
   - 对应测试：`src/test/java/com/example/batchdemo/batch/BatchJobTest.java`
   - 关键代码定位：
     - `JobConfig.demoStep` 在 `src/main/java/com/example/batchdemo/config/JobConfig.java:35-43`
     - `JobConfig.demoJob` 在 `src/main/java/com/example/batchdemo/config/JobConfig.java:45-51`
     - 批作业测试断言在 `src/test/java/com/example/batchdemo/batch/BatchJobTest.java:22-27`

3. JUnit 5 基础断言与测试方法
   - 文件：`BasicsTest.java`
   - 学习：`@Test`、`Assertions.*`

4. 测试生命周期与实例管理
   - 文件：`LifecycleTest.java`
   - 学习：`@BeforeAll/@AfterAll/@BeforeEach/@AfterEach`、`@TestInstance(PER_CLASS)`

5. 参数化测试
   - 文件：`ParameterizedExamplesTest.java`
   - 学习：`@ParameterizedTest`、`@ValueSource`、`@CsvSource`、`@MethodSource`

6. 嵌套测试与层次结构
   - 文件：`NestedExamplesTest.java`
   - 学习：`@Nested` 构建分层场景

7. 动态测试
   - 文件：`DynamicExamplesTest.java`
   - 学习：`@TestFactory` 生成运行期测试用例

8. 重复与超时控制
   - 文件：`RepeatedAndTimeoutTest.java`
   - 学习：`@RepeatedTest` 与 `assertTimeout`

9. 异常与前置假设
   - 文件：`ExceptionAndAssumptionTest.java`
   - 学习：`assertThrows` 与 `Assumptions.assumeTrue`

10. 临时目录
   - 文件：`TempDirExampleTest.java`
   - 学习：`@TempDir` 管理测试文件系统资源

11. 测试排序与标签
   - 文件：`OrderingAndTaggingTest.java`
   - 学习：`@TestMethodOrder`、`@Order`、`@Tag`

12. 条件化执行
   - 文件：`ConditionalExampleTest.java`
   - 学习：`@EnabledOnOs`、`@EnabledIfSystemProperty`

13. 接口默认方法测试
   - 文件：`HasDefaultTests.java` 与 `InterfaceDefaultMethodTest.java`
   - 学习：在接口中声明通用测试并复用

14. 扩展模型（Extensions）
   - 文件：`CustomExtension.java` 与 `UseCustomExtensionTest.java`
   - 学习：`BeforeAllCallback/BeforeEachCallback/AfterEachCallback/AfterAllCallback` 与 `@ExtendWith`

## 教学建议（每一步如何学）
- 读代码→跑测试→改一行→再跑：带着问题验证每个注解的行为。
- 为每个示例加一个小变体：例如在参数化测试中新增一行 `CsvSource`，观察断言变化。
- 将批作业的 Reader 改为更多数据或不同类型，验证 Processor/Writer 是否仍然正确。
- 在扩展中记录事件顺序，配合断言验证生命周期回调的触发序列。

## 练习方向（按难度渐进）
- 将 `processor` 改为过滤逻辑，仅保留长度大于 2 的元素。
- 为作业添加第二个 Step，并在测试中验证两个 Step 的执行与输出顺序。
- 为参数化测试引入 `@EnumSource` 或外部 `MethodSource`，练习数据驱动。
- 编写一个自定义 `ParameterResolver`，在测试方法参数中注入依赖。

## 运行与验证
- 运行全部测试：`mvn -q -DskipTests=false test`
- 查看批作业测试：`BatchJobTest` 会断言作业状态与输出集合内容。

## 常见问题
- 若未安装 JDK17+，构建将失败；请使用 `java -version` 自检。
- 如需观察批作业执行日志，可运行应用：`mvn spring-boot:run` 并手动触发作业启动逻辑（示例默认不自动运行）。