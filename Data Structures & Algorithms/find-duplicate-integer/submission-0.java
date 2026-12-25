class Solution {
    public int findDuplicate(int[] nums) {
        
        for(int i = 0; i< nums.length; i++){
            int cur = nums[i];
            for(int j = i+1; j < nums.length; j++){
                if(cur == nums[j]){
                    return cur;
                }
            }
        }
        return 0;
    }
}
