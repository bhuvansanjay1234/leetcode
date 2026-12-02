class Solution {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int ans : answers) {
            counts.put(ans, counts.getOrDefault(ans, 0) + 1);
        }
        int totalRabbits = 0;
        for (int ans : counts.keySet()) {
            int groupSize = ans + 1;
            int rabbitsSayingThis = counts.get(ans);
            int groupsNeeded = (int) Math.ceil((double) rabbitsSayingThis / groupSize);
            
            totalRabbits += groupsNeeded * groupSize;
        }
        return totalRabbits;
    }
}
