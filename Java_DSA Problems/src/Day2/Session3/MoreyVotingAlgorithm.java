package Day2.Session3;

public class MoreyVotingAlgorithm 
{
    public static int majorityElement(int[] nums) {
        int candidate = 0, count = 0;

        for (int num : nums)
        {
            if(count==0)
            {
                candidate = num;
                count = 1;
            }
            if(num == candidate)
            {
                count++;
            }
            else
            {
                count--;
            }
        }

        // Verify
        count = 0;
        for (int num : nums) {
            if (num == candidate) count++;
        }

        if (count > nums.length / 2)
            return candidate;
        else
            return -1; // no majority element
    }
    public static void main(String[] args)
    {
        int[] nums = {3,2,3};
        int result = MoreyVotingAlgorithm.majorityElement(nums);
        if (result != -1) {
            System.out.println("The majority element is: " + result);
        } else {
            System.out.println("No majority element found.");
        }
    }
}

