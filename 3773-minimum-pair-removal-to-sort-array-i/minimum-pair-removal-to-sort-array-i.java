import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        for (int num : nums) arr.add(num);
        int operations = 0;

        while (!isNonDecreasing(arr)) {
            int minIndex = 0;
            int minSum = arr.get(0) + arr.get(1);
            for (int i = 1; i < arr.size() - 1; i++) {
                int currentSum = arr.get(i) + arr.get(i + 1);
                if (currentSum < minSum) {
                    minSum = currentSum;
                    minIndex = i;
                }
            }
            arr.set(minIndex, minSum);
            arr.remove(minIndex + 1);
            operations++;
        }
        return operations;
    }

    private boolean isNonDecreasing(List<Integer> arr) {
        for (int i = 1; i < arr.size(); i++) {
            if (arr.get(i) < arr.get(i - 1)) return false;
        }
        return true;
    }
}
