class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left = 0;
        int[] freq1 = new int[26];//only 26 lower case letters + fixed result freq array
        int[] freq2 = new int[26];
        int rlen = s1.length();
        for(char c: s1.toCharArray()){ // char instead of Character (wrapper class)
            freq1[c - 'a']++; //translate the letter to its frequency
        }

        for(int right = 0; right < s2.length(); right++){
            char cr = s2.charAt(right);
            freq2[cr - 'a']++; 
            while(right - left + 1 > rlen){
                char cl = s2.charAt(left);
                freq2[cl - 'a']--;
                left++;
            }
            if(Arrays.equals(freq1, freq2)){ //We should put this outside of the while loop, but why?
                    return true;
            } // this checks whether the two arrays are matched after resizing
        }
        return false;
    }
}
