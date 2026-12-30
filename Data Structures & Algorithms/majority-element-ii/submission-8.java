class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer> list=new ArrayList<>();
        for(int count:map.keySet()){
            if(map.get(count)>nums.length/3){
                list.add(count);
            }


        }
        return list;
        
    }
}