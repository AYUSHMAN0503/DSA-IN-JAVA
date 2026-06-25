public class sudokuSolver {
    public void solveSudoku(char[][] board) {
        sudokuSolver(board);
    }
    public boolean sudokuSolver(char[][] board){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                //check empty
                if(board[i][j] == '.'){
                    //try all digits
                    for(char c = '1'; c<='9'; c++){
                        if (isValid(board, i, j,c)){
                            board[i][j] =c; // place c

                            //recurse
                            if(sudokuSolver(board))return true;

                            //backtrack
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isValid(char[][] board, int row, int col, char c){
        //check current col for duplicates
        for(int i =0; i<9; i++){
            if(board[i][col] == c) return false;
        }
        for (int i = 0; i < 9; i++) {
            if(board[row][i] == c)return false; // row for duplicates
        }
        int boxRowS = 3 * (row/3);
        int boxColS = 3 * (col/3);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(board[boxRowS+i][boxColS+j] == c) return false;
            }
        }
        return true;
    }
}
