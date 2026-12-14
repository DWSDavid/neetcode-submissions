class Solution {
    public int findMin(int[] nums) {
        int min = 0;
        int max = nums.length-1;
        while(min < max){
        int mid = min + (max-min)/2; // use this all the time
            if(nums[mid] > nums[max]){
                min = mid+1; //move to the right, cuz the starting point is at the right 
            }
            else{
                max = mid;//mid itself can be the value 
            }
        }
        return nums[min];
    }
}
