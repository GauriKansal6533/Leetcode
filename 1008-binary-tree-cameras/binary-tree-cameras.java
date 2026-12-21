class Solution {
    private int cameras = 0;

    public int minCameraCover(TreeNode root) {
        cameras = 0;

        if (dfs(root) == -1) {
            cameras++;
        }

        return cameras;
    }

    // -1 = needs camera
    //  0 = covered
    //  1 = has camera

    private int dfs(TreeNode node) {
        if (node == null) return 0;

        int left = dfs(node.left);
        int right = dfs(node.right);

        if (left == -1 || right == -1) {
            cameras++;
            return 1;
        }

        if (left == 1 || right == 1) {
            return 0;
        }

        return -1;
    }
}