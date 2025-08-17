package cycling;
import java.util.ArrayList;

/**
 * Represents a cycling team participating in races.
 * 
 * @authors Nitzan Lahav, Michael Porter 
 * @version 1.0
 */

public class Team{
    
    private String name;
    private String description;
    private int teamId;
    private static int teamIdCounter = 0;
    private ArrayList<Team> teamIds = new ArrayList<>();

/**
     * Constructs a Team object with the specified name and description.
     * 
     * @param name The name of the team.
     * @param description The description of the team.
     * @throws IllegalNameException If the name is illegal.
     * @throws InvalidNameException If the name is invalid.
     */
    public Team(String name, String description) throws IllegalNameException, InvalidNameException{ 
        this.name = name;
        this.description = description;
        this.teamId = ++teamIdCounter;
    }

    /**
     * Gets the name of the team.
     * 
     * @return The name of the team.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the ID of the team.
     * 
     * @return The ID of the team.
     */
    public int getTeamId(){
        return this.teamId;
    }

    /**
     * Gets the description of the team.
     * 
     * @return The description of the team.
     */

    public String getDescription() {
        return this.description;
    }

    /**
     * Gets an array containing the IDs of all teams.
     * 
     * @return An array of team IDs.
     */
    public int[] getTeams() {
        int[] ids = new int[teamIds.size()]; // Create an array to hold team IDs
        for (int i = 0; i < teamIds.size(); i++) {
            ids[i] = teamIds.get(i).getTeamId(); // Copy team IDs from list to array
        }
        return ids;
    }

    /**
     * Checks if a team with the given name exists in the list of teams.
     * 
     * @param name The name of the team to check.
     * @param teamsList The list of teams.
     * @return True if the team exists, otherwise false.
     */
    public static boolean teamNameExists(String name, ArrayList<Team> teamsList) {
        for (Team team : teamsList) {
            if (team.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a team with the given ID exists in the list of teams.
     * 
     * @param teamId The ID of the team to check.
     * @param teamsList The list of teams.
     * @return True if the team exists, otherwise false.
     */
    public static boolean teamExists(int teamId, ArrayList<Team> teamsList) {
        for (Team team : teamsList) {
            if (team.getTeamId() == teamId) {
                return true;
            }
        }
        return false;
    }

    /**
     * Resets the team ID counter to zero.
     */
    public static void teamIdCounterReset(){
        teamIdCounter = 0;
    }

    /**
     * Clears the list of team IDs.
     */
    public void clearTeamIds(){
        teamIds.clear();
    }
    
}