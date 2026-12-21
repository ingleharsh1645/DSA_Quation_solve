class Solution {
    public int longestOnes(int[] nums, int k){  
    //Brute Force Approaches : T.C = O(N) squar and S.C = O(1)
    //   int max_length=0;
    //   for(int i=0;i<nums.length;i++){
    //     int zero = 0;
    //     for(int j =i;j<nums.length;j++){
    //         if(nums[j]==0){
    //             zero++;
    //         }
    //         if(zero<=k){
    //             int lenth=j-i+1;
    //             max_length=Math.max(max_length,lenth);
    //         }

    //     }
       
    //   }
    //     return max_length;

    // Optimal Approaches : T.C=O(N) and S.C=O(1)  
         int max_length=0;
         int left=0;
         int right=0;
         int zero = 0;
         while(right<nums.length){
          
          if(nums[right]==0){
            zero++;
          }
          if(zero<=k){
            int length= right-left+1;
            max_length=Math.max(max_length,length);
          }

          while(zero>k){
            if(nums[left]==0){
                zero--;
            }
            left++;
          }
          right++;

         }
       return max_length;

    }




  }
