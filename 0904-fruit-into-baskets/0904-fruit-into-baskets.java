class Solution {
    public int totalFruit(int[] fruits) {
        int i=0;
        int j=0;
        HashMap<Integer,Integer>hm=new HashMap<>();
        int max=0;
        while(j<fruits.length)
        {
            hm.put(fruits[j],hm.getOrDefault(fruits[j],0)+1);
            while(hm.size()>2 && i<fruits.length)
            {
                hm.put(fruits[i],hm.get(fruits[i])-1);
                if(hm.get(fruits[i])==0)
                {
                    hm.remove(fruits[i]);
                }
                i++;
            }
            
            max=Math.max(max,(j-i)+1);
            j++;


        }
        return max;
    }
}