package Day3.Session2;

public class DecodingUsingDp
{
    public static int decodeNumberOfWays(String s) {
        if (s.length() == 0 || s == null )
        {
            return 0;
        }
        
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1; // Base case: there's one way to decode an empty string
        dp[1] = 1; // Base case: there's one way to decode a single character (if it's not '0')
        
        for (int i = 2; i <= n; i++) 
        {
            int oneDigit=s.charAt(i-1)-'0';
            if (oneDigit >= 1) 
            {
                dp[i] += dp[i - 1];
            }
            
            // Check the last two digits
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        
        return dp[n];
    }
    
    public static void main(String[] args) {
        String input = "226";
        System.out.println(DecodingUsingDp.decodeNumberOfWays(input)); // Output: 3
    }
}
