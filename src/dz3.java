import java.util.InputMismatchException;
import java.util.Scanner;

class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class dz3 {
    public static void task() {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Введите положительное число: ");
                number = scanner.nextInt();

                if (number < 0) {
                    throw new NegativeNumberException("Отрицательное число не допускается.");
                }

                int result = 100 / number;
                System.out.println("Результат: 100 / " + number + " = " + result);
                validInput = true;
            } catch (ArithmeticException e) {
                System.out.println("Ошибка: деление на ноль. Попробуйте снова.");
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введено нечисловое значение. Попробуйте снова.");
                scanner.next();
            } catch (NegativeNumberException e) {
                System.out.println("Ошибка: " + e.getMessage() + " Попробуйте снова.");
            }
        }

        scanner.close();
    }
}
