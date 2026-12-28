class Solution {
    public boolean isPalindrome(String s) {
        char[] cs = s.toCharArray();
        Stack<Character> st = new Stack<>();
        //int len = cs.length;
        //int half = len/2;
        for(Character c: cs){
            if(Character.isLetterOrDigit(c)){
                st.push(Character.toLowerCase(c));
            }
        }
        for(Character c: cs){
            if(Character.isLetterOrDigit(c)){
                Character temp = st.pop();
                if(Character.toLowerCase(c) != temp){
                    return false;
                }
            }
        }
        return true;
    }
}
