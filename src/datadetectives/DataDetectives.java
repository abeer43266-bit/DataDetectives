package datadetectives;

import datadetectives.mission1.CaseParser;
import datadetectives.mission4.SafeCrackingProcessor;
import datadetectives.mission2.CCTVProcessor;
import datadetectives.mission2.MapProcessor;
import java.util.Scanner;

public class DataDetectives {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the case file path: ");
        String filePath = input.nextLine().trim();

        try {
            CaseData data = new CaseParser().parseFile(filePath);
            CCTVProcessor cctvProcessor = new CCTVProcessor();
            int[][] triplet = cctvProcessor.convertToTriplet(data.cctv);
            cctvProcessor.printRoomsWithMotionAtSlot(triplet, data.crimeSlot);
            cctvProcessor.printMemorySaved(data.cctv, triplet);
            int[][] transposed = cctvProcessor.transposeTriplet(triplet);
            System.out.println("Transposed CCTV triplet:");
            for (int r = 0; r < transposed.length; r++) {
            System.out.println(transposed[r][0] + " "
            + transposed[r][1] + " " + transposed[r][2]);
            new MapProcessor().analyzeMap(
            data.mapRoomCount,
            data.mapEdges,
            data.crimeRoom,
            data.exitRoom,
            data.maxSteps);
}
            
            int clue4 = new SafeCrackingProcessor()
                    .processLocks(data.locks);

            System.out.println("CLUE 4 = " + clue4);
          
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}