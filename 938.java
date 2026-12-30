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
    static boolean search(TreeNode root, int val) {
        if (root == null)
            return false;
        if (root.val == val)
            return true;
        else if (root.val > val)
            return search(root.left, val);
        else
            return search(root.right, val);
    }

    public int rangeSumBST(TreeNode root, int low, int high) {
        int sum = 0;
        for (int i = low; i <= high; i++) {
            if (search(root, i)) {
                sum += i;
            }
        }
        return sum;
    }
}
