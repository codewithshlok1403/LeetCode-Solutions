class Solution {
    private void insertHelper(TreeNode root, int val) {
        if (root == null || root.val == val) return;

        if (val < root.val) {
            if (root.left == null) {
                root.left = new TreeNode(val);
            } else {
                insertHelper(root.left, val);
            }
        } else {
            if (root.right == null) {
                root.right = new TreeNode(val);
            } else {
                insertHelper(root.right, val);
            }
        }
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        insertHelper(root, val);
        return root;
    }
}
