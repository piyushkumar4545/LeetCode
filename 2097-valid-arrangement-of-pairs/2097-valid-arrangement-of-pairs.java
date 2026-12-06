
class Solution {
    Map<Integer, List<Integer>> adj = new HashMap<>();
    List<int[]> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate degree difference
        for (int[] p : pairs) {
            int u = p[0], v = p[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        Collections.reverse(ans);

        return ans.toArray(new int[0][]);
    }

    void dfs(int u) {

        List<Integer> list = adj.get(u);

        while (list != null && !list.isEmpty()) {

            int v = list.remove(list.size() - 1);

            dfs(v);

            ans.add(new int[]{u, v});
        }
    }
}
