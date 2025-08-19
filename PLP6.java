// Author: Kadie Jenkins
// Date: July 21, 2025
// Description: binary search tree that decides whether the tree is height balanced

import BinarySearchTree.Node;

public class BinarySearchTree {

    private class Node {
        String data;
        Node left;
        Node right;

        Node(String data) {
            this.data = data;
        }
    }

    private Node root;

    public Boolean isBalanced() {
        return isBalanced(root) != -1;
    }

    private int isBalanced(Node node) {
        if (node == null) return 0;

        int leftHeight = isBalanced(node.left);
        int rightHeight = isBalanced(node.right);

        if (leftHeight == -1 || rightHeight == -1) return -1;
        if (Math.abs(leftHeight - rightHeight) > 1) return -1;

        return 1 + Math.max(leftHeight, rightHeight);
    }
}
