class TimeMap {
    private Map<String, TreeMap<Integer,String>> map;

    public TimeMap() {
        map=new HashMap<>(); //initialize variable

        
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key, new TreeMap<>());
        map.get(key).put(timestamp,value);
        
    }
    
    public String get(String key, int timestamp) {
        TreeMap<Integer,String> tree=map.get(key);

        if(tree==null){
            return "";
        }

        Map.Entry<Integer,String> entry=tree.floorEntry(timestamp); //key here is timestamp
        return entry==null? "":entry.getValue();
        
    }
}
