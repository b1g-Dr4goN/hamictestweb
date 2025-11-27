package w2.bai7;

import java.util.Scanner;

public class Bai7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int x = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0 ; i < n; i++)
            arr[i] = scan.nextInt();
        scan.close();
        quickSort(arr, 0, n - 1);
        int count = 0;
        int l = 0, r = n - 1;

        while (l < r) {
            long sum = arr[l] + arr[r];
            if (sum == x) {
                if (arr[l] == arr[r]) {
                    long len = r - l + 1;
                    count += len * (len - 1) / 2;
                    break;
                } else {
                    int cntL = 1, cntR = 1;
                    while (l + 1 < r && arr[l] == arr[l + 1]) {
                        cntL++;
                        l++;
                    }
                    while (r - 1 > l && arr[r] == arr[r - 1]) {
                        cntR++;
                        r--;
                    }
                    count += cntL * cntR;
                    l++;
                    r--;
                }
            } else if (sum < x) {
                l++;
            } else {
                r--;
            }
        }

        System.out.println(count);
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