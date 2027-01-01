class Solution {
    private int result = 0;

    public int numSquarefulPerms(int[] nums) {
        Arrays.sort(nums);

        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, 0, -1);

        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           int count, int previous) {

        if (count == nums.length) {
            result++;
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Skip duplicate permutations.
            if (i > 0 && nums[i] == nums[i - 1]
                    && !used[i - 1]) {
                continue;
            }

            // Check whether adjacent sum is a perfect square.
            if (count > 0 && !isPerfectSquare(previous + nums[i])) {
                continue;
            }

            used[i] = true;

            backtrack(nums, used, count + 1, nums[i]);

            used[i] = false;
        }
    }

    private boolean isPerfectSquare(int sum) {
        int root = (int) Math.sqrt(sum);
        return root * root == sum;
    }
}