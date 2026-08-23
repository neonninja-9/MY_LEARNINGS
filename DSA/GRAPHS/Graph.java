import java.util.*;
public class Graph{
    public static void dfs(int node, List<List<Integer>> graph, boolean[] visited) {
        // 1. Mark the current node as visited
        visited[node] = true;
        
        // 2. Process the node
        System.out.print(node + " ");
        
        // 3. Dive deep into each unvisited neighbor
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited);
            }
        }
    }

    public static void bfs(int node, List<List<Integer>> graph , boolean[] visited){
        Queue<Integer> queue = new LinkedList<>();
        
        // 1. Add the starting node to the queue and mark it visited
        queue.add(node);
        visited[node] = true;
        
        while (!queue.isEmpty()) {
            // 2. Pull the next node from the front of the queue and process it
            int curr = queue.poll();
            System.out.print(curr + " ");
            
            // 3. Add all unvisited neighbors to the back of the queue
            for (int neighbor : graph.get(curr)) {
                if (!visited[neighbor]) {
                    // Mark visited immediately to prevent adding the same node multiple times
                    visited[neighbor] = true; 
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        int n = 4; // Number of nodes (0 to 3)
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        
        // Building a simple connected graph: 0-1, 0-2, 1-3
        graph.get(0).addAll(Arrays.asList(1, 2));
        graph.get(1).addAll(Arrays.asList(0, 3));
        graph.get(2).add(0);
        graph.get(3).add(1);

        // Track visited nodes (defaults to false)
        boolean[] visited = new boolean[n];
        
        // Start DFS from node 0
        dfs(0, graph, visited);
        bfs(n, graph, visited);
    }
}
