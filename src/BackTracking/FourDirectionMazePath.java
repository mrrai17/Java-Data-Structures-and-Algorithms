package BackTracking;

public class FourDirectionMazePath {
    public static void main(String[] args) {
        int row = 3;
        int col = 3;
        boolean[][] isVisisted = new boolean[row][col];
        print(0, 0, row - 1, col - 1, "", isVisisted);

    }

    private static void print(int sr, int sc, int er, int ec, String s, boolean[][] isVisited){
        if(sr < 0 || sc < 0) return;
        if(sr > er || sc > ec) return;
        if(isVisited[sr][sc] == true) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }
        isVisited[sr][sc] = true;
        print(sr, sc + 1, er, ec, s+"R", isVisited);
        print(sr + 1, sc, er, ec, s+"D", isVisited);
        print(sr - 1, sc, er, ec, s+"U", isVisited);
        print(sr, sc - 1, er, ec, s+"L", isVisited);

        isVisited[sr][sc] = false;
    }
}
