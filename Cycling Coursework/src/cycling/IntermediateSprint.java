package cycling;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * The IntermediateSprint class represents an intermediate sprint checkpoint in a cycling race.
 * It provides methods to manage checkpoint data and calculate sprint points for riders.
 * 
 * @authors Nitzan Lahav, Michael Porter
 */
public class IntermediateSprint {
    private double location;
    private CheckpointType type;
    private static int checkpointIdCounter = 0;
    private int checkpointId;
    private ArrayList<Result> checkpointResults; 

    /**
     * Constructs a new IntermediateSprint object with the specified location and type.
     * 
     * @param location The location of the intermediate sprint checkpoint.
     * @param type The type of the intermediate sprint checkpoint.
     */
    public IntermediateSprint(double location, CheckpointType type) {
        this.location = location;
        this.type = type;
        this.checkpointId = checkpointIdCounter++;
    }

    /**
     * Gets the location of the intermediate sprint checkpoint.
     * 
     * @return The location of the intermediate sprint checkpoint.
     */
    public double getLocation() {
        return this.location;
    }

    /**
     * Gets the type of the intermediate sprint checkpoint.
     * 
     * @return The type of the intermediate sprint checkpoint.
     */
    public CheckpointType getType() {
        return this.type;
    }

    /**
     * Sets the checkpoint results for the intermediate sprint.
     * 
     * @param results The list of checkpoint results to set.
     */
    public void setCheckpointResults(ArrayList<Result> results) {
        this.checkpointResults = results;
    }

    /**
     * Gets the ID of the intermediate sprint checkpoint.
     * 
     * @return The ID of the intermediate sprint checkpoint.
     */
    public int getCheckpointId() {
        return this.checkpointId;
    }

    /**
     * Resets the checkpoint ID counter to zero.
     */
    public static void checkpointIdCounterReset() {
        checkpointIdCounter = 0;
    }

    /**
     * Updates the checkpoint results with a new result.
     * 
     * @param result The result to add to the checkpoint results.
     */
    public void updateCheckpointResults(Result result) {
        checkpointResults.add(result);
    }

    /**
     * Gets the checkpoint results for the intermediate sprint.
     * 
     * @return The list of checkpoint results for the intermediate sprint.
     */
    public ArrayList<Result> getCheckpointResults() {
        return this.checkpointResults;
    }

    /**
     * Calculates the sprint points earned by riders based on their rankings in the stage.
     * 
     * @param riderRankInStage The ranking of riders in the stage.
     * @return An array containing the sprint points earned by each rider.
     */
    public int[] getSprintPoints(int[] riderRankInStage) {
        // Create an array to hold sprint points for each rider
        int[] sprintPoints = new int[riderRankInStage.length];
        
        // Sort the checkpoint results based on checkpoint time
        List<Result> sortedResults = getCheckpointResults();
        sortedResults.sort(Comparator.comparing(Result::getCheckpointTime));
        
        // Assign points based on the ranking of the riders and their checkpoint times
        int points = riderRankInStage.length;
        for (Result result : sortedResults) {
            int riderId = result.getRiderId();
            int position = findPosition(riderRankInStage, riderId);
            if (position != -1) {
                sprintPoints[position] = points--;
            }
        }
        
        // Assign -1 points to riders not found in checkpoint results
        for (int i = 0; i < sprintPoints.length; i++) {
            if (sprintPoints[i] == 0) {
                sprintPoints[i] = -1;
            }
        }
        
        return sprintPoints;
    }

    /**
     * Finds the position of a rider in the stage ranking.
     * 
     * @param riderRankInStage The ranking of riders in the stage.
     * @param riderId The ID of the rider to find.
     * @return The position of the rider in the stage ranking, or -1 if not found.
     */ 
    public static int findPosition(int[] riderRankInStage, int riderId) {
    for (int i = 0; i < riderRankInStage.length; i++) {
        if (riderRankInStage[i] == riderId) {
            return i;
            }
        }
        return -1; // If rider's rank not found
    }

    /**
     * Deletes the results of a rider in the checkpoint.
     * 
     * @param riderId The ID of the rider whose results are to be deleted.
     */
    public void deleteRiderResultsInCheckpoint(int riderId) {
        for (Result result : getCheckpointResults()) {
            // Check if the rider ID of the current result matches the specified riderId
            if (result.getRiderId() == riderId) {
                // Remove the result if it matches the riderId
                getCheckpointResults().remove(result);
                     break;
            }
        }
    }
    
    /**
     * Clears all checkpoint results.
     */
    public void clearCheckpointResults(){
        checkpointResults.clear();
    }
}

    
