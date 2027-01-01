class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;
    }
    private void mergesort(int[] nums,int left,int right){
        if(left>=right) return;

        int mid=left+(right-left)/2;
        mergesort(nums,left,mid);
        mergesort(nums,mid+1,right);
        merge(nums,left,mid,right);
    }
    public void merge(int[] nums,int left,int m,int right){
        List<Integer> temp=new ArrayList<>();
        int l=left;
        int r=m+1;

        while(l<=m && r<=right){
            if(nums[l]<=nums[r]){
                temp.add(nums[l]);
                l++;
            }
            else{
                temp.add(nums[r]);
                r++;
            }
        }

        while(l<=m){
            temp.add(nums[l]);
            l++;
        }

        while(r<=right){
            temp.add(nums[r]);
            r++;
        }

        for(l=left;l<=right;l++){
            nums[l]=temp.get(l-left);
        }
    }
}