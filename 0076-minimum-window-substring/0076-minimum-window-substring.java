class Solution {
    public String minWindow(String s, String t) {
        int c=0;
        int minlen=Integer.MAX_VALUE;
        int i=0;
        int j=0;
        int h[]=new int[256];
        int ind=-1;
        for(int k=0;k<t.length();k++)
        h[t.charAt(k)]++;
        while(j<s.length())
        {
            int  val=s.charAt(j);
            if(h[val]>0)
            {
            c++;
            }
            h[val]--;
            
            while(c==t.length())
            {
                if((j-i)+1<minlen)
                {
                    minlen=(j-i)+1;
                    ind=i;
                }
                h[s.charAt(i)]++;
                
                if(h[s.charAt(i)]>0)
                c-=1;
                i++;


            }
            j++;


        }
        return ind==-1?"":s.substring(ind,ind+minlen);
        
    }
}