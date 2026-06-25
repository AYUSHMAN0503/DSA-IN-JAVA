import java.io.*;
import java.util.*;

public class floodFill {

    static int[][] image = null;
    static int sr = 0;
    static int sc = 0;
    static int newColor = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());

        for (int t = 0; t < T; t++) {
            st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            image = new int[n][m];
            for (int j = 0; j < n; j++) {
                st = new StringTokenizer(br.readLine());
                for (int k = 0; k < m; k++) {
                    image[j][k] = Integer.parseInt(st.nextToken());
                }
            }

            st = new StringTokenizer(br.readLine());

            sr = Integer.parseInt(st.nextToken());
            sc = Integer.parseInt(st.nextToken());
            newColor = Integer.parseInt(st.nextToken());

            int iniColor = image[sr][sc]; //store the original color of starting pixel
            int[][] ans = image;
            int[] delRow = {-1, 0, +1, 0};
            int[] delCol = {0, +1, 0, -1};

            dfs(sr, sc, ans, image, newColor, delRow, delCol, iniColor);

            for (int i = 0; i < ans.length; i++) {
                for (int j = 0; j < ans[0].length; j++) {
                    System.out.print(ans[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

    static void dfs(int row, int col, int[][] ans, int[][] image, int newColor, int[] delRow, int[] delCol, int iniColor) {
        ans[row][col] = newColor;

        int n = image.length;
        int m = image[0].length;

        for (int i = 0; i < 4; i++) {
            int nRow = row + delRow[i];
            int nCol = col + delCol[i];
            if (nRow < n && nRow >= 0 && nCol < m && nCol >= 0
                    && image[nRow][nCol] == iniColor
                    && ans[nRow][nCol] != newColor) {
                dfs(nRow, nCol, ans, image, newColor,
                        delRow, delCol, iniColor);
            }
        }
    }
}