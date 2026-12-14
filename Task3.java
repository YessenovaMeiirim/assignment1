import java.util.Scanner;

public class Task3 {
    static int calls1 = 0;
    static int calls2 = 0;
    static long pow1(long a, long n, long m) {
        calls1++;
        if (m == 1) return 0;
        if (n == 0) return 1 % m;
        return ((a % m) * pow1(a, n - 1, m)) % m;
    }

    static long pow2(long a, long n, long m) {
        calls2++;
        if (m == 1) return 0;
        if (n == 0) return 1 % m;

        long half = pow2(a, n / 2, m);
        long res = (half * half) % m;

        if (n % 2 == 1) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        System.out.println("Fast: " + pow2(a, n, m) + " (calls: " + calls2 + ")");

        if (n > 20000) {
            System.out.println("Linear: stack overflow for big n");
        } else {
            System.out.println("Linear: " + pow1(a, n, m) + " (calls: " + calls1 + ")");
        }
    }
}