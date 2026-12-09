package BackTracking;

public class MazePath {
    public static void main(String[] args) {
        int rows = 2;
        int cols = 3;
        int ct = maze(1, 1, rows, cols);
        System.out.println(ct);
    }

    private static int maze(int sr, int sc, int er, int ec){
        if(sr > er || sc > ec) return 0;
        if(sr == er && sc == ec) return 1;

        int downways = maze(sr + 1, sc, er, ec);
        int rightWays = maze(sr, sc + 1, er, ec);
        int totalWays = downways + rightWays;
        return totalWays;
    }
}
