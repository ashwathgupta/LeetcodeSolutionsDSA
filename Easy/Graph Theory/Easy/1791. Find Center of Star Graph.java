class Solution {
    public int findCenter(int[][] edges) {
        int arr[] = new int[edges[0].length];
        arr = edges[0];

        for (int i = 1; i < edges.length; i++) {

            if (edges[i][0] != arr[0] && edges[i][1] != arr[0]) {
                return arr[1];
            }

        }
        return arr[0];
    }
}

//AI optimized
// class Solution {
//     public int findCenter(int[][] edges) {

//         if (edges[0][0] == edges[1][0] ||
//             edges[0][0] == edges[1][1]) {
//             return edges[0][0];
//         }

//         return edges[0][1];
//     }
// }