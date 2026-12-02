import java.util.Arrays;
import java.io.*;
import java.util.StringTokenizer;

class Result  {
    static final int INF = 1000000000;
    public static int[] shortestReachOptimized(int n, int[][] graph,int s){
        int[] dist = new int[n+1];
        boolean[] visited = new boolean[n + 1];
        Arrays.fill(dist,INF);
        dist[s] = 0;
        for(int count = 1; count <= n; count++){
            int u = -1;
            int minVal = INF;
            for (int i = 1; i < n; i++){
                if (!visited[i] && dist[i] < minVal){
                    minVal = dist[i];
                    u = i;
                }
            }
            if (u == -1) break;
            visited[u] = true;
            for (int v = 1; v <= n; v++){
                if(!visited[v] && graph[u][v] != INF){
                    if (dist[u] + graph[u][v] < dist[v]){
                        dist[v] = dist[u] + graph[u][v];
                    }
                }
            }
        }
        int[] result = new int[n - 1];
        int idx = 0;
        for (int i = 1; i <= n; i++){
            if (i == s) continue;
            result[idx++] = (dist[i] == INF) ? -1 : dist[i];
        }
        return result;


    }
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()){
            return;

        }
        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        while (t-->0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int[][] graph = new int[n+1][n+1];
            for (int i = 1; i <= n; i++){
                Arrays.fill(graph[i],INF);
                graph[i][i] =0;
            }
            for (int i = 0; i < m; i++){
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                if (w < graph[u][v]){
                    graph[u][v] = w;
                    graph[v][u] = w;
                }
            }
            int s  = Integer.parseInt(br.readLine().trim());
            int[] ans = shortestReachOptimized(n,graph,s);
            for (int i = 0; i < ans.length; i++){
                out.append(ans[i]);
                if (i < ans.length - 1) out.append(" ");
            }
            out.append("\n");



        }
        System.out.println(out.toString());
    }
}
