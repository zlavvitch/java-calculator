
public class Calculator {

    public double calculate(double firstNumber, String operation, double secondNumber) {

        switch (operation) {
            case "+":
                return firstNumber + secondNumber;

            case "-":
                return firstNumber - secondNumber;

            case "*":
                return firstNumber * secondNumber;

            case "/":
                if (secondNumber == 0) {
                    throw new ArithmeticException("Деление на ноль невозможно");
                }
                return firstNumber / secondNumber;

            default:
                throw new IllegalArgumentException("Неизвестная операция");
        }
    }
}
