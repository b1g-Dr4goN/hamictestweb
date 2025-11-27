public class Robot {
    public static int countLeft(int x, int y, int m, int n) {
        if (y < 1 || x < 1 || x > m) 
            return 0;
        if (x == m && y == 1)
            return 1;
        return countLeft(x + 1, y, m, n) + countLeft(x, y - 1, m, n);
    }

    public static int countRight(int x, int y, int m, int n) {
        if (y > n || x < 1 || x > m) 
            return 0;
        if (x == m && y == n)
            return 1;
        return countRight(x + 1, y, m, n) + countRight(x, y + 1, m, n);
    }

    public static int countPath(int M, int N, int t) {
        return countLeft(1, t, M, 1) + countRight(1, t + 1, M, N);
    }    
    public static void main(String[] args) {
        System.out.println(countPath(7, 7, 4));
    }
}
