import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        // Find start node for Eulerian path (outDeg - inDeg == 1), else any node with outgoing edges
        int start = pairs[0][0];
        for (int u : outDeg.keySet()) {
            int out = outDeg.getOrDefault(u, 0);
            int in = inDeg.getOrDefault(u, 0);
            if (out - in == 1) {
                start = u;
                break;
            }
        }

        List<int[]> path = new ArrayList<>(pairs.length);
        // Stack stores current node; edgeStack stores the incoming edge [prev, curr] that brought us here
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<int[]> edgeStack = new ArrayDeque<>();
        nodeStack.push(start);

        while (!nodeStack.isEmpty()) {
            int curr = nodeStack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pollFirst();
                nodeStack.push(next);
                edgeStack.push(new int[]{curr, next});
            } else {
                nodeStack.pop();
                if (!edgeStack.isEmpty()) {
                    path.add(edgeStack.pop());
                }
            }
        }

        Collections.reverse(path);
        return path.toArray(new int[pairs.length][2]);
    }
}