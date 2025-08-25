/**
 * This is the main class that is represent the store that sell the jersey(football t-shirt)
 */

import java.util.Scanner;

public class Store {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // getting the player information
        System.out.print("Enter player name: ");
        String playerName = input.nextLine();

        System.out.print("Enter player number: ");
        int playerNumber = input.nextInt();
        input.nextLine();

        System.out.print("Enter player position: ");
        String playerPosition = input.nextLine();

        Player p1 = new Player(playerName, playerNumber, playerPosition);

        // getting the team information
        System.out.print("Enter team name: ");
        String teamName = input.nextLine();

        System.out.print("Enter team country: ");
        String teamCountry = input.nextLine();

        Team t1 = new Team(teamName, teamCountry);

        // getting information about the gersey
        System.out.print("Enter jersey size: ");
        String jerseySize = input.nextLine();

        System.out.print("Enter jersey price: ");
        double jerseyPrice = input.nextDouble();
        input.nextLine();

        Jersey j1 = new Jersey(jerseySize, jerseyPrice, p1);

        // getting information about the consumer
        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        System.out.print("Enter customer age: ");
        int customerAge = input.nextInt();

        Customer c1 = new Customer(customerName, customerAge);

        // Display the given data
        System.out.println("\n=== Football Store ===");
        t1.displayTeam();
        j1.displayJersey();
        c1.displayCustomer();

        input.close();
    }
}
