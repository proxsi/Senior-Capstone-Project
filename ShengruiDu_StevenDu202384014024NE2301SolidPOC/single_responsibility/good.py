"""SRP applied: each class has exactly one reason to change."""


class Order:
    """Business data only."""

    def __init__(self, items):
        self.items = items

    def subtotal(self):
        return sum(price * qty for price, qty in self.items)


class TaxCalculator:
    """One reason to change: tax rules."""

    def __init__(self, rate=0.13):
        self.rate = rate

    def total(self, order):
        return round(order.subtotal() * (1 + self.rate), 2)


class OrderRepository:
    """One reason to change: storage technology."""

    def save(self, order, total):
        print(f"[DB] INSERT INTO orders VALUES ({total})")


class ReceiptPrinter:
    """One reason to change: output format."""

    def print(self, order, total):
        print("=== RECEIPT ===")
        for price, qty in order.items:
            print(f"  item: {price} x {qty}")
        print(f"  TOTAL: {total}")
        print("===============")


if __name__ == "__main__":
    order = Order([(10.0, 2), (5.5, 4)])
    total = TaxCalculator().total(order)
    ReceiptPrinter().print(order, total)
    OrderRepository().save(order, total)
    # Each class now changes independently: new tax rule, new database,
    # or a new receipt layout touches only one file.
