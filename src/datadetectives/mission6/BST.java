
package datadetectives.mission6;

import datadetectives.Suspect;

public class BST {

    static class Node {
        Suspect suspect;
        Node left, right;

        Node(Suspect suspect) {
            this.suspect = suspect;
        }
    }

    private Node root;

    Node getRoot() {
        return root;
    }

    public void insert(Suspect suspect) {
        root = insert(root, suspect);
    }

    private Node insert(Node node, Suspect suspect) {
        if (node == null)
            return new Node(suspect);

        if (suspect.id < node.suspect.id)
            node.left = insert(node.left, suspect);

        else if (suspect.id > node.suspect.id)
            node.right = insert(node.right, suspect);

        else
            System.out.println("DUPLICATE " + suspect.id);

        return node;
    }

    private Node findNode(int id) {
        Node current = root;

        while (current != null) {
            if (id == current.suspect.id)
                return current;

            if (id < current.suspect.id)
                current = current.left;
            else
                current = current.right;
        }

        return null;
    }

    public Suspect search(int id) {
        Node node = findNode(id);
        return node == null ? null : node.suspect;
    }

    public void delete(int id) {
        Node node = findNode(id);

        if (node == null)
            return;

        String type;

        if (node.left == null && node.right == null)
            type = "leaf";

        else if (node.left == null || node.right == null)
            type = "one child";

        else
            type = "two children";

        root = deleteNode(root, id);

        System.out.println("Deleted " + id + ": " + type);
        inorder();
    }

    private Node deleteNode(Node node, int id) {
        if (node == null)
            return null;

        if (id < node.suspect.id) {
            node.left = deleteNode(node.left, id);

        } else if (id > node.suspect.id) {
            node.right = deleteNode(node.right, id);

        } else {
            if (node.left == null)
                return node.right;

            if (node.right == null)
                return node.left;

            Node successor = node.right;

            while (successor.left != null)
                successor = successor.left;

            node.suspect = successor.suspect;

            node.right = deleteNode(node.right,
                    successor.suspect.id);
        }

        return node;
    }

    public void inorder() {
        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null)
            return;

        inorder(node.left);
        System.out.print(node.suspect.id + " ");
        inorder(node.right);
    }

    public void preorder() {
        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node) {
        if (node == null)
            return;

        System.out.print(node.suspect.id + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder() {
        System.out.print("Postorder: ");
        postorder(root);
        System.out.println();
    }

    private void postorder(Node node) {
        if (node == null)
            return;

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.suspect.id + " ");
    }

    public void levelOrder() {
        System.out.print("Level-order: ");

        if (root != null) {

            Node[] queue = new Node[
                    countLeaves() + countInternalNodes()];

            int front = 0;
            int rear = 0;

            queue[rear++] = root;

            while (front < rear) {

                Node current = queue[front++];

                System.out.print(current.suspect.id + " ");

                if (current.left != null)
                    queue[rear++] = current.left;

                if (current.right != null)
                    queue[rear++] = current.right;
            }
        }

        System.out.println();
    }

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null)
            return -1;

        return 1 + Math.max(height(node.left),
                            height(node.right));
    }

    public int countLeaves() {
        return countLeaves(root);
    }

    private int countLeaves(Node node) {
        if (node == null)
            return 0;

        if (node.left == null && node.right == null)
            return 1;

        return countLeaves(node.left)
                + countLeaves(node.right);
    }

    public int countInternalNodes() {
        return countInternalNodes(root);
    }

    private int countInternalNodes(Node node) {
        if (node == null ||
                (node.left == null && node.right == null))
            return 0;

        return 1 + countInternalNodes(node.left)
                 + countInternalNodes(node.right);
    }

    public int rangeCount(int low, int high) {
        if (low > high)
            return 0;

        return rangeCount(root, low, high);
    }

    private int rangeCount(Node node, int low, int high) {
        if (node == null)
            return 0;

        int id = node.suspect.id;
        int count = 0;

        if (id > low)
            count += rangeCount(node.left, low, high);

        if (id >= low && id <= high)
            count++;

        if (id < high)
            count += rangeCount(node.right, low, high);

        return count;
    }
}
