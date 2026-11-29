import java.util.Scanner;

public class s21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        char operation = sc.next().charAt(0);
        double b = sc.nextDouble();

        if (operation == '+') {
            System.out.println(a + b);
        } else if (operation == '-') {
            System.out.println(a - b);
        } else if (operation == '*') {
            System.out.println(a * b);
        } else if (operation == '/') {
            System.out.println(a / b);
        }
    }
}