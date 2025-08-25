/**
 * this is the class about team information
 */
public class Team {
    private String teamName;
    private String country;

    public Team(String teamName, String country) {
        this.teamName = teamName;
        this.country = country;
    }

    public void displayTeam() {
        System.out.println("Team: " + teamName + " | Country: " + country);
    }
}
