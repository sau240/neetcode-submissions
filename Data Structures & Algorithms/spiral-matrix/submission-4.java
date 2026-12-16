class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        Arraylist <Integer> list = new Arraylist<>();
        int left = 0;
        int right = 0;
        int top = matrix.length - 1;
        int bottom = matrix[0]. length - 1;

        while(top <= bottom && left <= right) {
            for(int j = left; j <= right; j ++) {
                list.add(matrix[top][j]);
            }
            top++;
            for(int i = top; i <= bottom; i ++) {
                list.add(matrix[i][right]);
            }
            right--;
        }
        
    }
}
