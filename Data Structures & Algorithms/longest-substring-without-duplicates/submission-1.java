class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLen = 0; // the final ans 
        Set<Character> st = new TreeSet<>();
        for(int right = 0; right < s.length(); right++){
            char c = s.charAt(right);
            while(st.contains(c)){
                char lc = s.charAt(left);
                st.remove(lc);
                left++;
            }
            st.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
            //right++; // move right first then update the maxLen
            //st.add(c);// this has no impact to the overall length 
        }
        return maxLen;

    }
}
