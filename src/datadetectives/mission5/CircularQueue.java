package datadetectives.mission5;

import datadetectives.Suspect;

public class CircularQueue {

private Suspect[] queue;
private int front;
private int rear;
private int size;

public CircularQueue(int capacity) {
    queue = new Suspect[capacity];
    front = 0;
    rear = -1;
    size = 0;
}

public boolean isEmpty() {
    return size == 0;
}

public boolean isFull() {
    return size == queue.length;
}

public void enqueue(Suspect suspect) {
    if (isFull()) {
        System.out.println("REJECTED " + suspect.id);
        return;
    }

    rear = (rear + 1) % queue.length;
    queue[rear] = suspect;
    size++;
}

public Suspect dequeue() {
    if (isEmpty()) {
        return null;
    }

    Suspect suspect = queue[front];
    queue[front] = null;
    front = (front + 1) % queue.length;
    size--;

    return suspect;
}

public Suspect getFront() {
    if (isEmpty()) {
        return null;
    }

    return queue[front];
}

public boolean addFirst(Suspect suspect) {
    if (isFull()) {
        return false;
    }

    front = (front - 1 + queue.length)
            % queue.length;

    queue[front] = suspect;
    size++;
    return true;
}

public void printQueue() {
    System.out.print("Normal Queue: ");

    for (int i = 0; i < size; i++) {
        int index = (front + i) % queue.length;
        System.out.print(queue[index].id + " ");
    }

    System.out.println();
}

public int getFrontIndex() {
    return isEmpty() ? -1 : front;
}

public int getRearIndex() {
    return isEmpty() ? -1 : rear;
}
}