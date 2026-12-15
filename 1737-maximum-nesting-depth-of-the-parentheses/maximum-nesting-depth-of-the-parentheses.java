class Solution {
    public int maxDepth(String s) {

        int m=0;
        int ans=0;
        for(char c:s.toCharArray())
        {
            if(c=='(' || c==')')
            {
                if(c=='(')
                {
                    m++;
                    ans=Math.max(ans,m);
                }
                else
                {
                    m--;
                }
            }
        }
        return ans;
        
    }
}