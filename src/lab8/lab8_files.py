import math
import struct

# Функція для обчислення виразу y = ctg(x) / (sin(2x) + 4cos(x))
def calculate_y(x):
    denominator = math.sin(2 * x) + 4 * math.cos(x)
    if denominator == 0 or math.sin(x) == 0:
        raise ValueError("Неможливо обчислити: ділення на нуль.")
    y = (1 / math.tan(x)) / denominator
    return y


# --- Робота з файлами ---
def write_text(filename, data):
    with open(filename, "w", encoding="utf-8") as f:
        for x, y in data:
            f.write(f"x = {x:.3f}, y = {y:.6f}\n")


def read_text(filename):
    with open(filename, "r", encoding="utf-8") as f:
        return f.read()


def write_binary(filename, data):
    with open(filename, "wb") as f:
        for x, y in data:
            f.write(struct.pack("ff", x, y))


def read_binary(filename):
    result = []
    with open(filename, "rb") as f:
        while True:
            bytes_pair = f.read(8)
            if not bytes_pair:
                break
            x, y = struct.unpack("ff", bytes_pair)
            result.append((x, y))
    return result


# --------------------------------------------- 

def main():
    results = []

    # 🔹 Користувач сам вводить x (через кому або пробіл)
    user_input = input("Введіть значення x через пробіл: ")

    # Перетворюємо введені дані у список чисел
    xs = [float(num) for num in user_input.split()]

    # Обчислюємо y для кожного x
    for x in xs:
        try:
            y = calculate_y(x)
            results.append((x, y))
        except ValueError as e:
            print(f"x = {x:.2f}: {e}")

    # Записуємо результати у файли
    write_text("results.txt", results)
    write_binary("results.bin", results)

    # Виводимо результат
    print("\nТекстовий файл:")
    print(read_text("results.txt"))

    print("Двійковий файл:")
    print(read_binary("results.bin"))


if __name__ == "__main__":
    main()
