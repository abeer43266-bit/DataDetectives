package datadetectives.mission2;

public class CCTVProcessor {

    
    public int[][] convertToTriplet(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("CCTV matrix cannot be null.");
        }

        int rows = matrix.length;
        int cols = rows == 0 ? 0 : matrix[0].length;
        int nonZeroCount = 0;

        for (int r = 0; r < rows; r++) {
            if (matrix[r] == null || matrix[r].length != cols) {
                throw new IllegalArgumentException(
                        "CCTV matrix must be rectangular.");
            }

            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] != 0) {
                    nonZeroCount++;
                }
            }
        }

        int[][] triplet = new int[nonZeroCount + 1][3];

        triplet[0][0] = rows;
        triplet[0][1] = cols;
        triplet[0][2] = nonZeroCount;

        int nextRow = 1;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] != 0) {
                    triplet[nextRow][0] = r;
                    triplet[nextRow][1] = c;
                    triplet[nextRow][2] = matrix[r][c];
                    nextRow++;
                }
            }
        }

        return triplet;
    }

   
    public int[][] transposeTriplet(int[][] triplet) {
        validateTriplet(triplet);

        int rows = triplet[0][0];
        int cols = triplet[0][1];
        int nonZeroCount = triplet[0][2];

        int[][] transposed = new int[nonZeroCount + 1][3];

        transposed[0][0] = cols;
        transposed[0][1] = rows;
        transposed[0][2] = nonZeroCount;

        int nextRow = 1;

       
        for (int c = 0; c < cols; c++) {
            for (int i = 1; i < triplet.length; i++) {
                if (triplet[i][1] == c) {
                    transposed[nextRow][0] = triplet[i][1];
                    transposed[nextRow][1] = triplet[i][0];
                    transposed[nextRow][2] = triplet[i][2];
                    nextRow++;
                }
            }
        }

        return transposed;
    }

    
    public int[] getMovementAtSlot(int[][] triplet, int slot) {
        validateTriplet(triplet);

        int numberOfSlots = triplet[0][0];
        int numberOfRooms = triplet[0][1];

        if (slot < 0 || slot >= numberOfSlots) {
            throw new IllegalArgumentException("Invalid slot: " + slot);
        }

        int[] movement = new int[numberOfRooms];

        for (int i = 1; i < triplet.length; i++) {
            int row = triplet[i][0];
            int col = triplet[i][1];
            int value = triplet[i][2];

            if (row == slot) {
                movement[col] = value;
            }
        }

        return movement;
    }

    public void printRoomsWithMotionAtSlot(int[][] triplet, int slot) {
        int[] movement = getMovementAtSlot(triplet, slot);
        boolean found = false;

        System.out.println("Rooms with motion at slot " + slot + ":");

        for (int room = 0; room < movement.length; room++) {
            if (movement[room] != 0) {
                System.out.println(
                        "Room " + room + ": " + movement[room]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms had motion.");
        }
    }

    public void printMemorySaved(int[][] matrix, int[][] triplet) {
        if (matrix == null) {
            throw new IllegalArgumentException("CCTV matrix cannot be null.");
        }

        validateTriplet(triplet);

        int denseIntegers = triplet[0][0] * triplet[0][1];
        int tripletIntegers = triplet.length * 3;
        int saved = denseIntegers - tripletIntegers;

        System.out.println("Dense grid memory: " + denseIntegers + " integers");
        System.out.println("Triplet memory: " + tripletIntegers + " integers");

        if (saved >= 0) {
            System.out.println("Memory saved: " + saved + " integers");
        } else {
            System.out.println(
                    "Triplet uses " + (-saved) + " extra integers.");
        }
    }

    private void validateTriplet(int[][] triplet) {
        if (triplet == null || triplet.length == 0
                || triplet[0] == null || triplet[0].length != 3) {
            throw new IllegalArgumentException("Invalid Triplet format.");
        }

        for (int i = 0; i < triplet.length; i++) {
            if (triplet[i] == null || triplet[i].length != 3) {
                throw new IllegalArgumentException("Invalid Triplet format.");
            }
        }
    }
}