class Solution {
    public boolean exist(char[][] board, String word) {

        int rows = boards
        length;
        int cols = boards[0].length;
        
        for(int i = 0; i < rows; i ++) {
            for(int j = 0; j < cols; j ++) {
                if(backtrack(board, word, i, j)) {
                    return true;
                }

            }
        }
        return false;

        private boolean[][] char(char[][] board, String word, int i, int j, int index) {
            if (index == word.length() ) {
                return true;
            }
            if(i < 0 || i > board.length() || c < 0 || c>= board.length()) {
                return false;
            }
            char temp = board[i][j];
            board [i][j] = "#";
        }
        boolean found = 
        backtrack(board, i + 1, j, index + 1) ||
        backtrack(board, i - 1, j, index + 1) ||
        backtrack(board, i, j + 1, index + 1) ||
        backtrack(board, i, j - 1,
index + 1);
    }
    board[i][j] = temp;
    return found;
}
