import java.time.Year;
import java.util.Scanner;

public class hwork4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 1. Приветствие ===");
        System.out.print("Введите ваше имя: ");
        String name = scanner.nextLine();

        System.out.print("Введите год рождения: ");
        if (scanner.hasNextInt()) {
            int birthYear = scanner.nextInt();
            int currentYear = Year.now().getValue();
            int age = currentYear - birthYear;
            System.out.println("Привет, " + name + "! Ваш возраст: " + age);
        } else {
            System.out.println("Ошибка: год рождения должен быть целым числом.");
            scanner.next();
        }

        System.out.println("\n=== 2. Оценка по баллам ===");
        System.out.print("Введите количество баллов (0-100): ");
        if (scanner.hasNextInt()) {
            int score = scanner.nextInt();
            if (score < 0 || score > 100) {
                System.out.println("Ошибка: баллы должны быть в диапазоне от 0 до 100.");
            } else if (score >= 85) {
                System.out.println("Ваша оценка: 5");
            } else if (score >= 70) {
                System.out.println("Ваша оценка: 4");
            } else if (score >= 50) {
                System.out.println("Ваша оценка: 3");
            } else {
                System.out.println("Ваша оценка: 2");
            }
        } else {
            System.out.println("Ошибка: введено не целое число.");
            scanner.next();
        }

        System.out.println("\n=== 3. Калькулятор ===");
        System.out.print("Введите первое число: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Ошибка: необходимо ввести число.");
            return;
        }
        double num1 = scanner.nextDouble();

        System.out.print("Введите второе число: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Ошибка: необходимо ввести число.");
            return;
        }
        double num2 = scanner.nextDouble();

        System.out.print("Введите операцию (+, -, *, /): ");
        String operation = scanner.next();

        if (operation.equals("+")) {
            System.out.println("Результат: " + (num1 + num2));
        } else if (operation.equals("-")) {
            System.out.println("Результат: " + (num1 - num2));
        } else if (operation.equals("*")) {
            System.out.println("Результат: " + (num1 * num2));
        } else if (operation.equals("/")) {
            if (num2 == 0) {
                System.out.println("Ошибка: деление на ноль невозможно.");
            } else {
                System.out.println("Результат: " + (num1 / num2));
            }
        } else {
            System.out.println("Ошибка: неизвестная операция.");
        }

        scanner.close();
    }
}
