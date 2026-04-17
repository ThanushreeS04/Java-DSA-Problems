package Day3.Session3;

public class CoinChange
{
    public static int change(int[] coins, int amount) 
    {
        int[] dp = new int[amount + 1];
        dp[0]=1;
        for (int coin : coins) 
        {
            for(int j=coin; j<=amount; j++)
            {
                dp[j] += dp[j-coin];
            }
        }
        return dp[amount];
    }
    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println(change(coins, amount)); 
    }
}