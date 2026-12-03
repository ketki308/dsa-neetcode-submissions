class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left=0;
        int right=matrix.length-1;


        while(left<=right){
            int mid=left+(right-left)/2;

        if(matrix[mid][0]<target){
            for(int i=0;i<matrix[0].length;i++){
                if(matrix[mid][i]==target){
                    return true;
                }
            }
            left=mid+1;
        }else if(matrix[mid][0]>target){
            for(int i=0;i<matrix[0].length;i++){
                if(matrix[mid][i]==target){
                    return true;
                }
            }
            right=mid-1;
        }else{
            return true;
        }
        }

        return false;
    }
}
