class Solution {
    public int firstMissingPositive(int[] nums) {
        
        HashSet<Integer>hs=new HashSet<>();
        for(int i:nums)
        hs.add(i);
        int j=1;
        while(j<10000000)
        {
            if(!hs.contains(j))
            return j;
            j++;
        }
        return 1;
    }
}