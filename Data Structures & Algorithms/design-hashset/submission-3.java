class MyHashSet {
    // ArrayList<Integer> list;
    boolean arr[];

    public MyHashSet() {
    //    list=new ArrayList<>();
    arr=new boolean[1000001];
        
    }
    
    public void add(int key) {
        // if(!list.contains(key)){
        //     list.add(key);
        // }
        arr[key]=true;
        
    }
    
    public void remove(int key) {
        // list.remove(Integer.valueOf(key));
        // value of give the the index of the search element and 
        //than remove fun remove the find index from the list
        arr[key]=false;
        

        
    }
    
    public boolean contains(int key) {
        // return list.contains(key);
        return arr[key];
        
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */