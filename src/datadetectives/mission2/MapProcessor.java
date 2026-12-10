package datadetectives.mission2;

import datadetectives.mission4.ArrayStack;

public class MapProcessor {

    public void analyzeMap(int roomCount, int[][] edges,
            int startRoom, int exitRoom, int maxSteps) {

        int[][] graph = buildGraph(roomCount, edges);

        System.out.println("Room degrees:");
        for (int room = 0; room < roomCount; room++) {
            int degree = 0;
            for (int neighbor = 0; neighbor < roomCount; neighbor++) {
                degree += graph[room][neighbor];
            }
            System.out.println("Room " + room + ": " + degree);
        }

        int[] previous = new int[roomCount];
        int[] distance = breadthFirstSearch(graph, startRoom, previous);

        System.out.println("Distances from crime room " + startRoom + ":");
        for (int room = 0; room < roomCount; room++) {
            System.out.println("Room " + room + ": " + distance[room]);
        }

        System.out.println("Rooms within " + maxSteps + " steps:");
        for (int room = 0; room < roomCount; room++) {
            if (distance[room] >= 0 && distance[room] <= maxSteps) {
                System.out.println("Room " + room);
            }
        }

        printUnreachableRooms(graph, startRoom);
        printShortestPath(startRoom, exitRoom, previous, distance);
    }

    private int[][] buildGraph(int roomCount, int[][] edges) {
        int[][] graph = new int[roomCount][roomCount];

        for (int i = 0; i < edges.length; i++) {
            int room1 = edges[i][0];
            int room2 = edges[i][1];

            graph[room1][room2] = 1;
            graph[room2][room1] = 1;
        }

        return graph;
    }

   private int[] breadthFirstSearch(int[][] graph, int startRoom,
        int[] previous) {

    int[] distance = new int[graph.length];
    RoomQueue queue = new RoomQueue(graph.length);

    for (int i = 0; i < graph.length; i++) {
        distance[i] = -1;
        previous[i] = -1;
    }

    queue.enqueue(startRoom);
    distance[startRoom] = 0;

    while (!queue.isEmpty()) {
        int currentRoom = queue.dequeue();

        for (int neighbor = 0; neighbor < graph.length; neighbor++) {
            if (graph[currentRoom][neighbor] == 1
                    && distance[neighbor] == -1) {
                distance[neighbor] = distance[currentRoom] + 1;
                previous[neighbor] = currentRoom;
                queue.enqueue(neighbor);
            }
        }
    }

    return distance;
}

    private void printUnreachableRooms(int[][] graph, int startRoom) {
        boolean[] visited = new boolean[graph.length];
        ArrayStack stack = new ArrayStack();

        stack.push(startRoom);
        visited[startRoom] = true;

        while (!stack.isEmpty()) {
            int currentRoom = stack.pop();

            for (int neighbor = graph.length - 1; neighbor >= 0; neighbor--) {
                if (graph[currentRoom][neighbor] == 1 && !visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }

        System.out.println("Unreachable rooms:");
        boolean found = false;

        for (int room = 0; room < graph.length; room++) {
            if (!visited[room]) {
                System.out.println("Room " + room);
                found = true;
            }
        }

        if (!found) {
            System.out.println("None");
        }
    }

    private void printShortestPath(int startRoom, int exitRoom,
            int[] previous, int[] distance) {

        if (distance[exitRoom] == -1) {
            System.out.println("No path to exit room " + exitRoom);
            System.out.println("CLUE 2 = -1");
            return;
        }

        int[] path = new int[distance[exitRoom] + 1];
        int currentRoom = exitRoom;

        for (int i = path.length - 1; i >= 0; i--) {
            path[i] = currentRoom;
            currentRoom = previous[currentRoom];
        }

        System.out.print("Shortest path to exit: ");
        for (int i = 0; i < path.length; i++) {
            System.out.print(path[i]);
            if (i < path.length - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
        System.out.println("CLUE 2 = " + distance[exitRoom]);
    }
}