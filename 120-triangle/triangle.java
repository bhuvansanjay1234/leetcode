class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int height = triangle.size();
        int[] minPath = new int[height + 1];
        
        for (int row = height - 1; row >= 0; row--) {
            for (int col = 0; col <= row; col++) {
                minPath[col] = Math.min(minPath[col], minPath[col + 1]) + triangle.get(row).get(col);
            }
        }
        return minPath[0];
    }
}
