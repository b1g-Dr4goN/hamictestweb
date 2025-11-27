package w2.bai4;

import java.util.Scanner;

public class ShellSort {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0 ; i < n; i++)
            arr[i] = scan.nextInt();
        scan.close();
        shellSort(arr);
        for (int x : arr)
            System.out.print(x + " ");
    }

    public static void shellSort(int[] arr) {
        int interval, temp, i, j, n = arr.length;
        for (interval = n / 2; interval > 0; interval /= 2) {
            for (i = interval; i < n; i++) {
                temp = arr[i];
                for (j = i; j >= interval && arr[j - interval] > temp; j -= interval) {
                    arr[j] = arr[j - interval];
                }
                arr[j] = temp;
            }
        }
    }
}