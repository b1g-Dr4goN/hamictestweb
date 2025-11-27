package w2.bai1;

import java.util.Scanner;

public class Bai1 {
    // a
    public static void inputArray(Scanner sc, int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // b
    public static int[] generateArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int) (Math.random() * 1e5);
        }
        return arr;
    }

    // c
    public static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public static void printArray(int[] arr) {
        int n = arr.length;
        System.out.print("[");
        for (int i = 0; i < n - 1; i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.print(arr[n - 1] + "]\n");
    }

    // BUBBLE SORT (O(n^2))
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    printArray(arr);
                }
            }
        }
    }

    // SELECTION SORT (O(n^2))
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            swap(arr, i, min);
            printArray(arr);
        }
    }

    // INSERTION SORT (O(n^2))
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                int val = arr[i], j = i;
                while (j > 0 && arr[j - 1] > val) {
                    arr[j] = arr[j - 1];
                    j--;
                    printArray(arr);
                }
                arr[j] = val;
            }
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        int[] leftArr = new int[n1], rightArr = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int i = 0; i < n2; i++) {
            rightArr[i] = arr[mid + 1 + i];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // MERGE SORT (O(nlogn))
    public static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
        printArray(arr);
    }

    public static int partition(int[] arr, int low, int high) {
        int piv = arr[high];

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < piv) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    // QUICK SORT (O(nlogn))
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
            printArray(arr);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        int[] arr = generateArray(n);
        System.out.println("The initial array is:");
        printArray(arr);

        long start = System.nanoTime();
        System.out.println("The sorting steps:");
        quickSort(arr, 0, arr.length - 1);
        long end = System.nanoTime();

        System.out.print("Execution time: " + (end - start) + " ns");
        System.out.println(" ≈ " + ((end - start) / 1_000_000.0) + " ms");
    }
}