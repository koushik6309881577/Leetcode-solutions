class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>>adj= new ArrayList<>();
        for(int i=0;i<n;i++)
        adj.add(new ArrayList<>());
        for(int i=0;i<edges.length;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int c=0;
        boolean vis[]=new boolean[n+1];
        
      
            
          
                return bfs(source,adj,vis,destination);
    }
    static boolean bfs(int st,List<List<Integer>>adj,boolean vis[],int destination)
    {
        Queue<Integer>q=new LinkedList<>();
        q.add(st);
        vis[st]=true;
        if(st==destination)
        return true;
        while(!q.isEmpty())
        {
            int cur=q.poll();
            if(cur==destination)
            return true;
            for(int j:adj.get(cur))
            {
                if(!vis[j])
                {
                    vis[j]=true;
                    q.add(j);
                }
            }
        }
        return false;
    }
}