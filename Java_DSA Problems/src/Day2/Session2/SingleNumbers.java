package Day2.Session2;

public class SingleNumbers 
{
    public static void main(String[] args) 
    {
        int[] nums = {1,2,1,3,2,5};
        int[] result = singleNumbers(nums);
        System.out.println("The two single numbers are: " + result[0] + " and " + result[1]);
    }

    private static int[] singleNumbers(int[] nums) 
    {
        int addXor = 0;
        for (int num : nums) {
            addXor ^= num;
        }

        int diffBit = addXor & -addXor;

        int num1 = 0, num2 = 0;
        for (int num : nums) {
            if ((num & diffBit) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        return new int[]{num1, num2};
    }

}
