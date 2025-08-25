/**
 * this is the class about player information
 */
public class Player {
    private String name;
    private int number;
    private String position;

    public Player(String name, int number, String position) {
        this.name = name;
        this.number = number;
        this.position = position;
    }

    public void displayInfo() {
        System.out.println("Player: " + name + " | Number: " + number + " | Position: " + position);
    }
}
