class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped (-1) items so they don't get forced together
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // 2. Build item-level and group-level directed graphs + in-degree arrays
        List<List<Integer>> itemAdj = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<List<Integer>> groupAdj = new ArrayList<>();
        int[] groupIndegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupAdj.add(new ArrayList<>());
        }

        for (int v = 0; v < n; v++) {
            int gv = group[v];
            for (int u : beforeItems.get(v)) {
                // Item dependency: u must come before v
                itemAdj.get(u).add(v);
                itemIndegree[v]++;

                // Group dependency: if u and v are in different groups, group[u] must precede group[v]
                int gu = group[u];
                if (gu != gv) {
                    groupAdj.get(gu).add(gv);
                    groupIndegree[gv]++;
                }
            }
        }

        // 3. Topologically sort groups and items separately
        List<Integer> groupOrder = topoSort(totalGroups, groupAdj, groupIndegree);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndegree);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        // 4. Bucket sorted items by their group ID
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int g = 0; g < totalGroups; g++) {
            groupedItems.put(g, new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // 5. Assemble final answer following the valid group order
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(int count, List<List<Integer>> adj, int[] indegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : adj.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == count ? order : Collections.emptyList();
    }
}