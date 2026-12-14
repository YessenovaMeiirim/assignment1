import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    static int findMax(int[] arr, int i) {
        calls++;
        if (i == arr.length - 1) {
            return arr[i];
        }
        int maxRest = findMax(arr, i + 1);
        if (arr[i] > maxRest) {
            return arr[i];
        } else {
            return maxRest;
        }
    }

    static void readArray(Scanner sc, int[] arr, int i) {
        if (i == arr.length) {
            return;
        }
        arr[i] = sc.nextInt();
        readArray(sc, arr, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Empty array");
            return;
        }

        int[] arr = new int[n];
        readArray(sc, arr, 0);

        System.out.println(findMax(arr, 0));
        System.out.println("Calls: " + calls);
    }
}
