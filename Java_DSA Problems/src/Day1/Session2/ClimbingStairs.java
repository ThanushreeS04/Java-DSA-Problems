package Day1.Session2;
//Tree type of Recursion
//Climbing Stairs
public class ClimbingStairs
{
    static int climb(int N)
    {
        if(N==0 || N==1)
        {
            return 1;
        }
        return climb(N-1)+climb(N-2);
    }
    public static void main(String[] args) 
    {
        System.out.println(climb(4));
        //climb is called 9 times for N=4
    }
    /*                 climb(4)->5
                     /             \
                 climb(3)->3        climb(2)->2
                /        \              /      \   
         climb(2)->2  climb(1)->1  climb(1)->1  climb(0)->1
          /           /
climb(1)->1  climb(0)->1
*/

}
