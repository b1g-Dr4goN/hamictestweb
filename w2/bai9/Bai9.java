package w2.bai9;

import java.util.Scanner;

public class Bai9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt(), t = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        scan.close();
        int num = arr[t - 1];

        int leq = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] < num) leq++;
        }

        int eq = 0;
        for (int i = 0; i < t - 1; i++) {
            if (arr[i] == num) eq++;
        }

        System.out.println(leq + eq + 1);
    }
}
