/**
 * this is the class about jersey information
 */
public class Jersey {
    private String size;
    private double price;
    private Player player;

    public Jersey(String size, double price, Player player) {
        this.size = size;
        this.price = price;
        this.player = player;
    }

    public void displayJersey() {
        System.out.println("Jersey size: " + size + " | Price: $" + price);
        player.displayInfo();
    }
}
