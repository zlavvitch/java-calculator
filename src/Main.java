
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double currentResult = 0;
        boolean hasResult = false;

        System.out.println("=== JAVA CALCULATOR ===");
        System.out.println("Введите S для выхода.");

        while (true) {
            double firstNumber;

            if (hasResult) {
                System.out.println("\nТекущий результат: " + currentResult);
                System.out.print("Первое число (Enter — продолжить, C — сбросить): ");

                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("s")) {
                    break;
                }

                if (input.equalsIgnoreCase("c")) {
                    hasResult = false;
                    System.out.println("Результат сброшен.");
                    continue;
                }

                if (input.isEmpty()) {
                    firstNumber = currentResult;
                } else {
                    try {
                        firstNumber = Double.parseDouble(input);
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: введите число.");
                        continue;
                    }
                }

            } else {
                System.out.print("\nВведите первое число: ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("s")) {
                    break;
                }

                try {
                    firstNumber = Double.parseDouble(input);
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: введите корректное число.");
                    continue;
                }
            }

            System.out.print("Введите операцию (+, -, *, /): ");
            String operation = scanner.nextLine().trim();

            if (operation.equalsIgnoreCase("s")) {
                break;
            }

            if (operation.equalsIgnoreCase("c")) {
                hasResult = false;
                System.out.println("Результат сброшен.");
                continue;
            }

            if (!operation.equals("+")
                    && !operation.equals("-")
                    && !operation.equals("*")
                    && !operation.equals("/")) {
                System.out.println("Ошибка: неизвестная операция.");
                continue;
            }

            System.out.print("Введите второе число: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("s")) {
                break;
            }

            double secondNumber;

            try {
                secondNumber = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
                continue;
            }

            if (operation.equals("/") && secondNumber == 0) {
                System.out.println("Ошибка: деление на ноль невозможно.");
                System.out.println("Текущий результат не изменён.");
                continue;
            }

            Calculator calculator = new Calculator();

            try {
                currentResult = calculator.calculate(
                        firstNumber,
                        operation,
                        secondNumber
                );

                hasResult = true;
                System.out.println("Результат: " + currentResult);

            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            hasResult = true;

            System.out.println("Результат: " + currentResult);
        }

        System.out.println("\nКалькулятор завершил работу.");
        scanner.close();
    }
}
