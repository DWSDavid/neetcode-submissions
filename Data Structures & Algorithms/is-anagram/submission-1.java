class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        Map<Character,Integer> m = new HashMap<>();
        char[] sc = s.toCharArray();
        char[] tc = t.toCharArray();
        for(int i =0; i< s.length(); i++){
            m.put(sc[i], m.getOrDefault(sc[i],0) + 1);
            m.put(tc[i], m.getOrDefault(tc[i],0) - 1);
        }
        Set<Integer> vs = new HashSet<>(m.values());
        for(int i : vs){
            if (i != 0) return false; 
        }
        return true;
    }
}
