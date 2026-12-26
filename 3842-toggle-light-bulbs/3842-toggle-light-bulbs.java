class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        
        for(int i:bulbs)
        hm.put(i,0);
        for(int i:bulbs)
        {
            if(hm.get(i)==0)
            hm.put(i,1);
            else
            hm.put(i,0);
        }
        List<Integer>l=new ArrayList<>();
        for(int i:bulbs)
        {
            if(hm.get(i)==1)
            l.add(i);
        }
        HashSet<Integer>hs=new HashSet<>();
        for(int i:l)
        {
            hs.add(i);
        }
        List<Integer>l1=new ArrayList<>();
        for(int i:hs)
        l1.add(i);
        Collections.sort(l1);
        return l1;

        
    }
}