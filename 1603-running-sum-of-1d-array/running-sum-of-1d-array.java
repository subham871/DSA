class Solution {
    public int[] runningSum(int[] nums) {
        int size=nums.length;
        int prefix[]=new int[size];
        prefix[0]=nums[0];
       
        for(int i=1;i<size;i++)
        {
            prefix[i]=prefix[i-1]+nums[i];
            
        }

        return prefix;

    }
}