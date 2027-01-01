/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null)
        return root;
        Queue<Node>q=new LinkedList<>();
        q.add(root);
        
        while(!q.isEmpty())
        {
            int n=q.size();
            for(int i=0;i<n;i++)
            {
            Node cur=q.poll();
            if( cur.left==null)
            return root;
            
            q.add(cur.left);
            
            q.add(cur.right);
            cur.left.next=cur.right;
            if(cur.next!=null)
            cur.right.next=cur.next.left;
            }
        }
        return null;
    }
}