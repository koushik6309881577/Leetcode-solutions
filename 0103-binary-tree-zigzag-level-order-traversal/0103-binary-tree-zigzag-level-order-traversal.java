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
        Deque<TreeNode>q=new ArrayDeque<>();
        if(root!=null)
        q.addLast(root);
         List<List<Integer>>list=new ArrayList<>();
         boolean ans=true;
        while(!q.isEmpty())
        {
            int n=q.size();
            List<Integer>l=new ArrayList<>();
            
            for(int i=0;i<n;i++)
            {
                if(ans)
                {
                    TreeNode cur=q.pollLast();
                    l.add(cur.val);
                    if(cur.left!=null)
                    q.addFirst(cur.left);
                    if(cur.right!=null)
                    q.addFirst(cur.right);
                }
                else
                {
                    TreeNode cur=q.pollFirst();
                    l.add(cur.val);
                    if(cur.right!=null)
                    q.addLast(cur.right);
                    if(cur.left!=null)
                    q.addLast(cur.left);
                    
                }
            }
ans=!ans;
list.add(l);


            
        }
        return list;
        
    }
}