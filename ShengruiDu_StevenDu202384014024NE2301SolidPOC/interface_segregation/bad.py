"""ISP violation: one fat interface forces irrelevant implementations."""

from abc import ABC, abstractmethod


class Worker(ABC):
    @abstractmethod
    def work(self):
        ...

    @abstractmethod
    def eat(self):
        ...

    @abstractmethod
    def charge_battery(self):
        ...


class Human(Worker):
    def work(self):
        print("Human is working")

    def eat(self):
        print("Human is eating")

    def charge_battery(self):
        raise NotImplementedError("Humans have no battery")


class Robot(Worker):
    def work(self):
        print("Robot is working")

    def eat(self):
        raise NotImplementedError("Robots do not eat")

    def charge_battery(self):
        print("Robot is charging")


if __name__ == "__main__":
    Human().work()
    Robot().work()
    print("Both classes are forced to ship methods they can never support.")
