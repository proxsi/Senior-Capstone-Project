"""LSP applied: subtypes honour the contract of the abstraction."""

from abc import ABC, abstractmethod


class Shape(ABC):
    @abstractmethod
    def area(self):
        """Contract: returns the area, never mutates other dimensions."""


class Rectangle(Shape):
    def __init__(self, width, height):
        self.width = width
        self.height = height

    def area(self):
        return self.width * self.height


class Square(Shape):
    def __init__(self, size):
        self.size = size

    def area(self):
        return self.size ** 2


def report(shape):
    """Works for any Shape: no subtype changes the meaning of the call."""
    return shape.area()


if __name__ == "__main__":
    for shape in (Rectangle(5, 4), Square(4)):
        print(f"{type(shape).__name__:<10} area = {report(shape)}")
    print("Square is no longer a Rectangle, so no inherited setter can lie.")
