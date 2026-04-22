package April_22;

import java.util.Scanner;

public class NumberOfWaysCFS {
    public static void main(String[] args) {

        Scanner src = new Scanner(System.in);

        int n = src.nextInt();
        long[] arr = new long[n];

        for (int i = 0; i < n; i++) {
            arr[i] = src.nextLong();
        }

        long totalSum = 0;
        for (long x : arr) totalSum += x;

        if (totalSum % 3 != 0) {
            System.out.println(0);
            return;
        }

        long target = totalSum / 3;

        long countTarget = 0; // number of times prefix == target
        long ways = 0;
        long prefixSum = 0;

        for (int i = 0; i < n - 1; i++) {
            prefixSum += arr[i];

            if (prefixSum == 2 * target) {
                ways += countTarget;
            }

             if (prefixSum == target) {
                countTarget++;
            }
        }

        System.out.println(ways);
    }
}