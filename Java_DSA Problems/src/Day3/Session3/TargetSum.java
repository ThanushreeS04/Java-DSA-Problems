package Day3.Session3;

public class TargetSum 
{
     public int findTargetSumWays(int[] nums, int target) 
     {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        
        // If the target is greater than the sum or if (sum + target) is odd, return 0
        if (target > sum || (sum + target) % 2 != 0) {
            return 0;
        }
        
        int newTarget = (sum + target) / 2;
        int[] dp = new int[newTarget + 1];
        dp[0] = 1; // There's one way to make the sum of 0: use no numbers
        
        for (int num : nums) 
        {
            for (int j = newTarget; j >= num; j--) 
                {
                    dp[j] += dp[j - num];
                }
            }
        return dp[newTarget];
}
public static void main(String[] args) {
    TargetSum ts = new TargetSum();
    int[] nums = {1, 1, 1, 1, 1};
    int target = 3;
    System.out.println(ts.findTargetSumWays(nums, target)); // Output: 5
}
}
