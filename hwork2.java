public class hwork2 {
    public static void main(String[] args) {

        //1
        String name = "Эрик";
        int age = 20;
        double height = 178.5;
        float weight = 72.3f;
        boolean isStudent = true;

        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
        System.out.println("Рост: " + height);
        System.out.println("Вес: " + weight);
        System.out.println("Студент: " + isStudent);

        //2

        System.out.println("byte: " + Byte.MIN_VALUE + " ... " + Byte.MAX_VALUE);
        System.out.println("short: " + Short.MIN_VALUE + " ... " + Short.MAX_VALUE);
        System.out.println("int: " + Integer.MIN_VALUE + " ... " + Integer.MAX_VALUE);
        System.out.println("long: " + Long.MIN_VALUE + " ... " + Long.MAX_VALUE);
        System.out.println("float: " + Float.MIN_VALUE + " ... " + Float.MAX_VALUE);
        System.out.println("double: " + Double.MIN_VALUE + " ... " + Double.MAX_VALUE);

        //3
        int maxInt = Integer.MAX_VALUE;
        int overflow = maxInt + 1;
        System.out.println("Integer.MAX_VALUE + 1 = " + overflow);

        //4
        System.out.println("\n=== 4. Обмен значениями ===");

        int a = 15;
        int b = 42;

        int temp = a;
        a = b;
        b = temp;
        System.out.println("№1: a = " + a + ", b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("№2: a = " + a + ", b = " + b);
    }
}
