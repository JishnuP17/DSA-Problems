class Solution {
    public int maxScore(int[] nums, int k) {
        int sum = 0;int lsum =0;
        for(int i=0;i<k;i++){
            lsum += nums[i];
        }
        sum = lsum;
        if(k==nums.length){
            return sum;
        }
        int rsum = 0;
        int j = nums.length-1;
        for(int i=k-1;i>=0;i--){
            lsum = lsum - nums[i];
            rsum = rsum + nums[j];
            if(lsum+rsum > sum){
                sum = lsum+rsum;
            }
            j--;
        }
        return sum;
    }
}