package Day1.Session2;
//Coco Eating Bananas Problem
public class BannanaEatingProblem 
{
    public static int minEatingSpeed(int[] piles,int H)
    {
        int left=1;
        int n=piles.length;
        int right=Math.max(piles[0],piles[n-1]);
        int answer=right;
        while(left<=right)
        {
            int mid=(left+right)/2;
            int totalHours=0;
            for(int pile:piles)
            {
                totalHours+=(pile+mid-1)/mid;
            }
            if(totalHours<=H)   
            {
                answer=mid;
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }
        }
        return answer;
    }
    public static void main(String[] args) 
    {
        int[] piles={3,6,7,11};
        int H=8;
        System.out.println(minEatingSpeed(piles,H));
    }
}
