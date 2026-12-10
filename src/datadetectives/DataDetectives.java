package datadetectives;

import datadetectives.mission1.BadgeProcessor;
import datadetectives.mission1.MessageDecoder;
import datadetectives.mission1.Cryptography;
import datadetectives.mission6.ArchiveProcessor;
import datadetectives.mission6.ThreadedBST;
import datadetectives.mission1.CaseParser;
import datadetectives.mission4.SafeCrackingProcessor;
import datadetectives.mission2.CCTVProcessor;
import datadetectives.mission2.MapProcessor;
import datadetectives.mission5.GateProcessor;
import java.util.Scanner;
import datadetectives.mission3.Statement;
import datadetectives.mission3.StatementLinkedList;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.io.OutputStream;
import java.io.IOException;

public class DataDetectives {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the case file path: ");
        String filePath = input.nextLine().trim();

        PrintStream console = System.out;
        PrintStream report = null;

        try {
            report = createReport(filePath);

            CaseData data = new CaseParser().parseFile(filePath);

            System.out.println("\n--- Mission 1 ---");

            System.out.println("Suspects loaded: " + data.suspects.length);

            System.out.println("Badge numbers:");

            for (Suspect s : data.suspects) {
                System.out.println("ID: " + s.id
                        + " Decimal: " + s.badge
                        + " Binary: " + Cryptography.toBinary(s.badge, data.width)
                        + " Hex: " + Cryptography.toHex(s.badge));
            }

            System.out.println("\nBadge Log:");
            BadgeProcessor.process(data.badges, data.suspects);

            System.out.println("\nDecoded Messages:");
            String clue1 = MessageDecoder.process(data.msgs, data.shift);

            System.out.println("\n--- Mission 2 ---");

            CCTVProcessor cctvProcessor = new CCTVProcessor();
            int[][] triplet = cctvProcessor.convertToTriplet(data.cctv);

            System.out.println("Original CCTV triplet:");

            for (int r = 0; r < triplet.length; r++) {
                System.out.println(triplet[r][0] + " "
                        + triplet[r][1] + " " + triplet[r][2]);
            }

            cctvProcessor.printRoomsWithMotionAtSlot(triplet, data.crimeSlot);
            cctvProcessor.printMemorySaved(data.cctv, triplet);
            int[][] transposed = cctvProcessor.transposeTriplet(triplet);
            System.out.println("Transposed CCTV triplet:");

            for (int r = 0; r < transposed.length; r++) {
                System.out.println(transposed[r][0] + " "
                        + transposed[r][1] + " " + transposed[r][2]);
            }

            MapProcessor mapProcessor = new MapProcessor();

            int clue2 = mapProcessor.analyzeMap(
                    data.mapRoomCount,
                    data.mapEdges,
                    data.crimeRoom,
                    data.exitRoom,
                    data.maxSteps);

            System.out.println("\n--- Mission 3 ---");

            StatementLinkedList timeline = new StatementLinkedList();

            for (String line : data.statements) {

                String[] parts = line.split(";");

                int slot = Integer.parseInt(parts[0].trim());
                int id = Integer.parseInt(parts[1].trim());
                int room = Integer.parseInt(parts[2].trim());

                timeline.insertSorted(new Statement(slot, id, room));
            }

            System.out.println("Sorted Timeline:");
            timeline.printStatements();

            timeline.removeInvalidStatements(data.cctv);

            System.out.println("Clean Timeline:");
            timeline.printStatements();

            for (Suspect s : data.suspects) {
                timeline.insert(s);
            }

            System.out.println("Doubly Linked List Forward:");
            timeline.printForward();

            System.out.println("Doubly Linked List Backward:");
            timeline.printBackward();

            int clue3 = timeline.eliminateEverySixth();

            System.out.println("CLUE 3 = " + clue3);
            System.out.println("Reversed Doubly Linked List:");
            timeline.reverse();
            timeline.printForward();

            timeline.reverse();
            System.out.println("\n--- Mission 4 ---");

            int clue4 = new SafeCrackingProcessor()
                    .processLocks(data.locks);

            GateProcessor gateProcessor = new GateProcessor();
            gateProcessor.processGate(data);
            int clue5 = gateProcessor.getLastServed();

            System.out.println("\n--- Mission 6 ---");

            ArchiveProcessor archive = new ArchiveProcessor();

            archive.buildArchive(data);

            archive.setServedPeople(gateProcessor.getServedPeople());

            archive.removeNonEntrants(data);

            int clue6 = archive.getClue6(data.rangeLow, data.rangeHigh);

            System.out.println("CLUE 6 = " + clue6);

            ThreadedBST threaded = new ThreadedBST();

            threaded.convertToThreaded(archive.getTree());

            threaded.inorderWithoutStack();

            System.out.println("\n--- Solve the Case ---");

            int requiredClearance = Math.floorMod(clue4, 5) + 1;

            System.out.println("Required clearance: " + requiredClearance);

            Suspect[] candidates = new Suspect[data.suspects.length];

            Suspect[] enteredPeople = gateProcessor.getServedPeople();

            int candidateCount = 0;

            for (Suspect s : data.suspects) {

                boolean validBadge
                        = BadgeProcessor.hasValidBadge(s, data.badges);

                boolean validStatement
                        = timeline.hasValidStatement(s.id, data.crimeSlot,
                                mapProcessor.getRoomDistances(),
                                data.maxSteps);

                boolean entered = false;

                for (Suspect person : enteredPeople) {
                    if (person != null && person.id == s.id) {
                        entered = true;
                        break;
                    }
                }

                boolean inArchive
                        = archive.getTree().search(s.id) == s
                        && s.id >= data.rangeLow
                        && s.id <= data.rangeHigh;

                boolean validClearance
                        = s.clear == requiredClearance;

                boolean notInformant = s.id != clue3;

                if (validBadge && validStatement && entered
                        && inArchive && validClearance
                        && notInformant) {

                    candidates[candidateCount++] = s;
                }
            }

            if (candidateCount == 1) {

                Suspect culprit = candidates[0];

                System.out.println("CASE CLOSED");

                System.out.println("Culprit: " + culprit.name
                        + " (id " + culprit.id + ")");

                String passphrase = "I-" + clue1 + "-" + clue2
                        + "-" + clue3 + "-" + clue4
                        + "-" + clue5 + "-" + clue6;

                System.out.println("Passphrase: " + passphrase);

            } else {

                System.out.println("CASE UNSOLVED");

                System.out.println("Candidates: " + candidateCount);

                for (int i = 0; i < candidateCount; i++) {

                    System.out.println(candidates[i].name
                            + " (id " + candidates[i].id + ")");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();

        } finally {
            System.setOut(console);

            if (report != null) {
                report.close();
            }
        }
    }

    private static PrintStream createReport(String filePath)
            throws IOException {

        final PrintStream console = System.out;

        String reportName = "case_report_I.txt";

        final FileOutputStream file
                = new FileOutputStream(reportName);

        PrintStream output = new PrintStream(new OutputStream() {

            @Override
            public void write(int b) throws IOException {
                console.write(b);
                file.write(b);
            }

            @Override
            public void flush() throws IOException {
                console.flush();
                file.flush();
            }

            @Override
            public void close() throws IOException {
                file.close();
            }

        }, true);

        System.setOut(output);

        return output;
    }

}
