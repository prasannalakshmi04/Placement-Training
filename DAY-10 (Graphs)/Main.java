import java.util.*;
public class Main {
    //PROBLEM-2477 (Minimum Fuel Cost to Report to the Capital)
    //PROBLEM-200 (Number of Islands)
    //PROBLEM-207 (Course Schedule)
    //PROBLEM-997 (Find the town judge)
    //PROBLEM-1791 (Find Center of Star Graph)
    //PROBLEM-130

    public static void main(String[] args) {
        //Creating a graph with adjacency list
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.println("Enter the number of edges: ");
        int e = sc.nextInt();
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0;i<v;i++){
            graph.add(new ArrayList<>());
        }
        for(int i = 0;i<e;i++){
            System.out.println("Enter the source: ");
            int s = sc.nextInt();
            System.out.println("Enter the destination: ");
            int d = sc.nextInt();
            graph.get(s).add(d);
            graph.get(d).add(s);
        }
        boolean[] visited = new boolean[v];
        System.out.println(graph);
        System.out.println("BFS: ");
        for(int i = 0; i < v; i++){
            if(!visited[i]){
                bfs(graph, i, visited);
            }       
        }
    }
    //BFS
    public static void bfs(ArrayList<ArrayList<Integer>> graph, int source, boolean[] visited){
        Queue<Integer> q = new LinkedList<>();
        visited[source] = true;
        q.add(source);
        while(!q.isEmpty()){
            int out = q.poll();
            System.out.print(out+" ");
            for(int a:graph.get(out)){
                if(visited[a]!=true){
                    visited[a] = true;
                    q.add(a);
                }
            }
        }
    }
}
