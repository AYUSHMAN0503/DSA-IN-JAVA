public class wordSearch {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(dfs(board,word, i,j,0)){
                    return true;
                }
            }
        }
        return false; // no match
    }
    private boolean dfs(char[][] board, String word, int i, int j, int ind){
        if(ind == word.length())return true;//word found
        if(i<0||j<0||i>= board.length||j>=board[0].length||board[i][j]!= word.charAt(ind)){
            return false;
        }
        //store char and mark visited
        char temp = board[i][j];
        board[i][j] = '#';

        //explore all four directions
        boolean found = dfs(board, word, i+1, j, ind+1) ||
                dfs(board, word, i, j+1, ind+1)||
                dfs(board, word, i-1, j, ind+1) ||
                dfs(board, word, i, j-1, ind+1);

        board[i][j] = temp; //restore
        return found;
    }
}
