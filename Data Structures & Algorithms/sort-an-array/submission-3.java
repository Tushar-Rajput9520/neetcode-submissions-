class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums,0,nums.length-1);
        return nums;
        
    }
    public void mergeSort(int arr[],int l,int r){
        if(l>=r) return ;
        int mid=l+(r-l)/2;
        mergeSort(arr,l,mid);
        mergeSort(arr,mid+1,r);
        merge(arr,l,mid,r);
    }
    public void merge(int arr[],int l, int mid,int r){
        ArrayList<Integer> temp=new ArrayList<>();
        int i=l;
        int j=mid+1;
        while(i<=mid && j<=r){
            if(arr[i]<=arr[j]){
                temp.add(arr[i]);
                i++;
            }else{
                temp.add(arr[j]);
                j++;
            }
        }
        while(i<=mid){
            temp.add(arr[i++]);
        }
         while(j<=r){
            temp.add(arr[j++]);
        }
        int k=0;
        for( i=l;i<=r;i++){
            arr[i]=temp.get(k++);
        }
    }
}