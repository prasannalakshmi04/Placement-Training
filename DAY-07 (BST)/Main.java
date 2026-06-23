//BINARY SEARCH TREE
import java.util.*;
public class Main {
    //PROBLEM-235 (Lowest Common Ancestor of Binary Search Tree)
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q){
        if(root == null) null;
        if(root.val<p.val &&root.val<q.val){
            return lowestCommonAncestor(root.right,p,q);
        }
        if(root.val>p.val && root.val<q.val){
            return lowestCommonAncestor(root.left, p, q);
        }
        return root;
    }
    //PROBLEM-98 (Validate Binary Search Tree)
    //PROBLEM-109 (Convert Sorted List to Binary Search Tree)
    //PROBLEM-230 (Kth Smallest Element in BST)
    //PROBLEM-538 (Convert BST to Greater Tree)
    //PROBLEM-1382 (Balance a Binary Search Tree)
    



    
}
