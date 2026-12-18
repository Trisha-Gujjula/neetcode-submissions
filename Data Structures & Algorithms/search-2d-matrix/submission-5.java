// class Solution {
//     public boolean searchMatrix(int[][] matrix, int target) {
//         int low = 0;
//         int high = matrix.length * matrix[0].length - 1;
//         while(low<=high){
//             int mid = low+(high - low)/2;

//             int row = mid/matrix[0].length;
//             int col= mid % matrix[0].length;

//             int val = matrix[row][col];

//             if(val == target){
//                 return true;
//             }else if(val<target){
//                 low = mid +1;
//             }else{
//                 high = mid -1;
//             }
//         }
//         return false ;
//     }
// }




class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col= matrix[0].length -1;
        while(row<matrix.length && col>=0){
            if(target == matrix[row][col]){
                return true;
            }else if(matrix[row][col]>target){
                col --;
            }else{
                row++;
            }
        }
        return false;

    }
}