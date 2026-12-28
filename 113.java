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
    static void paths(TreeNode root,List<Integer> temp,List<List<Integer>> ans,int sum,int targetSum){
        if(root==null) return;
        temp.add(root.val);
         sum +=root.val;
         if(root.left==null && root.right==null && sum==targetSum){
            ans.add(new ArrayList(temp));
         }
         paths(root.left,temp,ans,sum,targetSum);
         paths(root.right,temp,ans,sum,targetSum);
         sum=sum-temp.get(temp.size()-1);
         temp.remove(temp.size()-1);
         
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        int sum=0;
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) return ans;
        paths(root,new ArrayList<>(),ans,sum,targetSum);
        return ans;
    }
}
