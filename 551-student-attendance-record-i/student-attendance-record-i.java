class Solution {
    public boolean checkRecord(String s) {
        int absentCount = 0;
        int consecutiveLates = 0;

        for (int i = 0; i < s.length(); i++) {
            char status = s.charAt(i);

            if (status == 'L') {
                consecutiveLates++;
                if (consecutiveLates >= 3) {
                    return false;
                }
            } else {
                // Any non-'L' day breaks the consecutive late streak
                consecutiveLates = 0;

                if (status == 'A') {
                    absentCount++;
                    if (absentCount >= 2) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
