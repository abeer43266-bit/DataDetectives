package datadetectives.mission1;

import datadetectives.CaseData;
import datadetectives.Suspect;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CaseParser {

    public static String[] readFile(String fileName) throws FileNotFoundException {
        Scanner input = new Scanner(new File(fileName));
        StringBuilder content = new StringBuilder();

        while (input.hasNextLine()) {
            content.append(input.nextLine()).append("\n");
        }

        input.close();

        return content.toString().split("\n");
    }

    public static CaseData parseFile(String fileName) throws FileNotFoundException {

        CaseData data = new CaseData();

        data.suspects = new Suspect[0];
        data.msgs = new String[0];
        data.badges = new String[0];

        data.shift = 8;
        data.width = 14;

        String[] lines = readFile(fileName);
        String section = "";

        for (int i = 0; i < lines.length; i++) {

            String line = lines[i].trim();

            if (line.length() == 0) {
                continue;
            }

            if (line.startsWith("[") && line.endsWith("]")) {
                section = line;
                continue;
            }

            if (section.equals("[CASE]")) {

                String[] parts = line.split("=");

                if (parts.length == 2) {
                    String key = parts[0].trim();
                    int value = Integer.parseInt(parts[1].trim());

                    if (key.equals("crimeRoom")) {
                        data.crimeRoom = value;
                    } else if (key.equals("crimeSlot")) {
                        data.crimeSlot = value;
                    } else if (key.equals("exitRoom")) {
                        data.exitRoom = value;
                    } else if (key.equals("rangeLow")) {
                        data.rangeLow = value;
                    } else if (key.equals("rangeHigh")) {
                        data.rangeHigh = value;
                    }
                }
            } else if (section.equals("[SUSPECTS]")) {

                String[] parts = line.split(";");

                if (parts.length == 5) {
                    Suspect s = new Suspect(
                            Integer.parseInt(parts[0].trim()),
                            parts[1].trim(),
                            Integer.parseInt(parts[2].trim()),
                            Integer.parseInt(parts[3].trim()),
                            Integer.parseInt(parts[4].trim())
                    );

                    Suspect[] temp = new Suspect[data.suspects.length + 1];

                    for (int j = 0; j < data.suspects.length; j++) {
                        temp[j] = data.suspects[j];
                    }

                    temp[temp.length - 1] = s;
                    data.suspects = temp;
                }
            } else if (section.equals("[MESSAGES]")) {

                String[] temp = new String[data.msgs.length + 1];

                for (int j = 0; j < data.msgs.length; j++) {
                    temp[j] = data.msgs[j];
                }

                temp[temp.length - 1] = line;
                data.msgs = temp;
            } else if (section.equals("[BADGE_LOG]")) {

                String[] temp = new String[data.badges.length + 1];

                for (int j = 0; j < data.badges.length; j++) {
                    temp[j] = data.badges[j];
                }

                temp[temp.length - 1] = line;
                data.badges = temp;
            }
        }

        return data;
    }
}
