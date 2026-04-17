package Day4.Session2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
public class NetworkDelayTime 
{
    public static int newtworkDelayTime(int[][] edges,int n, int k)
    {
        List<List<int[]>> graph=new ArrayList<>();
        for(int i=0;i<=n;i++)
        {
            graph.add(new ArrayList<>());
        }
        for(int[] edge:edges)
        {
            int u=edge[0];
            int v=edge[1];  
            int w=edge[2];
            graph.get(u).add(new int[]{v,w});
        }
        int[] distance=new int[n+1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[k]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{k, 0});

        while(!pq.isEmpty())
        {
            int[] curr=pq.poll();
            int node=curr[0];
            int time=curr[1];
            if(time>distance[node])
            {
                continue;
            }
            for(int[] i:graph.get(node))
            {
                int nextNode=i[0];
                int weight=i[1];
                if(distance[node]+weight<distance[nextNode])
                {
                    distance[nextNode]=distance[node]+weight;
                    pq.offer(new int[]{nextNode,distance[nextNode]});
                }
            }
        }
        int maxTime=0;
        for(int i=1;i<=n;i++)
        {
            if(distance[i]==Integer.MAX_VALUE)
            {
                return -1;
            }
            maxTime=Math.max(maxTime,distance[i]);
        }
        return maxTime;
    }
    public static void main(String[] args) 
    {
        int[][] edges={
            {2,1,1},
            {2,3,1},
            {3,4,1}
        };
        int result=newtworkDelayTime(edges, 4, 2);
        System.out.println(result);

        }    
    }

