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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null)
            return root;
        //iterate the tree and find the LCA
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty())
        {
            TreeNode node = queue.poll();
            //process and check if this root is LCA
            if(node != null)
            {
                if(p.val > node.val && q.val > node.val)
                    queue.add(node.right);
                else if(p.val < node.val && q.val < node.val)
                    queue.add(node.left);
                else
                    return node;
            }
        }
        return null;
    }
}