import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class surroundedRegions {
//    public void solve(char[][] board){
//        int n = board.length;
//        if(n == 0) return;
//        int m = board[0].length;
//        //up, right, down, left..
//        int[] delrow = {-1,0,+1,0};
//        int[] delcol = {0,+1,0,-1};
//        int[][] vis = new int[n][m];
//
//        //traverse first and last row
//        for(int j =0; j<m; j++){
//            if(board[0][j]  == 'O' && vis[0][j] == 0){
//                dfs(board, 0, j, vis, delrow, delcol);
//            }
//            if(board[n-1][j] == 'O' && vis[n-1][j] == 0){
//                dfs(board, n-1, j, vis, delrow, delcol);
//            }
//        }
//        //traverse first and last cols
//        for (int i = 0; i < n; i++) {
//            if(board[i][0] == 'O' && vis[i][0] == 0){
//                dfs(board, i, 0, vis, delrow, delcol);
//            }
//            if(board[i][m-1] == 'O' && vis[i][m-1] == 0){
//                dfs(board, i, m-1, vis, delrow, delcol);
//            }
//        }
//        //convert unvisited 0 to X.
//        for(int i =0; i<n; i++){
//            for(int j = 0; j<m; j++){
//                if(board[i][j] == 'O' && vis[i][j] == 0){
//                    board[i][j] = 'X';
//                }
//            }
//        }
//    }
//    public void dfs(char[][] board, int row, int col, int[][] vis, int[] delrow, int[] delcol){
//        vis[row][col] = 1;
//        int n = board.length;
//        int m = board[0].length;
//
//        //This calculates the coordinates of the neighbor cell in the ith direction.
//        for(int i = 0; i<4; i++){
//            int nrow = row + delrow[i];
//            int ncol = col + delcol[i];
//            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol] == 0 && board[nrow][ncol] == 'O')
//                dfs(board,nrow,ncol, vis, delrow, delcol);
//        }
//    }
    static char[][] board = null;
    static int T;
    static int N;
    static int M;
    static int[][] vis;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        T = Integer.parseInt(st.nextToken());
        for(int t =1 ; t<=T; t++){
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            board = new char[N][M];
            for(int i =0; i<N; i++){
                st = new StringTokenizer(br.readLine());

                for(int j =0; j<M;j++){
                    board[i][j] = st.nextToken().charAt(0);
                }
            }
            vis= new int[N][M];
            int[] delRow = {-1,0,1,0};
            int[] delCol = {0,1,0,-1};

            for(int j = 0; j<M;j++){
                if(board[0][j] == 'O' && vis[0][j] == 0){
                    dfs(board, 0,j,vis, delRow, delCol);
                }
                if(board[N-1][j] == 'O' && vis[N-1][j] == 0){
                    dfs(board, N-1,j,vis, delRow, delCol);
                }
            }
            for(int i = 0; i<N; i++){
                if(board[i][0] == 'O' && vis[i][0] == 0){
                    dfs(board, i , 0, vis, delRow, delCol);
                }
                if(board[i][M-1] == 'O' && vis[i][M-1] == 0){
                    dfs(board, i , M-1, vis, delRow, delCol);
                }
            }
            for(int i =0; i<N; i++){
                for(int j = 0; j<M; j++){
                    if(board[i][j] == 'O' && vis[i][j] == 0){
                        board[i][j] = 'X';
                    }
                }
            }
            System.out.println("#"+t);
            for(int i =0; i<N; i++){
                for(int j = 0; j<M; j++){
                    System.out.print(board[i][j]);
                }
                System.out.println();
            }
        }
    }
    static void dfs(char[][] board, int row, int col, int[][]vis, int[] delRow, int[] delCol){
        vis[row][col] = 1;
        int n = board.length;
        int m = board[0].length;

        for(int i =0; i<4; i++){
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];
            if(nrow>=0 && nrow<n && ncol<m && ncol>=0 && vis[nrow][ncol] == 0 && board[nrow][ncol] == 'O'){
                dfs(board, nrow, ncol, vis, delRow, delCol);
            }
        }
    }

}
