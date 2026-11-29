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

    HashMap<Integer, Integer> map = new HashMap<>();

    public int[] findMode(TreeNode root) {

        inorder(root);

        int maxFreq = 0;

        // Find maximum frequency
        for (int freq : map.values()) {
            maxFreq = Math.max(maxFreq, freq);
        }

        // Collect all modes
        List<Integer> ans = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == maxFreq) {
                ans.add(entry.getKey());
            }
        }

        // Convert List<Integer> to int[]
        int[] result = new int[ans.size()];

        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }

        return result;
    }

    private void inorder(TreeNode root) {
        if (root == null) return;

        inorder(root.left);

        map.put(root.val, map.getOrDefault(root.val, 0) + 1);

        inorder(root.right);
    }
}

// class Solution {

//     int currCount = 0;
//     int maxCount = 0;
//     TreeNode prev = null;
//     List<Integer> modes = new ArrayList<>();

//     public int[] findMode(TreeNode root) {

//         inorder(root);

//         int[] result = new int[modes.size()];

//         for (int i = 0; i < modes.size(); i++) {
//             result[i] = modes.get(i);
//         }

//         return result;
//     }

//     private void inorder(TreeNode node) {
//         if (node == null) return;

//         inorder(node.left);

//         // Process current node
//         if (prev == null || prev.val != node.val) {
//             currCount = 1;
//         } else {
//             currCount++;
//         }

//         if (currCount > maxCount) {
//             maxCount = currCount;
//             modes.clear();
//             modes.add(node.val);
//         } else if (currCount == maxCount) {
//             modes.add(node.val);
//         }

//         prev = node;

//         inorder(node.right);
//     }
// }