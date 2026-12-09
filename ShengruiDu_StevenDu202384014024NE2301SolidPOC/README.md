# SOLID Principles POC

**Student:** Shengrui Du (杜晟瑞 / Steven Du) · **ID:** 202384014024 · **Class:** NE2301

A small, runnable proof of concept for the five SOLID object-oriented design
principles. Every principle is shown twice: `bad.py` contains code that violates the
principle, and `good.py` contains the refactored version that follows it. Both versions
run and print their output, so the difference can be observed directly.

## What is SOLID?

SOLID is a set of five design principles that keep object-oriented code maintainable,
extensible and testable. Each principle removes one specific source of fragility:
classes that change for unrelated reasons, conditionals that grow with every feature,
subtypes that break client expectations, interfaces that force unused methods, and
business logic glued to concrete infrastructure.

## Repository layout

```
solid_poc/
├── README.md
├── run_all.py                        # runs all ten demos in order
├── single_responsibility/            # SRP
│   ├── bad.py
│   └── good.py
├── open_closed/                      # OCP
│   ├── bad.py
│   └── good.py
├── liskov_substitution/              # LSP
│   ├── bad.py
│   └── good.py
├── interface_segregation/            # ISP
│   ├── bad.py
│   └── good.py
└── dependency_inversion/             # DIP
    ├── bad.py
    └── good.py
```

## The five principles

### 1. Single Responsibility Principle (SRP)

> A class should have one, and only one, reason to change.

- `bad.py` — `Order` computes the total, writes to the database and prints the receipt.
  Tax rules, storage technology and receipt formatting all force edits to the same class.
- `good.py` — the same behaviour is split into `Order`, `TaxCalculator`,
  `OrderRepository` and `ReceiptPrinter`. A change to any one concern touches one class.

### 2. Open/Closed Principle (OCP)

> Software entities should be open for extension but closed for modification.

- `bad.py` — `calculate_area()` branches on the shape type; supporting a new shape means
  editing a working function and risking regressions in existing branches.
- `good.py` — an abstract `Shape` declares `area()`, and each shape implements it.
  `Triangle` was added without modifying `Circle` or `Rectangle`.

### 3. Liskov Substitution Principle (LSP)

> Subtypes must be substitutable for their base types without altering correctness.

- `bad.py` — `Square` extends `Rectangle` but overrides the setters so that setting the
  width also changes the height. Client code that resizes a rectangle returns 16 instead
  of the expected 20.
- `good.py` — `Rectangle` and `Square` are siblings under `Shape`, so no subtype can
  contradict a setter contract; any `Shape` returns a trustworthy `area()`.

### 4. Interface Segregation Principle (ISP)

> Clients should not be forced to depend on methods they do not use.

- `bad.py` — one `Worker` interface declares `work()`, `eat()` and `charge_battery()`.
  `Human` must raise on `charge_battery()` and `Robot` must raise on `eat()`.
- `good.py` — the fat interface is split into `Workable`, `Eatable` and `Rechargeable`;
  `Human` implements the first two and `Robot` implements the first and third, with no
  dead methods.

### 5. Dependency Inversion Principle (DIP)

> High-level modules should depend on abstractions, not on concrete details.

- `bad.py` — `UserService` constructs `MySQLDatabase()` itself, so replacing the database
  or testing the service requires editing the service.
- `good.py` — `UserService` receives a `UserRepository` abstraction; `MySQLRepository`
  and `InMemoryRepository` are injected, so storage can change without touching the
  policy and the service is testable without a database.

## How to run

Requires Python 3.8+ and no third-party packages.

Run a single demo:

```bash
cd solid_poc
python single_responsibility/bad.py
python single_responsibility/good.py
```

Run every demo in one pass:

```bash
cd solid_poc
python run_all.py
```

Compare the two outputs of the same principle: the bad version shows the concrete defect
in its printed result, and the good version shows the corrected behaviour while keeping
the same scenario.

## Notes

- All comments and output are in English.
- Each file is a self-contained script under roughly 60 lines, so any single principle
  can be explained in under a minute.
- No frameworks, no dependencies, no build step: the point is the design, not tooling.
