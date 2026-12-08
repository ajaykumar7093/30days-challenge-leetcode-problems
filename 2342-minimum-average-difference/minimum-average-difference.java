class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }
        long longprefix=0;
        long mindiff1=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            longprefix+=nums[i];
            long leftavg=longprefix/(i+1);
            long rightavg=0;
            if(i<n-1){
                rightavg=(totalsum-longprefix)/(n-i-1);
               
            }
            long mindiff=Math.abs(leftavg-rightavg);
            if(mindiff<mindiff1){
                mindiff1=mindiff;
                ans=i;
            }
        }
        return ans;
      
        
    }
}