class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[]=new int[nums2.length];
        Stack<Integer>s=new Stack<>();
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=nums2.length-1;i>=0;i--)
        {
            while(!s.isEmpty() && s.peek()<=nums2[i])
            s.pop();
            if(!s.isEmpty())
            ans[i]=s.peek();
            else
            ans[i]=-1;
            s.push(nums2[i]);

        }
        for(int i=0;i<nums2.length;i++)
        hm.put(nums2[i],ans[i]);
        int news[]=new int[nums1.length];
        for(int k=0;k<nums1.length;k++)
        {
            news[k]=hm.get(nums1[k]);
        }
        return news;
        
        
    }
}