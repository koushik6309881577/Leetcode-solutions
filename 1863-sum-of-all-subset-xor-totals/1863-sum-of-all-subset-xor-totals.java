class Solution {
    public int subsetXORSum(int[] nums) {
        
        return func(nums,0,0);
        
    }
    static int func(int nums[],int index,int xor)
    {
        if(index==nums.length)
        return xor;
        int left=func(nums,index+1,xor^nums[index]);
        int right=func(nums,index+1,xor);
        return left+right;

    }

}