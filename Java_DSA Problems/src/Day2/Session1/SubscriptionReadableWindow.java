package Day2.Session1;
//4 pointer sliding window method -> HW
import java.util.*;
public class SubscriptionReadableWindow 
{
    public static int LongestWindow(int[] nums, int k) {
        int  left = 0, right = 0;
        int maxLength = 0;
        for (right = 0; right < nums.length; right++) {
            while (nums[right] - nums[left] > k) {
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        System.out.println("Enter the elements of the array");
        int[] nums = new int[n];
        for(int i=0; i<n; i++)
            nums[i] = sc.nextInt();
        System.out.println("Enter the value of k");
        int k = sc.nextInt();
        int result = LongestWindow(nums, k);
        System.out.println("The length of the longest subarray is: " + result);
        sc.close();
    }
}
