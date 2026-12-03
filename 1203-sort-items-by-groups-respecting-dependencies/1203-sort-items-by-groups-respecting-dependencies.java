
import java.util.*;

class Solution {

    private List<Integer> topoSort(
        List<Integer> nodes,
        List<List<Integer>> graph,
        int[] indegree
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (result.size() != nodes.size()) {
            return new ArrayList<>();
        }

        return result;
    }

    public int[] sortItems(
        int n,
        int m,
        int[] group,
        List<List<Integer>> beforeItems
    ) {

        // 1. Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // 2. Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Store items of each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // 4. Indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // 5. Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // 6. Topological sort of groups
        List<Integer> allGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            allGroups.add(i);
        }

        List<Integer> groupOrder =
            topoSort(allGroups, groupGraph, groupIndegree);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // 7. Topological sort of items within each group
        List<Integer> answer = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems.get(g);

            List<Integer> itemOrder =
                topoSort(items, itemGraph, itemIndegree);

            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            answer.addAll(itemOrder);
        }

        // 8. Convert List<Integer> to int[]
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }
}
