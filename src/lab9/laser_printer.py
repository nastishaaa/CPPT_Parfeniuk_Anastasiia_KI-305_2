# laser_printer.py
# Похідний клас "Лазерний принтер"

from base_printer import Printer

class LaserPrinter(Printer):
    """Похідний клас, що представляє лазерний принтер."""

    def __init__(self, brand: str, model: str, paper_capacity: int, toner_level: int):
        """
        Ініціалізація лазерного принтера.
        :param toner_level: рівень тонеру (0–100%)
        """
        super().__init__(brand, model, paper_capacity)
        self.toner_level = toner_level

    def print_pages(self, num_pages: int):
        """
        Перевизначення методу друку для перевірки рівня тонеру.
        """
        if self.toner_level <= 0:
            print("Не можна друкувати — чорнило закінчилося.")
            return

        # Викликаємо метод базового класу
        super().print_pages(num_pages)

        toner_used = num_pages * 0.5
        self.toner_level = max(0, self.toner_level - toner_used)

        print(f"Рівень чорнила: {self.toner_level:.1f}%")

    def refill_toner(self):
        """
        Дозаправити чорнило.
        """
        self.toner_level = 100
        print("Чорнила повністю заправлено!")

    def __str__(self):
        return f"{super().__str__()} | Рівень чорнила: {self.toner_level:.1f}%"
