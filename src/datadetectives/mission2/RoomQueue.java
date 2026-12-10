package datadetectives.mission2;

public class RoomQueue {
    private int[] items;
    private int front;
    private int rear;
    private int count;

    public RoomQueue(int capacity) {
        if (capacity < 1) {
            capacity = 1;
        }

        items = new int[capacity];
        front = 0;
        rear = 0;
        count = 0;
    }

    public void enqueue(int room) {
        if (count == items.length) {
            grow();
        }

        items[rear] = room;
        rear = (rear + 1) % items.length;
        count++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        int room = items[front];
        front = (front + 1) % items.length;
        count--;
        return room;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private void grow() {
        int[] bigger = new int[items.length * 2];

        for (int i = 0; i < count; i++) {
            bigger[i] = items[(front + i) % items.length];
        }

        items = bigger;
        front = 0;
        rear = count;
    }
}