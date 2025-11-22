# base_printer.py
# Базовий клас "Принтер"

class Printer:
    """Базовий клас, що описує загальні властивості принтера."""

    def __init__(self, brand: str, model: str, paper_capacity: int):
        """
        Ініціалізація базового класу Printer.
        :param brand: Назва бренду
        :param model: Модель принтера
        :param paper_capacity: Ємність лотка для паперу (кількість аркушів)
        """
        self.brand = brand
        self.model = model
        self.paper_capacity = paper_capacity
        self.current_paper = paper_capacity  # поточна кількість аркушів

    def print_pages(self, num_pages: int):
        """
        Метод для друку певної кількості сторінок.
        """
        if num_pages <= 0:
            print("Кількість сторінок має бути більшою за нуль.")
            return

        if num_pages > self.current_paper:
            print(f"Недостатньо паперу. Доступно лише {self.current_paper} сторінок.")
        else:
            self.current_paper -= num_pages
            print(f"Надруковано {num_pages} сторінок. Залишилось {self.current_paper}.")

    def refill_paper(self):
        """
        Заправити принтер папером до максимальної місткості.
        """
        self.current_paper = self.paper_capacity
        print("Принтер заповнено.")

    def __str__(self):
        """
        Рядкове представлення об'єкта.
        """
        return f"{self.brand} {self.model} (паперу: {self.current_paper}/{self.paper_capacity})"


