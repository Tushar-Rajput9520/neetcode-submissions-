class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n=strs.length;
        int idx=0;
        Arrays.sort(strs);
        String a=strs[0];
        String b=strs[n-1];

        while(idx<a.length() && idx<b.length() ){
            if(a.charAt(idx)==b.charAt(idx)){
                idx++;
            }else{
                break;
            }
        }
        return a.substring(0,idx);

    }
}