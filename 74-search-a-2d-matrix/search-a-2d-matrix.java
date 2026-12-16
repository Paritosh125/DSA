class Solution {
    //method 1
    // public int findRow(int[][] matrix , int target)
    // {
    //     int row = -1;
    //     int n = matrix.length - 1;
    //     int low = 0;
    //     int high = n;

    //     while(low <= high)
    //     {
    //         int c = (low + high)/2;
    //         int guess = matrix[c][0];
    //         if(guess <= target)
    //         {
    //             row = c ;
    //             low = c + 1;;
    //         } 
    //         else
    //         {
    //             high = c - 1;
    //         }
    //     }
    //     return row;
    // }
    public boolean searchMatrix(int[][] matrix, int target) {
        //method 1
    //    int row = findRow(matrix ,target);

    //    if(row== -1)
    //    return false;

    //    int low = 0;
    //    int high = matrix[0].length-1;

    //    while(low <= high)
    //    {
    //     int col = (low + high)/2;
    //     int guess = matrix[row][col];
    //     if(guess == target)
    //     {
    //         return true;
    //     }
    //     else if(guess < target)
    //     {
    //         low = col + 1;
    //     }
    //     else
    //     {
    //         high = col - 1;
    //     }
    //    }
    //    return false;

    //method 2
    int collen = matrix[0].length; //collen = column length
    int low = 0;
    int high =(matrix.length * collen) - 1;

    while(low <= high)
    {
        int guess = (low + high)/2;
        int row = guess/collen;
        int col = guess % collen ;

        if(matrix[row][col] == target)
        return true ; 

        else if(matrix[row][col] < target)
        low = guess + 1;

        else
        high = guess - 1;
    }
    return false ;
    }
}