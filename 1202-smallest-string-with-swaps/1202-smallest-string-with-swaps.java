
import java.util.*;

class Solution {

    int[] parent;

    // Find with Path Compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union two indices
    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        // Step 1: Initialize DSU
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 3: Group characters by component
        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 4: Build lexicographically smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
