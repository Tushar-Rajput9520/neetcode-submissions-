class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        // char[] a=s.toCharArray();
        // char[] b=t.toCharArray();
        // Arrays.sort(a);
        // Arrays.sort(b);
        // return Arrays.equals(a,b);
        HashMap<Character,Integer> map=new HashMap<>();
         HashMap<Character,Integer> map2=new HashMap<>();
        //  for(int i=0;i<s.length();i++){         map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);                 map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
        //  }
        //  return map.equals(map2);
        int num[]=new int[26];
        for(int i=0;i<s.length();i++){
            num[s.charAt(i)-'a']++;
            num[t.charAt(i)-'a']--;
        }
        for(int i=0;i<num.length;i++){
            if(num[i]!=0){
                return false;
            }
        }
        return true;


    }
}
