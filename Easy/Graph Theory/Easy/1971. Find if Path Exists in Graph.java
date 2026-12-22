class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination) return true;
        if(edges == null || edges.length == 0){
            return false;
        }
        HashMap<Integer, ArrayList<Integer>> hm = new HashMap<>();

        for(int [] x : edges){
            ArrayList<Integer> h1 = hm.getOrDefault(x[0], new ArrayList<>());
            h1.add(x[1]);
            hm.put(x[0], h1);

            ArrayList<Integer> h2 = hm.getOrDefault(x[1], new ArrayList<>());
            h2.add(x[0]);
            hm.put(x[1], h2);
        }

        return search(source, destination , new boolean [n], hm);
        
    }

    public boolean search(int source, int destination, boolean[] visited, HashMap<Integer, ArrayList<Integer>> hm) {
       
        visited[source] = true;
        if(source==destination) return true;
        ArrayList<Integer> l1 = hm.get(source);
        for(int x : l1){
            if(!visited[x]){
                if(x==destination) return true;
                if(search(x, destination, visited, hm)){
                    return true;
                }
            }
        }
        return false;


    }
}


// class Solution {
//     public boolean validPath(int n, int[][] edges, int source, int destination) {

//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

//         // Build adjacency list
//         for(int i = 0; i < n; i++) {
//             adj.add(new ArrayList<>());
//         }

//         for(int[] edge : edges) {
//             adj.get(edge[0]).add(edge[1]);
//             adj.get(edge[1]).add(edge[0]);
//         }

//         boolean[] visited = new boolean[n];

//         return dfs(source, destination, adj, visited);
//     }

//     private boolean dfs(int source, int destination,
//                         ArrayList<ArrayList<Integer>> adj,
//                         boolean[] visited) {

//         if(source == destination) return true;

//         visited[source] = true;

//         for(int neighbour : adj.get(source)) {

//             if(!visited[neighbour]) {

//                 if(dfs(neighbour, destination, adj, visited)) {
//                     return true;
//                 }
//             }
//         }

//         return false;
//     }
// }