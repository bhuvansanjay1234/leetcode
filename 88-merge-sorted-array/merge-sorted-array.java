class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;          // End of valid elements in nums1
        int p2 = n - 1;          // End of nums2
        int writePos = m + n - 1; // End of total space in nums1

        // Merge from back to front while nums2 still has elements to place
        while (p2 >= 0) {
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[writePos] = nums1[p1];
                p1--;
            } else {
                nums1[writePos] = nums2[p2];
                p2--;
            }
            writePos--;
        }
    }
}
