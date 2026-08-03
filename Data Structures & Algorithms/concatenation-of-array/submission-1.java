class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int temp[]=new int[2*n];
        for(int i=0;i<n;i++){
            temp[i]=nums[i];
            temp[n+i]=nums[i];
        }
        return temp;
        
    }
}