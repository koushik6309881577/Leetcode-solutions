class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        return func(nums);

        
    }
    static List<List<Integer>>func(int nums[])
    {
        List<List<Integer>>outer=new ArrayList<>();
            outer.add(new ArrayList<>());
            int st=0;
            int end=0;
        for(int i=0;i<nums.length;i++)
        {
         st=0;
            
            
            if( i>0 && nums[i]==nums[i-1] )
            {
                st=end+1;
            }
            end=outer.size()-1;
            for(int j=st;j<=end;j++)
            {
                List<Integer>inner=new ArrayList<>(outer.get(j));
                inner.add(nums[i]);
                outer.add(inner);
            }
        }
            
            return outer;

        
    }
}