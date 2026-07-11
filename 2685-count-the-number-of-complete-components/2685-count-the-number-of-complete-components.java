class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        int[] degrees = new int[n];
        for (int[] edge : edges) {
            degrees[edge[0]]++;
            degrees[edge[1]]++;
        }

        int[] head = new int[n];
        java.util.Arrays.fill(head, -1);
        
        int len = edges.length * 2;
        int[] to = new int[len];
        int[] next = new int[len];
        int edgeIndex = 0;

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            
            // Add edge u -> v
            to[edgeIndex] = v;
            next[edgeIndex] = head[u];
            head[u] = edgeIndex++;
            
            // Add edge v -> u
            to[edgeIndex] = u;
            next[edgeIndex] = head[v];
            head[v] = edgeIndex++;
        }

        boolean[] visited = new boolean[n];
        int[] queue = new int[n];
        int completeComponentsCount = 0;

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            int headPtr = 0;
            int tailPtr = 0;
            
            // Enqueue the starting node
            queue[tailPtr++] = i;
            visited[i] = true;

            int vertexCount = 0;
            int totalEdgesCount = 0;

            // Run BFS
            while (headPtr < tailPtr) {
                int curr = queue[headPtr++];
                vertexCount++;
                totalEdgesCount += degrees[curr];

                // Traverse neighbors using the custom adjacency list
                for (int e = head[curr]; e != -1; e = next[e]) {
                    int neighbor = to[e];
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue[tailPtr++] = neighbor;
                    }
                }
            }

            if (totalEdgesCount == vertexCount * (vertexCount - 1)) {
                completeComponentsCount++;
            }
        }

        return completeComponentsCount;
    }
}
