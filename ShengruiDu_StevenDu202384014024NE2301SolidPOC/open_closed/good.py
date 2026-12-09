"""OCP applied: a new shape is added without editing existing code."""

from abc import ABC, abstractmethod


class Shape(ABC):
    @abstractmethod
    def area(self):
        """Every shape knows how to compute its own area."""


class Circle(Shape):
    def __init__(self, radius):
        self.radius = radius

    def area(self):
        return 3.14159 * self.radius ** 2


class Rectangle(Shape):
    def __init__(self, width, height):
        self.width = width
        self.height = height

    def area(self):
        return self.width * self.height


class Triangle(Shape):
    """Added later: no existing class was modified."""

    def __init__(self, base, height):
        self.base = base
        self.height = height

    def area(self):
        return 0.5 * self.base * self.height


if __name__ == "__main__":
    shapes = [Circle(2), Rectangle(3, 4), Triangle(6, 3)]
    for shape in shapes:
        print(f"{type(shape).__name__:<10} area = {round(shape.area(), 2)}")
