class Solution {
    public int climbStairs(int n) {
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        int ans=fun(0,n,dp);
        return ans;
        
    }
    int fun(int sum,int n,int dp[])
    {
        if(sum==n)
        return 1;
        if(sum>n)
        return 0;
        if(dp[sum]!=-1)
        return dp[sum];
      return  dp[sum] =fun(sum+1,n,dp)+fun(sum+2,n,dp);
        
    }
}