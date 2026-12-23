# Builder 模式 POC —— 备忘录创建

参考仓库：[iluwatar/java-design-patterns · Builder](https://github.com/iluwatar/java-design-patterns/tree/master/builder)

## 模式意图

Builder（建造者）把复杂对象的**构建过程**和它的**表示**分开，让同样的构建步骤可以产出不同的对象。
在 Java 里最典型的用途是解决 **“重叠构造器”反模式**（telescoping constructor）：参数一多，
`new Memo(title, content, tags, pinned, done, ...)` 既难读又容易传错位置。

## 本示例的角色对应

| 模式角色 | 本示例的类 | 说明 |
| --- | --- | --- |
| Product（产品） | `Memo` | 不可变对象，构造方法私有，只能由 Builder 创建 |
| Builder（建造者） | `MemoBuilder` | 链式方法 `content()` `tag()` `pinned()` `done()`，`build()` 统一校验 |
| Director（指挥者） | `MemoDirector` | 预设常用流程：随手记、待办、置顶公告 |
| Client（客户端） | `BuilderDemo` | 演示链式构建、Director 预设、参数校验、不可变性 |

## 为什么适合备忘录

一条备忘有 5 个字段，但只有标题必填：

```java
Memo memo = new MemoBuilder("复习设计模式")
        .content("重点看 Builder 和 Factory")
        .tag("学习")
        .tag("课程")
        .pinned(true)
        .build();
```

- 可选字段不用一个个传 `null` 或 `false`
- 字段顺序不再重要，读到代码就知道在设什么
- 校验集中在 `build()`：标签最多 5 个
- `Memo` 本身不可变，`getTags()` 返回只读列表

## 运行

需要 JDK 8 或更高版本。在 `design-pattern-poc/builder` 目录下执行：

```bash
javac -d out src/*.java
java -cp out BuilderDemo
```

Windows 控制台中文乱码时先执行 `chcp 65001`，或运行：

```bash
java -Dstdout.encoding=UTF-8 -cp out BuilderDemo
```

## 程序输出

```
=== Builder 模式 POC：备忘录创建 ===

[1] 直接使用 Builder 链式构建：
[置顶] 复习设计模式
    内容：重点看 Builder 和 Factory
    标签：学习, 课程
交实验报告 (已完成)
    内容：已发邮件给老师
    标签：学习

[2] 通过 Director 构建常用类型：
记得买牛奶
准备周五答辩
    内容：截止日期：12 月 20 日
    标签：待办
[置顶] 课程通知
    内容：下节课带电脑，检查 POC
    标签：重要

[3] 参数校验演示：
标题为空 → 标题不能为空
标签超过 5 个 → 标签最多 5 个，当前 6 个

[4] 不可变性演示：
修改 tags 被拒绝：UnsupportedOperationException
学习备忘的标签仍是：[学习, 课程]
```

## 优缺点

**优点**
- 构建过程清晰，链式调用可读性好
- 可选参数有默认值，不强制全部传入
- 校验时机可控，产品可以是不可变对象

**缺点**
- 类数量增加（Product + Builder + 可能还有 Director）
- 字段很多时 Builder 本身也比较长；字段较少时直接用构造方法更简单

## 目录结构

```
builder/
├── src/
│   ├── Memo.java          # Product
│   ├── MemoBuilder.java   # Builder
│   ├── MemoDirector.java  # Director
│   └── BuilderDemo.java   # Client / 入口
└── README.md
```
