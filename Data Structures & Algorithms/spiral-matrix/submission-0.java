class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int n = matrix.length;

        for(int i = 0; i < n; i ++) {
            for(int j = i + 1; j < n; j ++) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
            }
            for(int i = 0; i < n.length; i ++) {
                
            }
        }
        
    }
}
