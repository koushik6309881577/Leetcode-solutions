class Solution {
    public int[] twoSum(int[] nums, int target) {
int arr[]= new int[2];
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
           
            if(hm.containsKey(nums[i]))
            {
                arr[0]=i;
                arr[1]=hm.get(nums[i]);
            }
            else
            {
                 
            hm.put(target-nums[i],i);
            }
            
           



        }
        return arr;
    }
}