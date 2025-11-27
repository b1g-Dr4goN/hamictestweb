package w2.bai6;

import java.util.Scanner;

public class Bai6c1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int key = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0 ; i < n; i++)
            arr[i] = scan.nextInt();
        scan.close();
        quickSort(arr, 0, n - 1);
        System.out.println(arr[key - 1]);
    }

    public static int partition(int[] arr, int low, int high) {
        int piv = arr[high];

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < piv) {
                i++;
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }

        int tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
}