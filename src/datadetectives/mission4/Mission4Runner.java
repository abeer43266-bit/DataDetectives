package datadetectives.mission4;

import datadetectives.CaseData;
import datadetectives.mission1.CaseParser;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Mission4Runner {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the case file path: ");
        String filePath = input.nextLine().trim();

        try {
            CaseData data = CaseParser.parseFile(filePath);
            SafeCrackingProcessor processor = new SafeCrackingProcessor();
            processor.processLocks(data.locks);
        } catch (FileNotFoundException ex) {
            System.out.println("Case file not found: " + filePath);
        }
    }
}