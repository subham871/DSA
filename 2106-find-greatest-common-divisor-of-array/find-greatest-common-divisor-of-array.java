class Solution {
    public int evalGCD(int a, int b)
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
    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        int small=nums[0];
        int last=nums.length-1;
        int large=nums[last];
        int res=evalGCD(large,small);

        return Math.abs(res);
    }
}