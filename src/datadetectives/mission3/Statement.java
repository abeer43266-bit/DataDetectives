package datadetectives.mission3;

public class Statement {

    private int slot;
    private int id;
    private int room;

    public Statement(int slot, int id, int room) {
        this.slot = slot;
        this.id = id;
        this.room = room;
    }

    public int getSlot() {
        return slot;
    }

    public int getId() {
        return id;
    }

    public int getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Slot: " + slot + ", ID: " + id + ", Room: " + room;
    }
}
