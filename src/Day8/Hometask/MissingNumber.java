package Day8.Hometask;

import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N - 1];

        for (int i = 0; i < N - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int total = N * (N + 1) / 2;
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Missing Number: " + (total - sum));
    }
}
