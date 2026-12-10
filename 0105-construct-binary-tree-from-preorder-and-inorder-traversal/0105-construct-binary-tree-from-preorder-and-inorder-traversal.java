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

    private int preIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return dfs(preorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode dfs(int[] preorder, int[] inorder, int left, int right) {

        if (left > right) return null;

        TreeNode root = new TreeNode(preorder[preIndex]);
        preIndex++;

        int mid;
        for (mid = left; mid <= right; mid++) {
            if (root.val == inorder[mid]) break;
        }

        root.left = dfs(preorder, inorder, left, mid-1);
        root.right = dfs(preorder, inorder, mid+1, right);

        return root;
    }
}