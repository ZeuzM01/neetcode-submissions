class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int left =1 ;
        int right = 1; 

        for(int i =0;i<nums.length;i++){

            if(i ==0){
            ans [i] = 1;
           
            }

            else{
                ans[i] = left;
            }

            left = left*nums[i];

        }

        for(int i = nums.length-1;i>=0;i--){

                if(i == nums.length -1){
                    ans [i] = ans[i]*1;
                }

                else{
                    ans[i] =ans[i] * right;
                }

                right = right * nums[i];
        }

        return ans;
    }
}  
