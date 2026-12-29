class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new TreeMap<>();
        for(int n: nums){
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        Map<Integer, List<Integer>> freqMap = new TreeMap<>(Collections.reverseOrder()); // freq by key
        for(int n : map.keySet()){
            int tf = map.get(n); // the frequency of num n
            if(freqMap.get(tf) == null){
                freqMap.put(tf, new ArrayList<Integer>());
            }
            freqMap.get(tf).add(n); // just get and add is enough 
        }

        int[] res = new int[k];
        int i = 0;
        for(List<Integer> list: freqMap.values()){ // get a set of lists
            for(int n : list){
                if(i != k){
                res[i] = n;
                i++;
                }
            }
        }
        return res;
    }
}
