class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
       int n = nums.length ;
       int[] dp = new int[n] ;
       Arrays.sort(nums) ;
       Arrays.fill(dp , 1) ;
       int maxIndx = 0 ;
       int maxSize = 1 ;
       for(int i = 1 ; i<n ; i++){
        for(int j = 0 ; j<i ; j++){
            if(nums[i]%nums[j]==0){
                dp[i] = Math.max(dp[i] , dp[j]+1) ;
                if(dp[i]>maxSize){
                    maxSize = dp[i] ;
                    maxIndx = i ;
                }
            }
        }}
         List<Integer> result = new ArrayList<>();
         int num = nums[maxIndx] ;
         for(int i = maxIndx ; i>=0 ; i--){
            if(num%nums[i]==0 && dp[i] == maxSize){
                result.add(nums[i]) ;
                maxSize-- ;
                num = nums[i] ;
            }
         }
         return result ;
       }}