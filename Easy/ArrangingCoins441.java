class Solution {
    public int arrangeCoins(int n) {
        int rows = 0;
        int coinsForNextRow = 1;

        while (n >= coinsForNextRow) {
            n -= coinsForNextRow;
            rows++;
            coinsForNextRow++;
        }

        return rows;
    }
}
