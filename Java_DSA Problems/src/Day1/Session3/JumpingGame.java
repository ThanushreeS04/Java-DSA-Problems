package Day1.Session3;

public class JumpingGame 
{
    static boolean canJump(int[] nums)
    {
        int maxReach=0;
        for (int i=0; i<nums.length; i++) 
        {
            if(i>maxReach)
            {
                return false;
            }
        
            maxReach=Math.max(maxReach, i+nums[i]);
            if (maxReach>nums.length-1) 
            {
                return true;
            }
        }
        return true;
    }
            
            
        
    public static void main(String[] args) 
    {
        int[] nums={2,3,4,9,0};   //1,0,2
        boolean ans=canJump(nums);
        System.out.println(ans);
    }
}
