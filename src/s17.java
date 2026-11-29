import java.util.Scanner;

public class s17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        StringBuilder result = new StringBuilder(s);

        System.out.println(result.reverse());
    }
}