package datadetectives.mission5;

import datadetectives.CaseData;
import datadetectives.Suspect;

public class GateProcessor {

private CircularQueue normalQueue;
private PriorityQueue vipQueue;
private Deque served;

private boolean[] servedFromVIP;
private int servedCount;

public void processGate(CaseData data) {

    normalQueue = new CircularQueue(data.gateCapacity);
    vipQueue = new PriorityQueue();
    served = new Deque();

    servedFromVIP = new boolean[data.gateEvents.length];
    servedCount = 0;

    for (String event : data.gateEvents) {

        String[] parts = event.trim().split("\\s+");

        System.out.println("\nEvent: " + event);

        if (parts[0].equals("ARRIVE")) {

            int id = Integer.parseInt(parts[1]);
            Suspect suspect = findSuspect(data, id);

            if (suspect != null) {
                normalQueue.enqueue(suspect);
            }

        } else if (parts[0].equals("VIP")) {

            int id = Integer.parseInt(parts[1]);
            Suspect suspect = findSuspect(data, id);

            if (suspect != null) {
                vipQueue.insert(suspect);
            }

        } else if (parts[0].equals("SERVE")) {

            Suspect suspect = null;
            boolean fromVIP = false;

            if (!vipQueue.isEmpty()) {
                suspect = vipQueue.removeMin();
                fromVIP = true;

            } else if (!normalQueue.isEmpty()) {
                suspect = normalQueue.dequeue();
            }

            if (suspect != null) {
                served.addLast(suspect);
                servedFromVIP[servedCount] = fromVIP;
                servedCount++;
            }

        } else if (parts[0].equals("UNDO")) {

            if (!served.isEmpty()) {

                Suspect suspect = served.getLast();
                boolean fromVIP =
                        servedFromVIP[servedCount - 1];

                if (fromVIP) {
                    vipQueue.addFirst(suspect);
                    served.removeLast();
                    servedCount--;

                } else if (normalQueue.addFirst(suspect)) {
                    served.removeLast();
                    servedCount--;

                } else {
                    System.out.println("UNDO FAILED: Queue full");
                }
            }
        }

        System.out.println("Front: "
                + normalQueue.getFrontIndex());

        System.out.println("Rear: "
                + normalQueue.getRearIndex());

        normalQueue.printQueue();
        vipQueue.printQueue();
        served.printDeque();
    }

    System.out.println("\nClue 5: " + getLastServed());
}

private Suspect findSuspect(CaseData data, int id) {

    for (Suspect suspect : data.suspects) {
        if (suspect.id == id) {
            return suspect;
        }
    }

    return null;
}

public Suspect[] getServedPeople() {
    return served.toArray();
}

public int getLastServed() {

    Suspect last = served.getLast();

    if (last == null) {
        return -1;
    }

    return last.id;
}
}