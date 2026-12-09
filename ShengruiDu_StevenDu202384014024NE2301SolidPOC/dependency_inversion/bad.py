"""DIP violation: the high-level policy builds its own low-level detail."""


class MySQLDatabase:
    def save(self, record):
        print(f"[MySQL] INSERT {record}")


class UserService:
    def __init__(self):
        # Hard dependency: the policy is glued to one concrete database.
        self.db = MySQLDatabase()

    def register(self, name):
        self.db.save({"table": "users", "name": name})


if __name__ == "__main__":
    UserService().register("Shengrui Du")
    print("Switching to PostgreSQL or a mock requires editing UserService.")
