class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashSet<Integer> it = new HashSet<>();
        int finalAns = 0;

        for(int i =0;i<nums.length;i++){
            it.add(nums[i]);
        }

        for (int num : it){

            if(!it.contains(num-1)){

                int currAns =0;
                int val = num;
                while(it.contains(val)){
                    currAns++;
                    val++;

                }

                finalAns = Math.max(currAns,finalAns);
            }
        }

        return finalAns;
    }
}
