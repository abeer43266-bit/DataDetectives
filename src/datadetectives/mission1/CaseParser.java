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
        data.locks = new String[0];
        data.cctv = new int[0][0];
        data.mapEdges = new int[0][2];
        data.maxSteps = 4;

       boolean cctvHeaderRead = false;
       int cctvRow = 0;
       boolean mapHeaderRead = false;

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
                 } else if (section.equals("[CCTV]")) {
    String[] parts = line.trim().split("\\s+");

    if (!cctvHeaderRead) {
        data.cctvSlots = Integer.parseInt(parts[0]);
        data.cctvRooms = Integer.parseInt(parts[1]);
        data.cctv = new int[data.cctvSlots][data.cctvRooms];
        cctvHeaderRead = true;
    } else {
        for (int c = 0; c < data.cctvRooms; c++) {
            data.cctv[cctvRow][c] = Integer.parseInt(parts[c]);
        }
        cctvRow++;
    }

} else if (section.equals("[MAP]")) {
    if (!mapHeaderRead) {
        data.mapRoomCount = Integer.parseInt(line);
        mapHeaderRead = true;
    } else {
        String[] parts = line.trim().split("\\s+");
        int[][] temp = new int[data.mapEdges.length + 1][2];

        for (int edgeIndex = 0; edgeIndex < data.mapEdges.length; edgeIndex++) {
            temp[edgeIndex][0] = data.mapEdges[edgeIndex][0];
            temp[edgeIndex][1] = data.mapEdges[edgeIndex][1];
        }

    temp[temp.length - 1][0] = Integer.parseInt(parts[0]);
    temp[temp.length - 1][1] = Integer.parseInt(parts[1]);
        data.mapEdges = temp;
    }

} else if (section.equals("[LOCKS]")) { 
            String[] temp = new String[data.locks.length + 1];

            for (int j = 0; j < data.locks.length; j++) {
                temp[j] = data.locks[j];
            }

            temp[temp.length - 1] = line;
            data.locks = temp;
         
        } else if (section.equals("[GATE]")) {

           data.gateCapacity= 4;
    String[] temp = new String[data.gateEvents.length + 1];

    for (int j = 0; j < data.gateEvents.length; j++) {
        temp[j] = data.gateEvents[j];
    }

    temp[temp.length - 1] = line;
    data.gateEvents = temp;

}
    else if (section.equals("[STATEMENTS]")) {

      String[] temp = new String[data.statements.length + 1];

      for (int j = 0; j < data.statements.length; j++) {
           temp[j] = data.statements[j];
    }

    temp[temp.length - 1] = line;
    data.statements = temp;
}
}

return data;
    }
}
}
}

        return data;
    }
}
