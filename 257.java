/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    static void path(TreeNode root, String temp, List<String> ans) {
        if (root == null)
            return;
        temp += root.val;
        if (root.left != null || root.right != null)
            temp += "->";
        else if (root.left == null && root.right == null)
            ans.add(temp);
        path(root.left, temp, ans);
        path(root.right, temp, ans);
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        String temp = "";
        path(root, temp, ans);
        return ans;
    }
}
