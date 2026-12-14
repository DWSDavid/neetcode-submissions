class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int min = 0;
        int max = matrix.length*matrix[0].length -1;
        int cols = matrix[0].length;
        while(min <= max){
            int mid = (min+max)/2;
            int x = mid/cols;
            int y = mid%cols;
            if(matrix[x][y] == target){return true;}
            else if(matrix[x][y] < target){
                min = mid + 1;
            }
            else{
                max = mid -1;
            }

        }
        return false;
    }
}
