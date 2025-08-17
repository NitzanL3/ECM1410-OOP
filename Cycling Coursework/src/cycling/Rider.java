package cycling;

import java.util.ArrayList;

/**
 * Represents a rider participating in cycling events.
 * 
 * @authors Nitzan Lahav, Michael Porter
 * @version 1.0
 */

public class Rider {
    private int teamID;
    private String name;
    private int yearOfBirth;
    private int riderID;
    public static int ridersIdCounter = 0;

    /**
     * Constructs a new Rider object with the specified attributes.
     * 
     * @param teamID The ID of the team to which the rider belongs.
     * @param name The name of the rider.
     * @param yearOfBirth The year of birth of the rider.
     * @param ridersList The list of all riders.
     * @throws IDNotRecognisedException If the provided team ID is not recognized.
     * @throws IllegalArgumentException If the name is null or empty.
     */

    public Rider(int teamID, String name, int yearOfBirth, ArrayList<Rider> ridersList) throws IDNotRecognisedException, IllegalArgumentException {
        // Assigning unique rider ID
        this.teamID = teamID;
        this.name = name;
        this.yearOfBirth = yearOfBirth;
        this.riderID = ++ridersIdCounter; // Increment the counter and assign to riderID
    }

    /**
     * Gets the name of the rider.
     * 
     * @return The name of the rider.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the team ID to which the rider belongs.
     * 
     * @return The team ID of the rider.
     */
    public int getTeamId(){
        return this.teamID;
    }

    /**
     * Gets the year of birth of the rider.
     * 
     * @return The year of birth of the rider.
     */
    public int getYearOfBirth() {
        return this.yearOfBirth;
    }

    /**
     * Gets the unique ID of the rider.
     * 
     * @return The rider ID.
     */
    public int getRiderID() {
        return this.riderID;
    }

    /**
     * Finds a rider by their unique ID from the list of riders.
     * 
     * @param id The ID of the rider to find.
     * @param ridersList The list of riders.
     * @return The Rider object if found, otherwise null.
     */
    public static Rider findRiderById(int id, ArrayList<Rider> ridersList) {
        for (Rider rider : ridersList) {
            if (rider.getRiderID() == id) {
                return rider;
            }
        }
        return null; // Return null if rider with specified ID is not found
    }

    /**
     * Gets the list of rider IDs for a given team.
     * 
     * @param teamId The ID of the team.
     * @param ridersList The list of all riders.
     * @param teamsList The list of all teams.
     * @return An array containing the IDs of riders belonging to the specified team.
     * @throws IDNotRecognisedException If the team ID is not recognized.
     */
    public static int[] getTeamRiders(int teamId, ArrayList<Rider> ridersList, ArrayList<Team> teamsList) throws IDNotRecognisedException {
    // Check if the team ID is recognized
    boolean teamExists = false;
    for (Team team : teamsList) {
        if (team.getTeamId() == teamId) {
            teamExists = true;
            break;
        }
    }
    if (!teamExists) {
        throw new IDNotRecognisedException("Team ID not recognized.");
    }
    
    // List to store rider IDs of the specified team
    ArrayList<Integer> teamRiders = new ArrayList<>();
    
    // Iterate over the list of riders
    for (Rider rider : ridersList) {
        // If rider belongs to the specified team, add its ID to the list
        if (rider.getTeamId() == teamId) {
            teamRiders.add(rider.getRiderID());
        }
    }
    
    // Convert the list of rider IDs to an array
    int[] result = new int[teamRiders.size()];
    for (int i = 0; i < teamRiders.size(); i++) {
        result[i] = teamRiders.get(i);
    }
    
    return result;
}

/**
 * Resets the rider ID counter to zero.
 */
public static void riderIdCounterReset(){
    ridersIdCounter = 0;
}

}