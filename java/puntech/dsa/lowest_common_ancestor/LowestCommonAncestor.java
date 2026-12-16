/**
 * Lowest Common Ancestor of a Binary Tree (LeetCode 236).
 *
 * Given the root and two nodes p and q, return the deepest node that has
 * both p and q in its subtree. A node counts as its own descendant.
 *
 * Idea: ask each subtree "did you find p or q?"
 *   - node is null           -> return null
 *   - node is p or q         -> return node
 *   - both sides found one   -> this node is where they split: the LCA
 *   - only one side found    -> pass that result up
 *
 * Time:  O(n), each node visited once.
 * Space: O(h) recursion stack; log n if balanced, n if skewed.
 */
public class LowestCommonAncestor {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root; // p and q on opposite sides
        return left != null ? left : right;              // pass up whatever was found
    }

    public static void main(String[] args) {
        //         3
        //       /   \
        //      5     1
        //     / \   / \
        //    6   2 0   8
        //       / \
        //      7   4
        TreeNode n3 = new TreeNode(3), n5 = new TreeNode(5), n1 = new TreeNode(1);
        TreeNode n6 = new TreeNode(6), n2 = new TreeNode(2), n0 = new TreeNode(0);
        TreeNode n8 = new TreeNode(8), n7 = new TreeNode(7), n4 = new TreeNode(4);
        n3.left = n5; n3.right = n1;
        n5.left = n6; n5.right = n2;
        n1.left = n0; n1.right = n8;
        n2.left = n7; n2.right = n4;

        System.out.println(lowestCommonAncestor(n3, n5, n1).val); // 3
        System.out.println(lowestCommonAncestor(n3, n5, n4).val); // 5 (p is ancestor of q)
        System.out.println(lowestCommonAncestor(n3, n7, n4).val); // 2
        System.out.println(lowestCommonAncestor(n3, n6, n8).val); // 3
    }
}
