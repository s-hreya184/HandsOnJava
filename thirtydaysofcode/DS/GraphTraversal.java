package DS;

import java.util.*;
class KruskalEdge {
    // Endpoints of the channel
    int u, v; 
    // Weight/bandwidth of the channel
    int bandwidth; 

    KruskalEdge(int u, int v, int bandwidth) {
        this.u = u;
        this.v = v;
        this.bandwidth = bandwidth;
    }
}

// Disjoint Set Union (DSU) structure for Kruskal's algorithm
class DSU {
    int[] parent;
    
    // Initialize DSU for n vertices (assuming 1-based indexing)
    DSU(int n) {
        parent = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;
    }
    
    // Find the representative (root) of the set containing i (with path compression)
    int find(int i) {
        if (parent[i] == i) return i;
        return parent[i] = find(parent[i]);
    }
    
    // Union of the sets containing i and j
    // Returns true if a union occurred (i.e., they were in different sets)
    boolean union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
            return true;
        }
        return false;
    }
}

public class GraphTraversal {

    // Adjacency List for the graph, used for Task 1 (Pathfinding)
    private List<KruskalEdge>[] adj;
    private List<KruskalEdge> allEdges;
    private int n; 
    private int m; 

    public GraphTraversal(int n, int m) {
        this.n = n;
        this.m = m;
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        allEdges = new ArrayList<>();
    }

    public void addChannel(int u, int v, int w) {
        // For Adjacency List (Task 1) - storing edges in both directions
        adj[u].add(new KruskalEdge(u, v, w));
        adj[v].add(new KruskalEdge(v, u, w));
        
        // For Kruskal's (Task 2) - storing the edge once
        allEdges.add(new KruskalEdge(u, v, w));
    }

    // --- Task 1: Find the path using DFS --- 
    public void task1FindPath(int st_v, int en_v) {
        boolean[] visited = new boolean[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(parent, -1);
        
        if (dfs(st_v, en_v, visited, parent)) {
            System.out.print("Task 1: ");
            printPath(st_v, en_v, parent);
        } else {
            System.out.println("Task 1: Path not found.");
        }
    }

    private boolean dfs(int current, int target, boolean[] visited, int[] parent) {
        visited[current] = true;

        if (current == target) {
            return true;
        }

        // Iterate over neighbors of 'current'
        for (KruskalEdge edge : adj[current]) {
            int neighbor = edge.v; 
            if (!visited[neighbor]) {
                parent[neighbor] = current; 
                // Record the path
                if (dfs(neighbor, target, visited, parent)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void printPath(int start, int end, int[] parent) {
        Stack<Integer> path = new Stack<>();
        int curr = end;
        while (curr != -1) {
            path.push(curr);
            curr = parent[curr];
        }
        
        // Print the path from start to end
        StringBuilder sb = new StringBuilder();
        while (!path.isEmpty()) {
            sb.append(path.pop());
            if (!path.isEmpty()) {
                sb.append(", ");
            }
        }
        System.out.println(sb.toString());
    }
    
    // --- Task 2: Maximum Spanning Tree (Kruskal's) --- [cite: 5, 6, 7]

    public long task2MaxBandwidthMST() {
        // 1. Sort edges in descending order of bandwidth to maximize the sum
        allEdges.sort((e1, e2) -> Integer.compare(e2.bandwidth, e1.bandwidth)); 

        DSU dsu = new DSU(n);
        long maxBandwidthSum = 0;
        int edgesCount = 0;
        
        // 2. Kruskal's main loop: iterate through sorted edges
        for (KruskalEdge edge : allEdges) {
            if (edgesCount == n - 1) { // Stop when n-1 channels are selected [cite: 5]
                break;
            }
            
            // If adding the edge does not create a cycle (i.e., u and v are in different sets)
            if (dsu.union(edge.u, edge.v)) {
                maxBandwidthSum += edge.bandwidth;
                edgesCount++;
            }
        }
        
        System.out.println("Task 2: " + maxBandwidthSum); // Print this sum 
        return maxBandwidthSum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input: n m
        // n stations (1 <= n <= 10^5), m channels (n-1 <= m <= 2*10^5) [cite: 2, 3]
        int n = scanner.nextInt(); 
        int m = scanner.nextInt();

        GraphTraversal graph = new GraphTraversal(n, m);
        
        // Input: m lines of u_i v_i w_i (channel/edge and bandwidth)
        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int w = scanner.nextInt(); // bandwidth
            graph.addChannel(u, v, w);
        }
        
        // Input: st_v en_v (start and end stations for Task 1)
        int st_v = scanner.nextInt();
        int en_v = scanner.nextInt();

        // --- Execute Tasks ---
        graph.task1FindPath(st_v, en_v);
        graph.task2MaxBandwidthMST();
        
        scanner.close();
    }
}