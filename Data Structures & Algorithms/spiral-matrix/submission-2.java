class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        ArrayList<Integer> list = new ArrayList<>();
        int n = matrix.length;

        for(int i = 0; i < n; i ++) {
            for(int j = i + 1; j < n; j ++) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
            }
            for(int i = 0; i < n; i ++) {
                int left = 0;
                int right = 0;
                int top = matrix length - 1;
                int bottom = matrix.length -1;

                while(left < right) {
                    int temp = left;
                    left = right;
                    right = left;
                }

            }
        }
        
    }
}
