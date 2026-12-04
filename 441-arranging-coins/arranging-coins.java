class Solution {
    public int arrangeCoins(int n) {
        long coinsUsed = 0;
        int rows = 0;

        while (coinsUsed + rows + 1 <= n) {
            rows++;
            coinsUsed += rows;
        }

        return rows;
    }
}