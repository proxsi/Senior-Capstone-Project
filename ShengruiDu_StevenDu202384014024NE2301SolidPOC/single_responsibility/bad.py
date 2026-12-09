"""SRP violation: one class does pricing, persistence and presentation."""


class Order:
    def __init__(self, items):
        self.items = items

    # Responsibility 1: business calculation
    def total(self):
        return sum(price * qty for price, qty in self.items)

    def total_with_tax(self, rate=0.13):
        return round(self.total() * (1 + rate), 2)

    # Responsibility 2: persistence
    def save_to_database(self):
        # Pretend this writes to MySQL. Any schema change forces an edit here.
        print(f"[DB] INSERT INTO orders VALUES ({self.total_with_tax()})")
        return True

    # Responsibility 3: presentation
    def print_receipt(self):
        print("=== RECEIPT ===")
        for price, qty in self.items:
            print(f"  item: {price} x {qty}")
        print(f"  TOTAL: {self.total_with_tax()}")
        print("===============")


if __name__ == "__main__":
    order = Order([(10.0, 2), (5.5, 4)])
    order.print_receipt()
    order.save_to_database()
    # Problem: three unrelated reasons to change this single class
    # (tax rules, database engine, receipt layout) all live here.
