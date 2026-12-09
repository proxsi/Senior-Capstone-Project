"""ISP applied: small role-based interfaces, no dead methods."""

from abc import ABC, abstractmethod


class Workable(ABC):
    @abstractmethod
    def work(self):
        ...


class Eatable(ABC):
    @abstractmethod
    def eat(self):
        ...


class Rechargeable(ABC):
    @abstractmethod
    def charge_battery(self):
        ...


class Human(Workable, Eatable):
    def work(self):
        print("Human is working")

    def eat(self):
        print("Human is eating")


class Robot(Workable, Rechargeable):
    def work(self):
        print("Robot is working")

    def charge_battery(self):
        print("Robot is charging")


if __name__ == "__main__":
    Human().work()
    Human().eat()
    Robot().work()
    Robot().charge_battery()
    print("Each class implements only the roles it truly supports.")
