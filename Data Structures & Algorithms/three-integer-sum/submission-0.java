class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

         List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
           
            if (i > 0 && nums[i] == nums[i - 1]) continue;

          
            int left = i + 1;
            int right = nums.length - 1;
            int target = -nums[i];

            while (left < right) {
                int sum = nums[left] + nums[right];

                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    list.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                 
                    while (left < right && nums[left] == nums[left - 1]) left++;
                }
            }
        }
        return list;
    }
}
        
    
