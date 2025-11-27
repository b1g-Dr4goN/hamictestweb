package bai8;

import java.util.Scanner;

public class Bai8 {
    public static String countingSort(String str) {
        int[] cnt = new int[10];
        int n = str.length();
        for (int i = 0; i < n; i++) {
            cnt[(int) str.charAt(i) - 48]++;
        }
        String ans = "";
        for (int i = 1; i < 10; i++) {
            while (cnt[i] > 0) {
                ans += i;
                cnt[i]--;
            }
        }
        if (ans.equals("")) {
            return "0";
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        scan.close();
        System.out.println("The input is: " + input);
        String output = countingSort(input);
        System.out.println("The sorted string is: " + output);
    }
}
