package Day2.Session3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Route 
    {
        int src,dest,distance;
        Route(int src, int dest, int distance) {
            this.src = src;
            this.dest = dest;
            this.distance = distance;
        }
    }
public class LogisticRouteOptimizer 
{
        public static void main(String[] args) 
        {
            List<Route> routes=Arrays.asList(
                new Route(0, 1, 10),
                new Route(0, 2, 25),
                new Route(1, 2, 15),
                new Route(1, 3, 30),
                new Route(2, 3, 20)
            );

            analyzeRoute(routes);
        }
        public static void analyzeRoute(List<Route> routes) 
        {
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            int total=0;//sum of all the distances
            Map<Integer, Integer> map=new HashMap<>();
            //Route[] r=new Route[2];
            System.out.println(routes.get(1).src);
            for(Route r:routes)
            {
                int d=r.distance;
                min=Math.min(min,d);
                max=Math.max(max,d);
                total=total+d;
                
                //Count Connections
                map.put(r.src,map.getOrDefault(r.src, 0)+1);
                map.put(r.dest,map.getOrDefault(r.dest, 0)+1);

            }
            double average=(double)total/routes.size();
            int aboveAverage=0;
            for(Route r:routes)
            {
                if(r.distance>average)
                {
                    aboveAverage++;
                }
            }   
            System.out.println("Shortest Route: "+min);
            System.out.println("Longest Route: "+max);  
            System.out.println("Average Route: "+average);
            System.out.println("Total Distance: "+total);
            System.out.println("Routes Above Average: "+aboveAverage);

            System.out.println("City Connections:");
            for(int city:map.keySet())
            {
                System.out.println("City "+city+" has "+map.get(city)+" connections.");
            }

        }

}


