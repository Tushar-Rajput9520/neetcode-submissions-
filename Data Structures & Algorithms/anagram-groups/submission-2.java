class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        List<List<String>> list=new ArrayList<>();
        for(String str:strs){
            // make a char Array 
            char[] ch=str.toCharArray();
            Arrays.sort(ch);
            // store this sorted aray into a new String
            String key=new String(ch);
            // chekc if it is present in map or not
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());

            }
            map.get(key).add(str);// if contain store the string
        }
        for(Map.Entry<String,List<String>> m:map.entrySet()){
            list.add(m.getValue());
        }
      return list;
    }
}
