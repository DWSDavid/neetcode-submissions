class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] A = nums1, B = nums2;
        if(A.length > B.length){
            int[] temp = A;
            A = B;
            B = temp;
        }
        int aLen = A.length;
        int bLen = B.length;
        int lenLeft = (aLen + bLen + 1) /2; // left side get an extra one when the length is odd 
        
        int lo = 0;
        int hi = aLen;

        while(lo <= hi){
            int i = lo + (hi-lo)/2; // this is the mid 
            int j = lenLeft - i; // this is how much we need from another array B   

            int aLeft  = (i == 0) ? Integer.MIN_VALUE : A[i - 1]; // to avoid index out of bound
            int aRight = (i == aLen) ? Integer.MAX_VALUE : A[i];
            int bLeft  = (j == 0) ? Integer.MIN_VALUE : B[j - 1];
            int bRight = (j == bLen) ? Integer.MAX_VALUE : B[j];

            if(aLeft <= bRight && bLeft <= aRight){
                if((aLen + bLen) % 2 != 0){
                    return Math.max(aLeft, bLeft); 
                }
                return (Math.min(aRight,bRight) + Math.max(aLeft,bLeft)) / 2.0;
            }
            else if(aLeft > bRight){
                hi = i - 1;
            }else{
                lo = i + 1;
            }
            
        }    
        return 0.0; 
    }
}
