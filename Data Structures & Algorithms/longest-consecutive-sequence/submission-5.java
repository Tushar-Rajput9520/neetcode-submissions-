class Solution {
    public int longestConsecutive(int[] nums) {
        // HashSet<Integer> set=new HashSet<>();
        // int  maxi=Integer.MIN_VALUE;
        // // Add all the element in set so that no duplicate element contain in the array
        // for(int num:nums){
        //     set.add(num);
        // }
        // for(int num:nums){
        //     int count=0;
        //     int curr=num;
        //     while(set.contains(num)){
        //         count++;
        //         curr++;
        //     }
        //     maxi=Math.max(maxi,count);
        // }
        // return maxi;
        if(nums.length==0) return 0;
        int count=0;
        int longest=1;
        int lstsmall=Integer.MAX_VALUE;
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n;i++){
            int curr=nums[i];
            if(curr-1==lstsmall){
                count++;
                lstsmall=curr;
            }else if(curr!=lstsmall){
                count=1;
                lstsmall=curr;
            }
            longest=Math.max(longest,count);
        }
        return longest;
    }
}
