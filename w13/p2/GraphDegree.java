package w13.p2;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

@SuppressWarnings({ "unchecked", "deprecation" })
public class GraphDegree {
    private int[][] matrix;
    private String[] v;
    private int n;

    public void loadGraphFromFile(String fileName) {
        try {
            Scanner sc = new Scanner(new FileReader(fileName));
            n = Integer.parseInt(sc.nextLine());
            v = new String[n];
            for (int i = 0; i < n; i++)
                v[i] = sc.nextLine();
            matrix = new int[n][n];
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    matrix[i][j] = sc.nextInt();
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public int[] getDegree() {
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int cnt = 0;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    cnt++;
                }
            }
            ans[i] = cnt;
        }
        return ans;
    }
}
