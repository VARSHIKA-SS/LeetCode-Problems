class Solution {
    public int maxSubArray(int[] nums) {
        int cm=0,max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int temp=cm+nums[i];
            if(temp<nums[i]){
                cm=nums[i];
            }
            else cm=temp;
            
            if(cm>max)max=cm;
        }
        return max;
    }
}