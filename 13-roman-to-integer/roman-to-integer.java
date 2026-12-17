class Solution {

    public int findint(char ch)
        {
            switch(ch)
            {
                case 'I': return 1;
                case 'V': return 5;
                case 'X': return 10;
                case 'L': return 50;
                case 'C': return 100;
                case 'D': return 500;
                case 'M': return 1000;
                default: return 0;
            }
        }
        
    public int romanToInt(String s) {
        int size=s.length();
        char c;
        int total=0;
      
        for (int i=0;i<size;i++)
        {
            
            if(i+1<size && findint(s.charAt(i))<findint(s.charAt(i+1)) )
            {
                total-=findint(s.charAt(i));
            }
            else
            {
                total+=findint(s.charAt(i));
            }
        }

        return total;

        
        


        
    }
}