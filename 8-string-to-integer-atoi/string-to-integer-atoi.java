class Solution {
    public int myAtoi(String sh) {
        
        String s=sh.trim();
        int n=s.length();
        int sign=1;
        int i=0;
        int res=0;
        int digit =0;

        if(i<n && (s.charAt(i)=='+' || s.charAt(i)=='-'))
        {
            if(s.charAt(i)=='-')
            {
                sign=-1;
            }
            else
            {
                sign=1;
            }
            i++;
        }


        while(i<n && Character.isDigit(s.charAt(i)) )
        {
            digit=s.charAt(i)-'0';
            if(res>Integer.MAX_VALUE/10 || (res==Integer.MAX_VALUE/10 && digit>7))
            {
                if(sign==-1)
                {
                    return Integer.MIN_VALUE;
                }
                else
                {
                    return Integer.MAX_VALUE;
                }
            }

            res=res*10+digit;
            i++;
            
        }

        return res*sign;



    }
}