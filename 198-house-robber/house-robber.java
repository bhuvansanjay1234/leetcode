class Solution {
    public int rob(int[] nums) {
        int twoHousesAgo = 0;
        int oneHouseAgo = 0;

        for (int money : nums) {
            int currentMax = Math.max(oneHouseAgo, twoHousesAgo + money);
            twoHousesAgo = oneHouseAgo;
            oneHouseAgo = currentMax;
        }

        return oneHouseAgo;
    }
}
