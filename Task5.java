import java.util.Scanner;

public class Task5 {
    static int calls = 0;

    static void mystery(int n) {
        calls++;
        if (n <= 0) return;
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        mystery(n);
        System.out.println();
        System.out.println("Calls: " + calls);
    }
}