package w2.bai2;

import java.util.Arrays;
import java.util.Random;

public class Bai2 {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public static String getRandomString(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }

    public static <T> void printArray(T[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].toString());
        }
    }

    public static void main(String[] args) {
        int n = 10;

        // Method 1: Use Student
        System.out.println("Not Using Student Comparable Method");
        Student[] st1 = new Student[n];
        for (int i = 0; i < n; i++) {
            st1[i] = new Student(getRandomString(5), Math.round(Math.random() * 10 * 100.0) / 100.0);
        }

        System.out.println("The students array before:");
        printArray(st1);

        Arrays.sort(st1, (s1, s2) -> Double.compare(s1.getAverage(), s2.getAverage()));

        System.out.println("The students array after sorting by average:");
        printArray(st1);

        // Method 2: Use Student Comparable
        System.out.println("Using Student Comparable Method");
        StudentComparable[] st2 = new StudentComparable[n];
        for (int i = 0; i < n; i++) {
            st2[i] = new StudentComparable(getRandomString(5), Math.round(Math.random() * 10 * 100.0) / 100.0);
        }

        System.out.println("The students array before:");
        printArray(st2);

        Arrays.sort(st2);

        System.out.println("The students array after sorting by average:");
        printArray(st2);

        // Method 3: Use StudentComparable with Compare<T>
        System.out.println("Using Student Comparable Method Bubble Sort");
        StudentComparable[] st3 = new StudentComparable[n];
        for (int i = 0; i < n; i++) {
            st3[i] = new StudentComparable(getRandomString(5), Math.round(Math.random() * 10 * 100.0) / 100.0);
        }

        System.out.println("The students array before:");
        printArray(st3);

        Sort.bubbleSort(st3);

        System.out.println("The students array after sorting by average:");
        printArray(st3);
    }
}
