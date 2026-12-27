class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> res1 = new ArrayList<>();

        int destination = graph.length - 1;
        res1.add(0);
        return search(graph, 0, res, destination, res1);
    }

    public List<List<Integer>> search(
            int[][] graph,
            int source,
            List<List<Integer>> res,
            int destination,
            List<Integer> res1) {

        for (int x : graph[source]) {

            if (x != destination) {
                res1.add(x);
                res = search(graph, x, res, destination, res1);
                res1.remove(res1.size() - 1);
            }

            if (x == destination) {
                List<Integer> res2 = new ArrayList<>(res1);
                res2.add(x);

                res.add(res2);

            }
        }

        return res;
    }
}


// class Solution {
//     public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
//         List<List<Integer>> res = new ArrayList<>();
//         List<Integer> path = new ArrayList<>();

//         path.add(0);
//         dfs(graph, 0, path, res);

//         return res;
//     }

//     private void dfs(int[][] graph, int node,
//                      List<Integer> path,
//                      List<List<Integer>> res) {

//         if (node == graph.length - 1) {
//             res.add(new ArrayList<>(path));
//             return;
//         }

//         for (int next : graph[node]) {
//             path.add(next);

//             dfs(graph, next, path, res);

//             path.remove(path.size() - 1);
//         }
//     }
// }