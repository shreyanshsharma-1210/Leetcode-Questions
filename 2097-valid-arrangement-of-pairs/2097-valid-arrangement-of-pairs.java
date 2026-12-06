
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        int start = pairs[0][0];

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();

            if (adj.containsKey(u) && !adj.get(u).isEmpty())
                stack.push(adj.get(u).removeLast());
            else
                path.add(stack.pop());
        }

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
