package w13.p1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SuppressWarnings({ "unchecked", "deprecation" })
public class AdjMatrix {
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

    public List<String> getAdjList() {
        List<String> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ans = v[i];
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    ans += "->" + v[j];
                }
            }
            adj.add(ans);
        }
        return adj;
    }

}
