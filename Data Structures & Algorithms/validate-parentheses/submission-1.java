class Solution {
    public boolean isValid(String s) {
        Stack<Character> ss = new Stack<>();
        Map<Character, Character> pairs = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
        );
        char[] cs = s.toCharArray();
        for(char c: cs){
            if(c == '(' || c == '{' || c == '['){
                ss.push(c);
            }
            else{
                if(ss.empty()){
                    return false;
                }else{
                    char t = ss.pop();
                    if(t != pairs.get(c)){
                        return false;
                    }
                }                
            }
        }
        return ss.isEmpty();
    }
}
