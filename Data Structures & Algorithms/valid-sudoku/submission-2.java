class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();

        for(int i =0;i<9;i++){
            for(int j = 0;j<9;j++){
                char val = board[i][j];
                if(val == '.'){
                    continue;
                }
                if(!seen.add(val + "in row of" + i) || !seen.add(val + "in col of" + j) || !seen.add(val + "in" + i/3 + "-" + j/3)){
                    return false;
                }
            }
        }
        return true;
    }
}
