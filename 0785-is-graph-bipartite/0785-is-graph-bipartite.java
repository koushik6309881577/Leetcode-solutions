class Solution {
    public boolean isBipartite(int[][] graph) {
        ArrayList<ArrayList<Integer>>l=new ArrayList<>();
        for(int i=0;i<graph.length;i++)
        {
            ArrayList<Integer>list=new ArrayList<>();
            for(int j=0;j<graph[i].length;j++)
            list.add(graph[i][j]);
            l.add(list);
        }
        
        int arr[]=new int[l.size()];
        
        
        Arrays.fill(arr,-1);
        
        for(int i = 0; i < l.size(); i++) {
            Queue<Integer>q=new LinkedList<>();
        q.add(i);
        while(!q.isEmpty())
        {
            int cur=q.poll();

            
            for(int k:l.get(cur))
            {
                if(arr[k]==-1)
                {
                    arr[k]=Math.abs(arr[cur]-1);
                    q.add(k);
                    
                }
                else if(arr[k]==arr[cur])
                {
                    return false;
                    
                }

            }
        }
        }
        return true;
        
    }
}