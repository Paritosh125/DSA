class Solution {
    public boolean isPowerOfThree(int n) {

        if(n <= 0)
        return false ; 

        
        int low = 0;
        int high = n/3 ; 

        while(low <= high)
        {
            int guess = low + (high - low)/2; 

            if(Math.pow(3,guess)== n)
            {
                return true ;
            }
            else if(Math.pow(3,guess) > n)
            {
                high = guess - 1;
            }
            else
            {
                low = guess + 1;
            }
        }
        return false ;
    }
}