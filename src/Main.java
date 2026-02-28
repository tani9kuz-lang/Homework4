//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Task 1
        System.out.println("Task 1");
        for (int i = 1; i < 10; i++) {
            System.out.println(i);
        }

        //Task 2
        System.out.println("Task 2");
        for (int c = 10; c > 0; c -= 1) {
            System.out.println(c);
        }

        // Task 3
        System.out.println("Task 3");
        for (int a = 0; a < 17; a += 2) {
            System.out.println(a);
        }

        //Task 4
        System.out.println("Task 4");
        for (int b = 10; b > -10; b -= 1) {
            System.out.println(b);
        }

        //Task 5
        System.out.println("Task 5");
        for (int y = 1904; y < 2096; y += 4) {
            System.out.println(y + " год является високосным");
        }

        //Task 6
        System.out.println("Task 6");
        for (int a = 7; a < 98; a += 7) {
            System.out.println(a);
        }

        //Task 7
        System.out.println("Task 7");
        for (int d = 1; d <= 512; d *= 2) {
            System.out.println(d);
        }

        //Task 8 + task 9
        System.out.println("Task 8 + 9");
        int savings = 29000;
        int total = 0;
        for (int s = 1; s <= 12; s++) {
            total = total + total / 100;
            total = total + savings;
            System.out.println("Месяц " + s + " сумма накоплений равна " + total);
        }

        //Task 10
        System.out.println("Task 10");
        int number = 2;
        int result = 0;
        for (int n = 1; n <= 10; n++) {
            result = number * n;
            System.out.println(number + "*" + n + "=" + result);
        }
    }
}