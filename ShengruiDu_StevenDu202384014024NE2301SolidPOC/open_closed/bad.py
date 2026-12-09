"""OCP violation: every new shape forces an edit inside calculate_area()."""


def calculate_area(shape):
    if shape["type"] == "circle":
        return 3.14159 * shape["radius"] ** 2
    elif shape["type"] == "rectangle":
        return shape["width"] * shape["height"]
    # A triangle would require editing this function again, and again...
    raise ValueError(f"Unsupported shape: {shape['type']}")


if __name__ == "__main__":
    shapes = [
        {"type": "circle", "radius": 2},
        {"type": "rectangle", "width": 3, "height": 4},
    ]
    for shape in shapes:
        print(f"{shape['type']:<10} area = {round(calculate_area(shape), 2)}")
    print("New shape => modify calculate_area() => risk of breaking old cases.")
