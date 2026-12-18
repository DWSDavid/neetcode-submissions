class Entry{
    public String s;
    public int timeStamp;
    public Entry(String s, int timeStamp){
        this.s = s;
        this.timeStamp = timeStamp;

    }
}

class TimeMap {
    Map<String, List<Entry>> map;

    public TimeMap() {
        this.map = new HashMap<>();

    }
    
    public void set(String key, String value, int timestamp) {
        if(map.containsKey(key)){
            List<Entry> l = map.get(key);
            l.add(new Entry(value, timestamp)); // there is key within already
        }else {
            List<Entry> nList = new ArrayList<>();
            nList.add(new Entry(value,timestamp));
            map.put(key,nList);
        }
    }
    
    public String get(String key, int timestamp) {
        if(map.get(key) == null) return "";
        List<Entry> cur = map.get(key);
        int min = 0;
        int max = cur.size() - 1;
        String res = "";
        while(min <= max){
            int mid = min + (max-min)/2;

            if(cur.get(mid).timeStamp <= timestamp){
                res = cur.get(mid).s;
                min = mid + 1;
            }
            else{
                max = mid - 1;
            }
        }
        return res;
    }
}
