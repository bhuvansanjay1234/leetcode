class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int left = 0;
        int right = mat[0].length - 1;
        
        while (left <= right) {
            int midCol = left + (right - left) / 2;
            int maxRow = 0;
            
            for (int row = 0; row < mat.length; row++) {
                if (mat[row][midCol] > mat[maxRow][midCol]) {
                    maxRow = row;
                }
            }
            
            int leftVal = (midCol - 1 >= 0) ? mat[maxRow][midCol - 1] : -1;
            int rightVal = (midCol + 1 < mat[0].length) ? mat[maxRow][midCol + 1] : -1;
            int current = mat[maxRow][midCol];
            
            if (current > leftVal && current > rightVal) {
                return new int[]{maxRow, midCol};
            } else if (rightVal > current) {
                left = midCol + 1;
            } else {
                right = midCol - 1;
            }
        }
        return new int[]{-1, -1};
    }
}
