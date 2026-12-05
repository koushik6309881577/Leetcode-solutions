class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer>hm=new HashMap<>();
        int i=0;
        int j=0;
        int maxf=0;
        int maxlen=0;
        while(j<s.length())
        {
            char c=s.charAt(j);
            hm.put(c,hm.getOrDefault(c,0)+1);
            maxf=Math.max(maxf,hm.get(c));
            while(((j-i)+1)-maxf>k)
            {
                hm.put(s.charAt(i),hm.get(s.charAt(i))-1);
                i++;
            }
            maxlen=Math.max(maxlen,(j-i)+1);
            j++;
        }
        return maxlen;
        
    }
}