
package datadetectives.mission6;

import datadetectives.CaseData;
import datadetectives.Suspect;

public class ArchiveProcessor {

    private BST tree = new BST();
    private Suspect[] servedPeople;

    public void buildArchive(CaseData data) {

        tree = new BST();

        Suspect[] suspects = data.suspects;

        for (int i = 0; i < suspects.length; i++) {
            tree.insert(suspects[i]);
        }

        tree.inorder();
        tree.preorder();
        tree.postorder();
        tree.levelOrder();

        System.out.println("Height: "
                + tree.height());

        System.out.println("Leaves: "
                + tree.countLeaves());

        System.out.println("Internal Nodes: "
                + tree.countInternalNodes());
    }

    public void setServedPeople(Suspect[] servedPeople) {
        this.servedPeople = servedPeople;
    }

    private boolean hasEntered(int id) {

        for (int i = 0; i < servedPeople.length; i++) {

            if (servedPeople[i] != null &&
                    servedPeople[i].id == id) {

                return true;
            }
        }
        

        return false;
    }

    public void removeNonEntrants(CaseData data) {

        if (servedPeople == null) {
            throw new IllegalStateException(
                    "Mission 5 data is missing");
        }

        Suspect[] suspects = data.suspects;

        for (int i = 0; i < suspects.length; i++) {

            int id = suspects[i].id;

            if (!hasEntered(id)) {
                tree.delete(id);
            }
        }
        System.out.print("Final archive inorder: ");
        tree.inorder();
    }

    public int getClue6(int low, int high) {
        int count = tree.rangeCount(low, high);
        System.out.println("rangeCount(" + low + ", " + high + ") = " + count);
        return count;
    }

    public BST getTree() {
        return tree;
    }
}
