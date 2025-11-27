package w2.bai4;

import java.util.Scanner;

public class InsertionSort {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0 ; i < n; i++)
            arr[i] = scan.nextInt();
        scan.close();
        insertionSort(arr);
        for (int x : arr)
            System.out.print(x + " ");
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                int val = arr[i], j = i;
                while (j > 0 && arr[j - 1] > val) {
                    arr[j] = arr[j - 1];
                    j--;
                }
                arr[j] = val;
            }
        }
    }
}