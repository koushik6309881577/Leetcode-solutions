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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>list=new ArrayList<>();
        Deque <TreeNode> q = new ArrayDeque();

        if(root==null)
        return list;
        q.addFirst(root);
        boolean bool=false;
        while(!q.isEmpty())
        {
            List<Integer>l=new ArrayList<>();
            int n=q.size();
            for(int i=0;i<n;i++)
            {
            
            if(!bool)
            {
                TreeNode cur=q.pollFirst();
                l.add(cur.val);
                if(cur.left!=null)
                q.addLast(cur.left);
                if(cur.right!=null)
                q.addLast(cur.right);
            }
            else
            {
                TreeNode cur=q.pollLast();
                l.add(cur.val);
                if(cur.right!=null)
                q.addFirst(cur.right);
                if(cur.left!=null)
                q.addFirst(cur.left);

            }
            
            }
            bool=!bool;
            list.add(l);

        }
        return list;
        
    }
}