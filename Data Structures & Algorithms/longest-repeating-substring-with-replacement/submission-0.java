class Solution {
    public int characterReplacement(String s, int k) {
    int left = 0;
    int[] freq = new int[26];
    int maxFreq = 0; // the result 
    int maxLen = 0;

    for(int right = 0; right < s.length(); right++){
        char c = s.charAt(right);
        freq[c - 'A']++; // the freq of that item increase
        maxFreq = Math.max( freq[c-'A'], maxFreq); // remember to update the maxFreq after right++ as well and before the if-else on the k
        while(right-left+1-maxFreq > k){// should be strictly greater than k
            // the changes needed surpass the allowed k times
            char cl = s.charAt(left);
            freq[cl - 'A']--;
            left++;
            maxFreq = 0;
            for(int f: freq){
                maxFreq = Math.max(f, maxFreq);
            }
        }
        maxLen = Math.max(maxLen, right - left + 1);// update the maxFreq + Chareacter calculation is allowed in Java 
    }   
    return maxLen;
    }
}
