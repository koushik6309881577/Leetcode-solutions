
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int i=0;
        int j=0;
        int c=0;
        int c1=0;
        int sum=0;

        while(j<nums.length)
        {
            sum+=nums[j];

            while(sum>goal)
            {
                sum-=nums[i];
                i++;
            }

            c+=(j-i)+1;
            j++;
        }

        sum=0;
        int f=0;
        int k=0;
if(goal == 0)
    return c;
        while(f<nums.length)
        {
            sum+=nums[f];

            while(sum>goal-1)
            {
                sum-=nums[k];
                k++;
            }

            c1+=(f-k)+1;
            f++;
        }

        return c-c1;
    }
}
