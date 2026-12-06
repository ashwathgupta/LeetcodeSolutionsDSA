/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private static int res;

    private int[] dfs(TreeNode root, int[] arr) {

        if (root == null) {
            return arr;
        }
        int[] left = new int[2];
        left = dfs(root.left, left);
        int[] right = new int[2];
        right = dfs(root.right, right);

        arr[0] += left[0]+right[0]+root.val;
        arr[1]+= left[1]+right[1]+1; 

        if (arr[0] / arr[1] == root.val) {
            res++;
        }
        return arr;

    }

    public int averageOfSubtree(TreeNode root) {
        
        if (root == null)
            return 0;
        res=0;
        int arr[] = new int[2];

        dfs(root, arr);
        return res;

    }

    private void calculateResult(int sum, int count) {

    }
}

//AI corrected version minimal change
// class Solution {
//     private static int res;

//     private int[] dfs(TreeNode root) {

//         if (root == null) {
//             return new int[]{0, 0};
//         }

//         int[] left = dfs(root.left);
//         int[] right = dfs(root.right);

//         int sum = left[0] + right[0] + root.val;
//         int count = left[1] + right[1] + 1;

//         if (sum / count == root.val) {
//             res++;
//         }

//         return new int[]{sum, count};
//     }

//     public int averageOfSubtree(TreeNode root) {
//         res = 0;
//         dfs(root);
//         return res;
//     }
// }