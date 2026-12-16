class Solution {
    public int minMoves(int[] nums) {
        if(nums.length==1) return 0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(nums[i],max);
        }
        int cnt=0;
        for(int i=0;i<nums.length;i++)
        {
            cnt+=(max-nums[i]);
        }
        return cnt;
        
    }
}