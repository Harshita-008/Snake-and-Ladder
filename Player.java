public class Player {
    private String id;
    private String name;
    private int position;
    private int consecutiveSix;

    public Player(String id, String name) {
        this.id = id;
        this.name = name;
        this.position = 0;
        this.consecutiveSix = 0;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int pos) {
        this.position = pos;
    }

    public void move(int steps) {
        this.position += steps;
    }

    public int getConsecutiveSix() {
        return consecutiveSix;
    }

    public void incrementSix() {
        consecutiveSix++;
    }

    public void resetSixCount() {
        consecutiveSix = 0;
    }

    public String getName() {
        return name;
    }
}