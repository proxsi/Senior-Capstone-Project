"""LSP violation: Square breaks the Rectangle contract."""


class Rectangle:
    def __init__(self, width, height):
        self.width = width
        self.height = height

    def set_width(self, width):
        self.width = width

    def set_height(self, height):
        self.height = height

    def area(self):
        return self.width * self.height


class Square(Rectangle):
    def __init__(self, size):
        super().__init__(size, size)

    def set_width(self, width):  # silently changes height too
        self.width = self.height = width

    def set_height(self, height):
        self.width = self.height = height


def enlarge(rect):
    """Client code assumes width and height are independent."""
    rect.set_width(5)
    rect.set_height(4)
    return rect.area()


if __name__ == "__main__":
    print("Rectangle ->", enlarge(Rectangle(1, 1)), "(expected 20)")
    print("Square    ->", enlarge(Square(1)), "(expected 20, got 16)")
    print("Same client code, different result: the substitution is not safe.")
