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
    public boolean isCousins(TreeNode root, int x, int y) {
        
        return cousin(root,x,y);
    }
    boolean cousin(TreeNode root,int x,int y)
    {
        Queue<TreeNode>q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            int n=q.size();
            int c=0;
            for(int i=0;i<n;i++)
            {
            TreeNode cur=q.poll();
            if( cur.left!=null && cur.right!=null && (cur.left.val==x || cur.left.val==y)&& (cur.right.val==y || cur.right.val==x))
            {
                return false;
                
            }
            if(cur.left!=null &&( cur.left.val==x || cur.left.val==y))
            {
                
            c++;
            }
            if(cur.right!=null && (cur.right.val==x || cur.right.val==y))
            {

            c++;
            }
            if(cur.left!=null)
            q.add(cur.left);
            if(cur.right!=null)
            q.add(cur.right);
            }
            if(c==2)
            {
                return true;
                
            }

        }
        return false;
    }
}