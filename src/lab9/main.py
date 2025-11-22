# main.py
# Точка входу в програму

from laser_printer import LaserPrinter

def main():
    print("=== Симуляція роботи лазерного принтера ===\n")

    # Створення об'єкта похідного класу
    hp_printer = LaserPrinter("HP", "LaserJet Pro M15a", 100, 80)

    print(hp_printer)
    print()

    # Друк документів
    hp_printer.print_pages(30)
    hp_printer.print_pages(80)
    print()

    # Поповнення паперу
    hp_printer.refill_paper()

    # Дозаправка тонеру
    hp_printer.refill_toner()

    print()
    print("Стан принтера зараз:")
    print(hp_printer)

if __name__ == "__main__":
    main()

