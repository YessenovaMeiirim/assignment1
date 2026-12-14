import java.util.Scanner;

public class Task7 {
    static int calls = 0;

    static void permute(String s, String ans) {
        calls++;
        if (s.length() == 0) {
            System.out.print(ans + " ");
            return;
        }
        pickChar(s, ans, 0);
    }

    static void pickChar(String s, String ans, int i) {
        calls++;
        if (i == s.length()) {
            return;
        }

        char ch = s.charAt(i);
        String rest = s.substring(0, i) + s.substring(i + 1);
        permute(rest, ans + ch);

        pickChar(s, ans, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        permute(s, "");
        System.out.println();
        System.out.println("Calls: " + calls);
    }
}
