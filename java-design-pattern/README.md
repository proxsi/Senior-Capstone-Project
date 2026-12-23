# Strategy Design Pattern P.O.C — TodoList Point System

> Course assignment (SCP8): pick a design pattern from [iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns), study it, and implement a **P.O.C (Proof of Concept)** with your own example.

I chose the **Strategy** design pattern, and reused the business scenario from a web-based TodoList I built earlier — extracting the "score tasks by priority" rule into interchangeable scoring strategies.

---

## 1. What is the Strategy Pattern?

**Strategy** is a **behavioral** design pattern: define a family of algorithms, encapsulate each one in its own class, and make them **interchangeable**. It lets the algorithm vary independently from the client (Context) that uses it.

### The three key roles

| Role | Responsibility | Class in this project |
| --- | --- | --- |
| **Strategy** | Declares the common interface of the algorithm family | `PointStrategy` |
| **ConcreteStrategy** | Concrete algorithm implementations | `BasePointStrategy`, `PriorityWeightedStrategy`, `DoublePointStrategy` |
| **Context** | Holds a strategy reference and delegates the algorithm call to it | `TodoApp` |

---

## 2. Why "scoring points" demonstrates it well

A TodoList awards points when a task is completed, but *how* to score changes with the scenario:

- **Regular user**: earn exactly the task's base points
- **Power user**: higher-priority tasks earn more, encouraging important work first
- **Event period**: every task earns double points

If all these rules were piled into `TodoApp` with `if/else`, every new rule would force a change to the core logic — violating the **Open/Closed Principle**. With the Strategy pattern, adding a new scoring rule only requires a new class; `TodoApp` stays untouched.

---

## 3. The Three Strategies

| Strategy class | Rule | Example (a HIGH task with base point 20) |
| --- | --- | --- |
| `BasePointStrategy` | Base points, no bonus | +20 |
| `PriorityWeightedStrategy` | HIGH×2 / MEDIUM×1.5 / LOW×1 | +40 |
| `DoublePointStrategy` | Everything ×2 | +40 |

---

## 4. Project Structure

```
todo-strategy-pattern/
├── pom.xml                                      # Maven build file
└── src/main/java/com/example/todo/
    ├── Main.java                                # Demo entry point
    ├── TodoApp.java                             # Context
    ├── model/
    │   └── Task.java                            # Task entity (context data)
    └── strategy/
        ├── PointStrategy.java                   # Strategy interface
        ├── BasePointStrategy.java               # ConcreteStrategy A
        ├── PriorityWeightedStrategy.java        # ConcreteStrategy B
        └── DoublePointStrategy.java             # ConcreteStrategy C
```

---

## 5. How to Run

**Option 1: Maven (recommended, one command)**

```bash
mvn compile exec:java -Dexec.mainClass="com.example.todo.Main"
```

**Option 2: Manual compile & run (no Maven required)**

```bash
# Compile (on Windows, specify UTF-8 encoding)
javac -encoding UTF-8 -d out $(find src -name "*.java")
# Run
java -cp out com.example.todo.Main
```

### Sample output

```
========== Strategy Pattern P.O.C: TodoList Point System ==========

▶ Scenario: Regular user (base points)
  Current strategy: Base point strategy (no bonus)
  Completed [LOW] Write weekly report (base 5)       -> +5 points
  Completed [HIGH] Prepare class demo (base 20)      -> +20 points
  Completed [MEDIUM] Tidy up code repo (base 10)     -> +10 points
  Total points: 35

▶ Scenario: Power user (priority weighted)
  Current strategy: Priority weighted strategy
  ...
  Total points: 60

▶ Scenario: Event period (double everything)
  Current strategy: Double point event strategy
  ...
  Total points: 70
```

The exact same "complete a task" flow produces totally different scores just by swapping the strategy — `TodoApp` itself never changes.

---

## 6. Strategy vs. Other Approaches

| Approach | Adding a new rule | Violates Open/Closed? |
| --- | --- | --- |
| `if/else` in the main class | Must modify the main class | Yes |
| Strategy pattern | Only add a new class | No |

## 7. When to Use Strategy

- An object has multiple behaviors that need to be switched
- You want to avoid bulky `if/else` / `switch` branches
- Algorithms must be chosen at runtime (payment methods, sorting, discount rules, etc.)

## References

- Design pattern source repository: [iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns)
- The original web TodoList project (business inspiration for this P.O.C)

---

*中文说明见 [README.zh-CN.md](./README.zh-CN.md)*
