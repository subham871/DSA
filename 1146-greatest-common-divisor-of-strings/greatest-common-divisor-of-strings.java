class Solution {
    public int evGCD(int a,int b)
    {
        int r;
        while(b!=0)
        {
            r=a%b;
            a=b;
            b=r;
        }
        return Math.abs(a);
    }
    public String gcdOfStrings(String str1, String str2) {
        

        if((str1+str2).equals(str2+str1)==false)
        {
            return "";
        }

        int l=str1.length();
        int m=str2.length();
        int fGCD=evGCD(l,m);

        return str1.substring(0,fGCD);

    }
}