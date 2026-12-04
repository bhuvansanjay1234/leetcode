class Solution {
    public String digitSum(String s, int k) {
        // Keep shrinking the string until its length is at most k
        while (s.length() > k) {
            StringBuilder nextRound = new StringBuilder();

            // Jump through the string in chunks of size k
            for (int i = 0; i < s.length(); i += k) {
                int groupSum = 0;

                // Sum the digits in the current chunk (handling a smaller last chunk safely)
                int end = Math.min(i + k, s.length());
                for (int j = i; j < end; j++) {
                    groupSum += s.charAt(j) - '0';
                }

                // Glue this chunk's sum onto the new string
                nextRound.append(groupSum);
            }

            // Update s for the next round
            s = nextRound.toString();
        }

        return s;
    }
}
