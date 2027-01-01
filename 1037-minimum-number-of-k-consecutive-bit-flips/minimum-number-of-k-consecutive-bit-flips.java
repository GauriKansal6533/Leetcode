class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int[] flipped = new int[n];

        int activeFlips = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {

            if (i >= k) {
                activeFlips ^= flipped[i - k];
            }

            if (nums[i] == activeFlips) {

                if (i + k > n) {
                    return -1;
                }

                flipped[i] = 1;
                activeFlips ^= 1;
                result++;
            }
        }

        return result;
    }
}