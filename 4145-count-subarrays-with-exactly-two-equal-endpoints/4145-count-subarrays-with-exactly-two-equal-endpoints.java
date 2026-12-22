class Solution {
    public int countSubarrays(int[] nums) {
        int n=nums.length;
        int ans=0;
        HashMap<Integer,Integer>last=new HashMap<>();
        for(int i=0;i<n;i++){
            int x=nums[i];
            if(last.containsKey(x)){
                ans++;
            }
            last.put(x,i);
        }
        
       
        return ans;

        
    }
}