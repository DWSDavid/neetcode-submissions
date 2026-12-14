class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] result = new int[len];
        int[] prefix = new int[len];
        int[] postfix = new int[len];

        prefix[0] = nums[0];
        postfix[len-1] = nums[len-1];
        for(int i = 1; i < len; i++){
            prefix[i] = prefix[i-1]*nums[i];
        }

        for(int j = len-2; j > 0; j--){
            postfix[j] = postfix[j+1]*nums[j];
        }

        for(int r = 0; r < len; r++){
            if(r<1){
                result[r] = 1*postfix[r+1];
            } 
            else if(r==len-1){
                result[r] = 1*prefix[r-1];
            }
            else{
            result[r] = prefix[r-1] * postfix[r+1];
            }
        }

        return result;

    }
}  
