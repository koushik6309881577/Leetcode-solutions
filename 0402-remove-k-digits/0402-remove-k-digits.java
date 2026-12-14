class Solution {
    public String removeKdigits(String num, int k) {
        if(k>=num.length())
        return "0";
        Stack<Character>s=new Stack<>();
        s.push(num.charAt(0));
        for(int i=1;i<num.length();i++)
        {
            while(!s.isEmpty() && num.charAt(i)<s.peek()  && k>0 )
            {
                s.pop();
                k--;
            }
            s.push(num.charAt(i));
        }
        while(k>0)
        {
        s.pop();
        k--;
        }
        StringBuilder sb=new StringBuilder();
        for(char c:s)
        sb.append(c);
        int i = 0;

        while(i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }

        String result = sb.substring(i);
 if(result.length() == 0)
            return "0";
        

        return result;
        
    }
}