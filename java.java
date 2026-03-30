import java.util.Scanner;

public class Assignment1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        int n1 = 4;
        System.out.println(sumOfSquares(n1));

        // Task 2
        int[] arr = {5, 10, 15, 20, 25};
        int n2 = 3;
        System.out.println(sumFirstN(arr, n2));

        // Task 3
        int b = 4;
        int n3 = 3;
        System.out.println(sumOfPowers(b, n3));

        // Task 4
        int n4 = sc.nextInt();
        reversePrint(sc, n4);

        sc.close();
    }

    // Task 1
    public static long sumOfSquares(int n) {
        if (n <= 0) {
            return 0;
        }
        return (long) n * n + sumOfSquares(n - 1);
    }

    // Task 2
    public static long sumFirstN(int[] arr, int n) {
        if (n <= 0) {
            return 0;
        }
        return arr[n - 1] + sumFirstN(arr, n - 1);
    }

    // Task 3
    public static long sumOfPowers(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return power(b, n) + sumOfPowers(b, n - 1);
    }

    public static long power(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return b * power(b, n - 1);
    }

    // Task 4
    public static void reversePrint(Scanner sc, int n) {
        if (n == 0) {
            return;
        }
        int x = sc.nextInt();
        reversePrint(sc, n - 1);
        System.out.print(x + " ");
    }
}