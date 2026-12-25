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


    public ArrayList<TreeNode> preorder (TreeNode root, ArrayList<TreeNode> res){

        if(root==null){
            return res;
        }
        res.add(root);
        res = preorder(root.left, res);
        res = preorder(root.right, res);
        return res;


    }

    public void flatten(TreeNode root) {
        if(root== null || (root.left==null && root.right == null)){
            return ;
        }

        ArrayList<TreeNode> res = new ArrayList<>();
        res = preorder(root, res);
        flat(res, root);

    }

    public void flat(ArrayList<TreeNode> list, TreeNode root){
        Iterator<TreeNode> it = list.iterator();
        
        TreeNode temp = root;
        int count = 0;
        while(it.hasNext()){
            if(count == 0){
                it.next();
                count++;
            } else{
                
                root.right= it.next();
                root.left=null;
                root=root.right;
            }
            
        }
        root=temp;
    }

}

// class Solution {
//     public void flatten(TreeNode root) {

//         TreeNode curr = root;

//         while (curr != null) {

//             if (curr.left != null) {

//                 TreeNode prev = curr.left;

//                 while (prev.right != null) {
//                     prev = prev.right;
//                 }

//                 prev.right = curr.right;

//                 curr.right = curr.left;
//                 curr.left = null;
//             }

//             curr = curr.right;
//         }
//     }
// }