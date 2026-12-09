"""DIP applied: the policy depends on an abstraction it does not own."""

from abc import ABC, abstractmethod


class UserRepository(ABC):
    @abstractmethod
    def save(self, record):
        ...


class MySQLRepository(UserRepository):
    def save(self, record):
        print(f"[MySQL] INSERT {record}")


class InMemoryRepository(UserRepository):
    """Used by unit tests: no real database needed."""

    def __init__(self):
        self.rows = []

    def save(self, record):
        self.rows.append(record)
        print(f"[Memory] stored {record} (total={len(self.rows)})")


class UserService:
    def __init__(self, repository):
        # Depends on the abstraction, injected from outside.
        self.repository = repository

    def register(self, name):
        self.repository.save({"table": "users", "name": name})


if __name__ == "__main__":
    UserService(MySQLRepository()).register("Shengrui Du")
    UserService(InMemoryRepository()).register("Shengrui Du")
    print("Storage can be replaced without touching UserService.")
