package cycling;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

/**
 * The Race class represents a cycling race and provides methods to manage races.
 * 
 * @authors Michael Porter, Nitzan Lahav
 * @version 1.0
 */
public class Race {
    
    private ArrayList<Stage> stages;
    private String name;
    private String description;
    private int raceId;
    private int numberOfStages;
    private double totalLength;
    private static int raceIdCounter = 0;

    /**
     * Constructs a new Race object with the specified name and description.
     * 
     * @param name The name of the race.
     * @param description The description of the race.
     */
    public Race(String name, String description) {
        this.raceId = ++raceIdCounter;
        this.name = name;
        this.description = description;
        this.stages = new ArrayList<>();
    }

    /**
     * Gets the number of stages in the race.
     * 
     * @return The number of stages in the race.
     */
    public int getNumberOfStages(){
        return this.numberOfStages;
    }

    /**
     * Gets the name of the race.
     * 
     * @return The name of the race.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the ID of the race.
     * 
     * @return The ID of the race.
     */
    public int getRaceId(){
        return this.raceId;
    }

    /**
     * Gets the description of the race.
     * 
     * @return The description of the race.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Gets the total length of the race.
     * 
     * @return The total length of the race.
     */
    public double getTotalLength(){
        return this.totalLength;
    }

    /**
     * Gets the list of stages in the race.
     * 
     * @return The list of stages in the race.
     */
    public ArrayList<Stage> getStages() {
        return this.stages;
    }

    /**
    * Adds a stage to the list of stages in the race.
    * 
    * @param stage The stage to be added.
    */
    public void addStage(Stage stage) {
        if (stages == null) {
            stages = new ArrayList<>();
        }
        stages.add(stage);
    }

    /**
    * Updates the total length of the race by adding the length of the new stage added.
    * 
    * @param stageLength The length of the stage added.
    */
    public void updateTotalLength(double stageLength) {
        totalLength += stageLength;
    }

    /**
    * Increments the number of stages when a new stage is added.
    */
    public void incrementNumberOfStages() {
        numberOfStages++;
    }
   
    /**
    * Finds a race by its ID.
    * 
    * @param raceId The ID of the race.
     * @param raceList The list of races to search within.
    * @return The race if found, or null if not found.
    */
    public static Race findRaceById(int raceId, ArrayList<Race> raceList) {
        // Iterate through the list of races
        for (Race race : raceList) {
            // If the race ID matches, return the race
            if (race.getRaceId() == raceId) {
                return race;
            }
        }
        // If race with the given ID is not found, return null
        return null;
    }

    /**
     * Finds a race by its name.
    * 
    * @param name The name of the race.
    * @param raceList The list of races to search within.
    * @return The race if found, or null if not found.
    */
    public static Race findRaceByName(String name, ArrayList<Race> raceList) {
        // Iterate through the list of races
        for (Race race : raceList) {
            // If the race ID matches, return the race
            if (race.getName() == name) {
                return race;
            }
        }
        // If race with the given ID is not found, return null
        return null;
    }

    /**
    * Returns the details of a race as a formatted string.
    * 
    * @param raceId The ID of the race.
    * @param raceList The list of races to search within.
    * @return The details of the race as a formatted string.
    * @throws IDNotRecognisedException If the race with the specified ID is not found.
    */
    public static String viewRaceDetails(int raceId, ArrayList<Race> raceList) throws IDNotRecognisedException {
        Race race = findRaceById(raceId, raceList);
        if (race == null) {
            throw new IDNotRecognisedException("Race ID not recognized: " + raceId);
        }
        StringBuilder details = new StringBuilder();
        details.append("Race ID: ").append(race.getRaceId()).append("\n");
        details.append("Name: ").append(race.getName()).append("\n");
        details.append("Description: ").append(race.getDescription()).append("\n");
        details.append("Number of Stages: ").append(race.getNumberOfStages()).append("\n");
        details.append("Total Length: ").append(race.getTotalLength()).append(" km\n");
        return details.toString();
    }

    /**
    * Checks if a race with the given name exists in the list of races.
    * 
    * @param name The name of the race.
    * @param raceList The list of races to search within.
    * @return True if a race with the given name exists, false otherwise.
    */
    public static boolean raceNameExists(String name, ArrayList<Race> raceList) {
        for (Race race : raceList) {
            if (race.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
    * Removes a stage from the race by its ID.
    * 
    * @param stageId The ID of the stage to be removed.
    * @throws IDNotRecognisedException If the stage with the specified ID is not found in the race.
    */
    public void removeStageById(int stageId) throws IDNotRecognisedException {
        Iterator<Stage> iterator = stages.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            Stage stage = iterator.next();
            if (stage.getStageId() == stageId) {
                iterator.remove();
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IDNotRecognisedException("Stage ID not recognized in the race: " + stageId);
        }
    }

    /**
     * Retrieves the IDs of all stages associated with the race.
    * 
    * @return An array containing the IDs of all stages.
    * @throws IDNotRecognisedException If there is an issue retrieving the stage IDs.
    */
    public int[] getStageIds() throws IDNotRecognisedException {
       // Get the list of stages associated with the race
       List<Stage> stages = getStages();
       // Convert the list of stage IDs to an array
       int[] stageIds = new int[stages.size()];
        for (int i = 0; i < stages.size(); i++) {
            stageIds[i] = stages.get(i).getStageId();
        }
        return stageIds;
    }

    /**
    * Removes the specified stage from the list of stages in the MiniCyclingPortal.
    * 
    * @param stage The stage to be removed.
    */
    public void removeStage(Stage stage) {
        stages.remove(stage);
    }

    /**
    * Resets the race ID counter to zero. This is useful for resetting the counter 
    * when managing race IDs.
    */
    public static void raceIdCounterReset(){
        raceIdCounter = 0;
    }

    /**
    * Clears all stages from the MiniCyclingPortal. This operation effectively removes 
    * all stages associated with the portal.
    */
    public void clearStages(){
        stages.clear();
    }
    
    /**
    * Checks whether a specific race contains a stage with the given name.
    * 
    * @param stageName The name of the stage to search for.
    * @param racelist The list of races to search within.
    * @return {@code true} if any stage in the race has the specified name, {@code false} otherwise.
    * @throws IDNotRecognisedException If the provided race is null.
    */
    public boolean hasStageName(String stageName, ArrayList<Race> racelist) throws IDNotRecognisedException {
        // Check if any stage in the race has the given stageName
        for (Stage stage : getStages()) {
            if (stage.getStageName().equals(stageName)) {
                return true;
            }
        }
        
        return false;
    }
} 

