class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer>hm=new HashMap<>();
        int i=0;
        int j=0;
        int maxf=0;
        int maxlen=0;
        int arr[]=new int[26];
        while(j<s.length())
        {
            char c=s.charAt(j);
            arr[c-'A']++;
            
            maxf=Math.max(maxf,arr[c-'A']);
            while(((j-i)+1)-maxf>k)
            {
                int val=s.charAt(i)-'A';
                arr[val]=arr[val]-1;
                 maxf=0;
                for(int l=0;l<26;l++)
                {
                    if(arr[l]>maxf)
                    maxf=arr[l];
                }
                i++;
            }
            maxlen=Math.max(maxlen,(j-i)+1);
            j++;
        }
        return maxlen;
        
    }
}