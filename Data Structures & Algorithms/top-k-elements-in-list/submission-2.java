class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //create a map aand count the freq 
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        // convert the map value into the list
        ArrayList<Integer> list=new ArrayList<>(map.keySet());
        // sort the list acc des order
        Collections.sort(list,(a,b)->map.get(b)-map.get(a));
        int ans[]=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=list.get(i);
        }
        return ans;
        
    }
}
