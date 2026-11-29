import java.util.Scanner;

public class s14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (s.indexOf(c) == s.lastIndexOf(c)) {
                System.out.println(c);
                break;
            }
        }
    }
}