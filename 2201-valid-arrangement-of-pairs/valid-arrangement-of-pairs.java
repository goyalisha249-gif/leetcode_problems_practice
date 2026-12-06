
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Queue<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build graph and calculate degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new LinkedList<>());
            graph.get(u).offer(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting vertex
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: Find Eulerian path using DFS
        List<Integer> path = new ArrayList<>();
        dfs(start, graph, path);

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert vertex path into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    void dfs(int node, Map<Integer, Queue<Integer>> graph,
             List<Integer> path) {

        Queue<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.poll();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
