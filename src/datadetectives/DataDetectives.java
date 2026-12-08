package datadetectives;

import datadetectives.mission1.CaseParser;
import datadetectives.mission4.SafeCrackingProcessor;
import java.util.Scanner;

public class DataDetectives {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the case file path: ");
        String filePath = input.nextLine().trim();

        try {
            CaseData data = new CaseParser().parseFile(filePath);

            int clue4 = new SafeCrackingProcessor()
                    .processLocks(data.locks);

            System.out.println("CLUE 4 = " + clue4);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}