package datadetectives.mission1;

import datadetectives.Suspect;

public class BadgeProcessor {

    public static void process(String[] badges, Suspect[] suspects) {
        for (int i = 0; i < badges.length; i++) {
            int num = Cryptography.binaryToInt(badges[i]);
            boolean found = false;

            for (int j = 0; j < suspects.length; j++) {
                if (num == suspects[j].badge) {
                    System.out.println(badges[i] + " -> " + num + " -> "
                            + suspects[j].name + " (id " + suspects[j].id + ")");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(badges[i] + " -> " + num + " -> FORGED");
            }
        }
    }
}
