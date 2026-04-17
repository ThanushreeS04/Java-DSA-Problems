package Day2.Session1;

import java.util.*;

public class LongestUniqueSubstring 
{
    public static int lengthOfLongestSubstring(String s)
    {
        Set<Character> set= new HashSet<>();
        int left=0, right=0;
        int maxLength=0;
        while(right<s.length())
        {
            if(!set.contains(s.charAt(right)))
            {
                set.add(s.charAt(right));
                right++;
                maxLength=Math.max(maxLength, right-left);
            }
            else
            {
                set.remove(s.charAt(left));
                left++;
            }
        }
        return maxLength;       
    }
    public static void main(String[] args) 
    {
        String str="abcabcbb";
        int result=lengthOfLongestSubstring(str);
        System.out.println("The length of the longest substring without repeating characters is: " + result);
    }
}
