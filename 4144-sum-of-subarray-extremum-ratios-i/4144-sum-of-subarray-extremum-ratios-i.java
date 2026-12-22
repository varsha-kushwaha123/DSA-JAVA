class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0;
        int n=nums.length;
        int i=0,j=0;
        for(i=0;i<n;i++){
             int mx=nums[i];
             int mn=nums[i];
            for( j=i;j<n;j++){
                if(nums[j]>mx){
                    mx=nums[j];
                }
                if(nums[j]<mn){
                    mn=nums[j];
                }
                ans+=(double)mx/mn;

            }
        }
        return ans;
       
       
    }
}