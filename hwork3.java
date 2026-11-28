public class hwork3 {

    public static void main(String[] args) {

        int number = 472;
        int hundreds = number / 100;
        int tens = (number / 10) % 10;
        int units = number % 10;
        int digitSum = hundreds + tens + units;
        System.out.println("1. Сумма цифр числа " + number + ": " + digitSum);

        System.out.println("------------------------------------------");

        int totalSeconds = 3725;
        int hours = totalSeconds / 3600;
        int remainingSeconds = totalSeconds % 3600;
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;
        System.out.printf("2. Время в формате чч:мм:сс: %02d:%02d:%02d%n", hours, minutes, seconds);

        System.out.println("------------------------------------------");

        System.out.println("3. Приведение типов:");

        int intNumber = 42;
        double implicitDouble = intNumber;
        System.out.println("Неявное приведение : " + implicitDouble);

        double doubleNumber = 42.85;
        int explicitInt = (int) doubleNumber;
        System.out.println("Явное приведение : " + explicitInt);

        double price = 9.99;
        int truncated = (int) price;
        long rounded = Math.round(price);
        System.out.println("(int) 9.99 = " + truncated + ", а Math.round(9.99) = " + rounded);

        int intDivision = 5 / 2;
        double doubleDivision = 5 / 2.0;
        System.out.println("Целочисленное деление (5 / 2) = " + intDivision);
        System.out.println("Дробное деление (5 / 2.0) = " + doubleDivision);
    }
}
