class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>>l=new ArrayList<>();
        List<Integer>ds=new ArrayList<>();

        func(candidates,target,l,ds,0);
        return l;
        
    }
    void func(int candidates[],int target,List<List<Integer>>l,List<Integer>ds,int ind)
    {
        if(target==0)
        {
            l.add(new ArrayList<>(ds));
            return;
        }
        for(int i=ind;i<candidates.length;i++)
        {
            if(i>ind && candidates[i]==candidates[i-1])
            continue;
            if(candidates[i]>target)
            return;
            ds.add(candidates[i]);
            func(candidates,target-candidates[i],l,ds,i+1);
            ds.remove(ds.size()-1);
        }
    }

}