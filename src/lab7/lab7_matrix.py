# lab6_matrix.py
# Програма для створення зубчастого списку, який містить лише заштриховану
# (ромбоподібну) область квадратної матриці.

def generate_pattern(n, symbol):
    """
    Функція створює зубчастий список із заштрихованою діагональною областю.
    :param n: розмір квадратної матриці (n x n)
    :param symbol: символ-заповнювач
    :return: двовимірний зубчастий список (list of lists)
    """
    matrix = []

    for i in range(n):
        row = []
        for j in range(n):
            # Умови, що утворюють ромб усередині квадрата
            if abs(i - n//2) + abs(j - n//2) <= n//2:
                row.append(symbol)
            else:
                row.append(" ")
        matrix.append(row)

    return matrix


def print_matrix(matrix):
    """Функція для гарного виводу матриці"""
    for row in matrix:
        print(" ".join(row))


def main():
    try:
        # Введення розміру матриці
        n = int(input("Введіть розмір квадратної матриці (непарне число ≥ 3): "))
        if n < 3 or n % 2 == 0:
            print("Помилка: потрібно ввести непарне число не менше 3.")
            return

        # Введення символу-заповнювача
        symbol = input("Введіть один символ-заповнювач: ")
        if len(symbol) != 1:
            print("Помилка: потрібно ввести лише один символ!")
            return

        # Генерація та виведення результату
        pattern = generate_pattern(n, symbol)
        print("\nСформована матриця:\n")
        print_matrix(pattern)

    except ValueError:
        print("Помилка: потрібно ввести ціле число.")


if __name__ == "__main__":
    main()
