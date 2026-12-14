class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int j=nums.length-1;
        Stack<Integer>s=new Stack<>();
        while(j>=0)
        {
            while(!s.isEmpty() && nums[j]>=s.peek())
            s.pop();
            s.push(nums[j]);
            j--;
        }
        int ans[]=new int[nums.length];

        for(int i=nums.length-1;i>=0;i--)
        {
            while(!s.isEmpty() && nums[i]>=s.peek())
            s.pop();
            if(s.isEmpty())
            ans[i]=-1;
            else
            ans[i]=s.peek();
            s.push(nums[i]);
            
        }
        return ans;
        
    }
}