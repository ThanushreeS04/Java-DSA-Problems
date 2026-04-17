package Day1.Session1;

//2 pointer method
//Rat in a Maze Problem
public class DirectionPath 
{
    static int N=4;
    static boolean solve(int[][] matrix,int x,int y,String path)
    {
        if(x==N-1 && y==N-1 )
        {
            System.out.println(path);
            return true;
        }
        if(x>=N || y>=N || matrix[x][y]==0)
        {
            return false;
        }
        matrix[x][y]=0;
        //Down
        //Depth first Search
        if(solve(matrix,x+1,y,path+"D"))
        {
            return true;
        }
        //Right
        if(solve(matrix,x,y+1,path+"R"))
        {
            return true;
        }
        matrix[x][y]=1;//Backtracking
        return false;
    }
	public static void main(String[] args) 
	{
        int[][] matrix={{1,0,0,0},
                        {1,1,0,1},
                        {0,1,0,0},
                        {1,1,1,1}};
        solve(matrix,0,0,"");
	}

    //Test Cases

    /*1 0 1 1
      1 0 1 1  
      1 1 1 1 */

      /*0 1
        1 1  */

     /* 1 0 0 0
        0 0 0 0
        0 0 0 0 */
}

//Rat in a Maze Problem