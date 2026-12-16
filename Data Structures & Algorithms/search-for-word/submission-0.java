class Solution {
    public boolean exist(char[][] board, String word) {
        StringBuilder sb = new StringBuilder();

       backtrack(board, word, result);
       return result;
    }

    private exist(char[][] board, word, result) {
        while(result == board) {
            return true;
        } else {
            return false;
        }
    }
}
