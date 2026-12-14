class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i =0;i<9;i++){
            for(int j = 0;j<9;j++){
                if(isValid(i,j,board) == false){
                    return false;
                }
            }
        }
        return true;
    }
    private boolean isValid(int row, int col , char[][] board){
        if(board[row][col] == '.'){
            return true;
        }
        int r = (row/3)*3;
        int c = (col/3)*3;
        for(int i =0;i<9;i++){
            if(i != row && board[i][col] == board[row][col]){return false;}
            if(i != col && board[row][i] == board[row][col]){return false;}
            int boxRow = r + i / 3;
int boxCol = c + i % 3;
if ((boxRow != row || boxCol != col) && board[boxRow][boxCol] == board[row][col]) {
    return false;
}
        }
        return true;
    }
}
