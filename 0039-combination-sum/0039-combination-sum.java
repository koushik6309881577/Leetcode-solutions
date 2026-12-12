class Solution {
     List<List<Integer>>l;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        l=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        func(0,candidates,target,list);
        return l;
        
    }
     void func(int i,int arr[],int target,List<Integer>list)
    {
        
        if( i==arr.length  )
        {
            if(target==0)
            l.add(new ArrayList<>(list));
            return;
        }

        if(arr[i]<=target)
        {
            list.add(arr[i]);
            func(i,arr,target-arr[i],list);
            list.remove(list.size()-1);
        }
            func(i+1,arr,target,list);
        
        
    }
}