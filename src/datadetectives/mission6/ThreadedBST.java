
package datadetectives.mission6;

import datadetectives.Suspect;

public class ThreadedBST {

    private static class ThreadedNode {

        Suspect suspect;
        ThreadedNode left, right;
        boolean isRightThread;

        ThreadedNode(Suspect suspect) {
            this.suspect = suspect;
        }
    }

    private ThreadedNode root;
    private ThreadedNode next;

    public void convertToThreaded(BST tree) {
        root = copyTree(tree.getRoot());
        next = null;
        createThreads(root);
    }

    private ThreadedNode copyTree(BST.Node node) {

        if (node == null)
            return null;

        ThreadedNode copy = new ThreadedNode(node.suspect);

        copy.left = copyTree(node.left);
        copy.right = copyTree(node.right);

        return copy;
    }

    private void createThreads(ThreadedNode node) {

        if (node == null)
            return;

        createThreads(node.right);

        if (node.right == null) {
            node.right = next;
            node.isRightThread = true;
        }

        next = node;

        createThreads(node.left);
    }

    private ThreadedNode leftMost(ThreadedNode node) {

        while (node != null && node.left != null)
            node = node.left;

        return node;
    }

    public void inorderWithoutStack() {

        System.out.print("Threaded Inorder: ");

        ThreadedNode current = leftMost(root);

        while (current != null) {

            System.out.print(current.suspect.id + " ");

            if (current.isRightThread)
                current = current.right;
            else
                current = leftMost(current.right);
        }

        System.out.println();
    }
}
