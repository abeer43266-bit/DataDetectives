package datadetectives.mission5;

import datadetectives.Suspect;

public class Deque {

private Node front;
private Node rear;
private int size;

private static class Node {
    Suspect suspect;
    Node next;
    Node prev;

    Node(Suspect suspect) {
        this.suspect = suspect;
    }
}

public boolean isEmpty() {
    return size == 0;
}

public void addLast(Suspect suspect) {
    Node newNode = new Node(suspect);

    if (isEmpty()) {
        front = newNode;
        rear = newNode;
    } else {
        rear.next = newNode;
        newNode.prev = rear;
        rear = newNode;
    }

    size++;
}

public void addFirst(Suspect suspect) {
    Node newNode = new Node(suspect);

    if (isEmpty()) {
        front = newNode;
        rear = newNode;
    } else {
        newNode.next = front;
        front.prev = newNode;
        front = newNode;
    }

    size++;
}

public Suspect removeLast() {
    if (isEmpty()) {
        return null;
    }

    Suspect suspect = rear.suspect;

    rear = rear.prev;

    if (rear == null) {
        front = null;
    } else {
        rear.next = null;
    }

    size--;
    return suspect;
}

public Suspect getLast() {
    if (isEmpty()) {
        return null;
    }

    return rear.suspect;
}

public Suspect[] toArray() {
    Suspect[] result = new Suspect[size];
    Node current = front;

    for (int i = 0; i < size; i++) {
        result[i] = current.suspect;
        current = current.next;
    }

    return result;
}

public void printDeque() {
    System.out.print("Served: ");

    Node current = front;

    while (current != null) {
        System.out.print(current.suspect.id + " ");
        current = current.next;
    }

    System.out.println();
}
}