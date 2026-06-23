//Number of Questions = 
import java.util.*;
public class Main {

    //PROBLEM-543 (Diameter of a Binary Tree)
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        height(root);
        return diameter;

    }
    public int height(TreeNode root){
        if(root == null) return 0;
        int h1 = height(root.left);
        int h2 = height(root.right);
        diameter = Math.max( h1+h2, diameter );
        return 1 + Math.max(h1,h2);
    }

    //PROBLEM-199 (Binary Tree Right Side View)
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new LinkedList<>();
        return viewsofTree(root,list,0);
    }
    List<Integer> viewsofTree(TreeNode root, List<Integer> list,int level){
        if(root == null) return list;
        if(level == list.size()){
            list.add(root.val);
        }
        viewsofTree(root.right,list,level+1);
        viewsofTree(root.left,list,level+1);
        return list;
    }

    //PROBLEM-114 (Flatten Binary Tree to Linked List)
    TreeNode prev = null;

    public void flatten(TreeNode root) {
        if (root == null) return;

        flatten(root.right);
        flatten(root.left);

        root.right = prev;
        root.left = null;
        prev = root;
    }

    //PROBLEM-103 (Binary Tree Zig-Zag Level Order Traversal)
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        boolean leftToRight = true;

        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();

                // normal add OR reverse add
                if (leftToRight) {
                    level.add(node.val);
                } else {
                    level.add(0, node.val); // insert at front
                }

                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }

            result.add(level);
            leftToRight = !leftToRight; // flip direction
        }

        return result;
    }

    //PROBLEM-129 (Sum root to leaf number)
    public static void main(String[] args) {
        
    } 
}
