package datadetectives;

public class CaseData {
    
    public Suspect[] suspects;
    public String[] msgs;
    public String[] badges;
    public String[] statements = new String[0];

    public int shift;
    public int width;
    
    public int crimeRoom;
    public int crimeSlot;
    public int exitRoom;
    public int rangeLow;
    public int rangeHigh;
    public String[] locks;
    public int cctvSlots;
    public int cctvRooms;
    public int mapRoomCount;
    public int maxSteps = 4;
    public int[][] cctv;
    public int[][] mapEdges;
    public int gateCapacity;
    public String[] gateEvents = new String [0];
}
