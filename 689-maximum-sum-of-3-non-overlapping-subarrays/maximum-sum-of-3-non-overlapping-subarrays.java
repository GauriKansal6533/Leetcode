class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int m = n - k + 1;

        int[] window = new int[m];

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        window[0] = sum;

        for (int i = 1; i < m; i++) {
            sum += nums[i + k - 1] - nums[i - 1];
            window[i] = sum;
        }

        int[] left = new int[m];
        int best = 0;

        for (int i = 0; i < m; i++) {
            if (window[i] > window[best]) {
                best = i;
            }
            left[i] = best;
        }

        int[] right = new int[m];
        best = m - 1;

        for (int i = m - 1; i >= 0; i--) {
            if (window[i] >= window[best]) {
                best = i;
            }
            right[i] = best;
        }

        int[] result = new int[3];
        int maxSum = 0;

        for (int mid = k; mid < m - k; mid++) {
            int l = left[mid - k];
            int r = right[mid + k];

            int total = window[l] + window[mid] + window[r];

            if (total > maxSum) {
                maxSum = total;
                result[0] = l;
                result[1] = mid;
                result[2] = r;
            }
        }

        return result;
    }
}