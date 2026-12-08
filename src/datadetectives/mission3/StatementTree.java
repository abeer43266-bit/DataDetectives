
package datadetectives.mission3;

public class StatementTree {
    
    private class TreeNode {
        Statement data;
        TreeNode left;
        TreeNode right;

        TreeNode(Statement data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    private TreeNode root;

    public StatementTree() {
        root = null;
    }

    public void insert(Statement statement) {
        root = insertNode(root, statement);
    }

    private TreeNode insertNode(TreeNode node, Statement statement) {
        if (node == null) {
            return new TreeNode(statement);
        }

        if (statement.getId() < node.data.getId()) {
            node.left = insertNode(node.left, statement);
        } else if (statement.getId() > node.data.getId()) {
            node.right = insertNode(node.right, statement);
        }

        return node;
    }

    public Statement search(int id) {
        TreeNode current = root;

        while (current != null) {
            if (id == current.data.getId()) {
                return current.data;
            } else if (id < current.data.getId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public void displayInOrder() {
        displayInOrder(root);
    }

    private void displayInOrder(TreeNode node) {
        if (node != null) {
            displayInOrder(node.left);
            System.out.println(node.data);
            displayInOrder(node.right);
        }
    }
}


