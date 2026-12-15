class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int min = 0;
        int max = n-1;
        while(min < max){
            int mid = min + (max - min)/2;
            if(nums[mid] > nums[max]){
                min = mid + 1;
            }
            else{
                max = mid; // no need to delete one, bec mid can also be one of the min value, that's the reason why it's not min <= max. But I am still not sure about the reason behind
            }
        }
        int rot = min; 
        int start = 0;
        int end = n-1;
        while(start <= end){
            int mid = start + (end - start)/2;
            int real = (mid + rot) % n;
            if(nums[real] == target){
                return real;
            }
            else if(target > nums[real]){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
