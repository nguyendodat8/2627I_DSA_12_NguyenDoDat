import java.util.ArrayList;
import java.util.List;

class FloydWarshallTrace {
    static final int INF = 1000000000;
    public static void floydwarshall(int[][] graph){
        int n = graph.length;
        int[][] dist = new int[n][n];
        int[][] next = new int[n][n];
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                dist[i][j] = graph[i][j];
                if (i != j && graph[i][j] != INF){
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }
        for (int k =0; k < n; k++){
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    if(dist[i][k] != INF && dist[k][j] != INF
                            && dist[i][k] + dist[k][j] < dist[i][j]){
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];

                    }
                }
            }
        }
        printSolution(dist,next);


    }
    public static List<Integer> getPath(int u, int v, int[][] next){
        List<Integer> path = new ArrayList<>();
        if (next[u][v] == -1){
            return path;
        }
        path.add(u + 1);
        while (u != v){
            u = next[u][v];
            path.add(u + 1);
        }
        return path;
    }
    public static void printSolution(int[][] dist, int[][] next){
        int n = dist.length;
        System.out.println("Đường đi ngắn nhất giữa các cặp đỉnh");
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                if (i == j){
                    continue;

                }
                System.out.print((i+1) + "->" + (j+1) + " : ");
                if (dist[i][j] == INF){
                    System.out.println("Không có đường đi");


                } else {
                    List<Integer> path = getPath(i,j,next);
                    System.out.println("Độ dài = " + dist[i][j] + " | Lộ trình: " + path);
                }

            }
        }


    }
    public static void main(String[] args) {
        // Ma trận trọng số C (4 đỉnh: 1, 2, 3, 4)
        int[][] graph = {
                { 0,   5,   INF, INF }, // Đỉnh 1
                { 50,  0,   15,  5   }, // Đỉnh 2
                { 30,  INF, 0,   15  }, // Đỉnh 3
                { 15,  INF, 5,   0   }  // Đỉnh 4
        };

        floydwarshall(graph);
    }




}
