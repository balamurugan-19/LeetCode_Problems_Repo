class Solution {
    public int findPeakElement(int[] nums) {
        int m=nums[0];
        int h=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>m){
                m=nums[i];
                h=i;
            }
        }
        return h;
    }
}