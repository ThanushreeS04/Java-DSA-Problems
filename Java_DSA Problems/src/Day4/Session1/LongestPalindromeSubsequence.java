package Day4.Session1;

public class LongestPalindromeSubsequence 
{
    public static void main(String[] args) 
    {
        String str = "bbbab";
        int longestLength = longestPalindromeSubseq(str);
        System.out.println("Longest Palindromic Subsequence Length: " + longestLength);
    }

    public static int longestPalindromeSubseq(String s) 
    {    
        int n = s.length();
        String rev=new StringBuilder(s).reverse().toString();
        int dp[][]=new int[n+1][n+1];

        //LCS dp
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n;j++)
            {
                if(s.charAt(i-1)==rev.charAt(j-1))
                {
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else
                {
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
         return dp[n][n];       
    }
}
