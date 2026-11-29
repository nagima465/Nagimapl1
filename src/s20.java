import java.util.Scanner;

public class s20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().toLowerCase();

        String[] words = s.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += Character.toUpperCase(words[i].charAt(0));
                result += words[i].substring(1);
                result += " ";
            }
        }

        System.out.println(result.trim());
    }
}