class Solution {
    public void setZeroes(int[][] matrix) {
        ArrayList<Integer, Integer> list = new ArrayList<>();

        int cols = matrix[0].length;
        int rows = matrix.length;
        
        Set<Integer> rowsS = HashSet<>();
        Set<Integer> colsS = HashSet<>();
        int n = matrix.length;

        for(int i = 0; i < rows; i ++) {
            for(int j = 0; j < cols; j ++) {
                if(matrix[i][j] == 0) {
                    rowsS.add(i);
                    colsS.add(j);
                }

            }


        }
        for(int i = 0; i < rows; i ++) {
            for(int j = 0; j < cols; j ++) {

            }if(rowsS.contains(i) || colsS.contains(j)) {
                matrix[i][j] = 0;
            }
        }
    }
}
