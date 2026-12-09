package datadetectives.mission5;

import datadetectives.Suspect;

public class PriorityQueue {

private Node front;

private static class Node {
    Suspect suspect;
    Node next;

    Node(Suspect suspect) {
        this.suspect = suspect;
    }
}

public PriorityQueue() {
    front = null;
}

public boolean isEmpty() {
    return front == null;
}

public void insert(Suspect suspect) {
    Node newNode = new Node(suspect);

    if (isEmpty() ||
            suspect.badge < front.suspect.badge) {

        newNode.next = front;
        front = newNode;
        return;
    }

    Node current = front;

    while (current.next != null &&
            current.next.suspect.badge <= suspect.badge) {

        current = current.next;
    }

    newNode.next = current.next;
    current.next = newNode;
}

public Suspect removeMin() {
    if (isEmpty()) {
        return null;
    }

    Suspect suspect = front.suspect;
    front = front.next;

    return suspect;
}

public void addFirst(Suspect suspect) {
    Node newNode = new Node(suspect);
    newNode.next = front;
    front = newNode;
}

public void printQueue() {
    System.out.print("VIP Queue: ");

    Node current = front;

    while (current != null) {
        System.out.print(current.suspect.id + " ");
        current = current.next;
    }

    System.out.println();
}
}