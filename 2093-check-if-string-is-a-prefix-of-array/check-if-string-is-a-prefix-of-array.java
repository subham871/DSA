class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        String ns=new String();

        for(String i:words)
        {
            sb.append(i);
            if(sb.length()>s.length())
            {
                return false;
            }
            else
            {
                ns=sb.toString();
                if(ns.equals(s))
                {
                    return true;
                }
            }
        }

        return false;

        
       
      

        
    }
}