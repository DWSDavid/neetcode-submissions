class Solution {
    public int[] twoSum(int[] nums, int target) {
       Map<Integer, Integer> map = new HashMap<>();
       for(int i = 0; i < nums.length; i++){
        map.put(nums[i],i);
       } 
       for(int i = 0; i < nums.length; i++){
        int curd = target - nums[i];
        if(map.containsKey(curd) && map.get(curd) != i){
            return new int[]{i, map.get(curd)};
        }
       } 
       return new int[]{};     
    }
}
