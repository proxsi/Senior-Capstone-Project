# Strategy 设计模式 P.O.C — TodoList 积分系统

> 课程作业（SCP8 Assignment）：从 [iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns) 中选取一个设计模式，研究并用**自己的例子**实现一个 P.O.C（概念验证）。

我选择的是 **Strategy（策略）设计模式**，业务场景复用了我此前做过的「网页版 TodoList」——把其中「按优先级给任务计积分」的核心规则，抽成可随时替换的计分策略。

---

## 一、设计模式是什么

**Strategy（策略）** 属于**行为型**设计模式：定义一族算法，把它们各自封装成独立的类，并让它们可以**相互替换**。策略模式让算法的变化独立于使用它的客户端（Context）。

### 三个核心角色

| 角色 | 说明 | 本项目中的类 |
| --- | --- | --- |
| **Strategy** | 定义算法族公共接口 | `PointStrategy` |
| **ConcreteStrategy** | 具体算法实现 | `BasePointStrategy`、`PriorityWeightedStrategy`、`DoublePointStrategy` |
| **Context** | 持有策略引用，调用它执行算法 | `TodoApp` |

---

## 二、为什么用「积分计分」来演示

TodoList 里一条任务完成后要加分，但「怎么加」的规则会随场景变化：

- 普通用户：任务基础分是多少就加多少
- 进阶用户：高优先级任务加成更多，鼓励先做重要的
- 活动期间：全场统一双倍积分

如果用 `if/else` 把所有规则堆在 `TodoApp` 里，每加一种规则就要改主逻辑，违反**开闭原则**。用策略模式后，每新增一种计分规则，只需新增一个类，`TodoApp` 一行都不用改。

---

## 三、三种策略

| 策略类 | 规则 | 示例（基础分 20 的 HIGH 任务） |
| --- | --- | --- |
| `BasePointStrategy` | 按基础分，无加成 | +20 |
| `PriorityWeightedStrategy` | HIGH×2 / MEDIUM×1.5 / LOW×1 | +40 |
| `DoublePointStrategy` | 全场 ×2 | +40 |

---

## 四、项目结构

```
todo-strategy-pattern/
├── pom.xml                                      # Maven 构建文件
└── src/main/java/com/example/todo/
    ├── Main.java                                # 演示入口
    ├── TodoApp.java                             # Context（上下文）
    ├── model/
    │   └── Task.java                            # 任务实体（上下文数据）
    └── strategy/
        ├── PointStrategy.java                   # Strategy 接口
        ├── BasePointStrategy.java               # ConcreteStrategy A
        ├── PriorityWeightedStrategy.java        # ConcreteStrategy B
        └── DoublePointStrategy.java             # ConcreteStrategy C
```

---

## 五、运行方法

**方式一：Maven（推荐，一键运行）**

```bash
mvn compile exec:java -Dexec.mainClass="com.example.todo.Main"
```

**方式二：手动编译运行（无需 Maven）**

```bash
# 编译（Windows 需指定 UTF-8 编码）
javac -encoding UTF-8 -d out $(find src -name "*.java")
# 运行
java -cp out com.example.todo.Main
```

### 运行输出

```
========== 策略模式 P.O.C：TodoList 积分系统 ==========

▶ 场景：普通用户（基础积分）
  当前策略：基础积分策略（无加成）
  完成 [LOW] 写周报 (基础分 5)              -> +5 分
  完成 [HIGH] 准备下周课堂演示 (基础分 20)       -> +20 分
  完成 [MEDIUM] 整理代码仓库 (基础分 10)       -> +10 分
  累计积分：35 分

▶ 场景：进阶用户（优先级加权）
  当前策略：优先级加权积分策略
  ...
  累计积分：60 分

▶ 场景：活动期间（全场双倍）
  当前策略：双倍积分活动策略
  ...
  累计积分：70 分
```

同一个「完成任务」流程，只是换了策略，积分结果完全不同 —— 而 `TodoApp` 没有任何改动。

---

## 六、策略模式 vs 其他方案

| 方案 | 新增规则时 | 是否违背开闭原则 |
| --- | --- | --- |
| `if/else` 堆在主类 | 需改主类 | 是 |
| 策略模式 | 只新增一个类 | 否 |

## 七、适用场景（何时该用 Strategy）

- 一个对象有多种行为，且行为可切换
- 需要避免臃肿的 `if/else` / `switch` 分支
- 算法在运行时动态切换（如支付方式、排序方式、折扣规则）

## 参考

- 设计模式来源仓库：[iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns)
- 原始网页 TodoList 项目（本 P.O.C 的业务灵感来源）

---

*English version: [README.md](./README.md)*
