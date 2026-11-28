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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>>l=new ArrayList<>();
        Queue<TreeNode>q=new LinkedList<>();
        q.add(root);
        if(root==null)
        return l;
        
        while(!q.isEmpty())
        {
            int n=q.size();
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<n;i++)
            {
                
                TreeNode cur=q.poll();
                if(cur!=null)
                list.add(cur.val);
                if(cur!=null && cur.left!=null)
                q.add(cur.left);
                if(cur!=null && cur.right!=null)
                q.add(cur.right);

            }
            l.add(list);
        }

       return l; 
    }
}