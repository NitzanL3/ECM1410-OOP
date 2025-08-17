package cycling;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;
import java.util.Iterator;


public class Stage {
    private String stageName;
    private String stageDescription;
    private int stageId;
    private static int stageIdCounter = 0;
    private double length;
    private StageType type;
    private StageState state;
    private List<IntermediateSprint> checkpoints;
    private ArrayList<Result> stageResults;

    /**
     * Retrieves the ID of the stage.
     * 
     * @return The ID of the stage.
     */
    public int getStageId(){
        return this.stageId;
    }

    /**
     * Retrieves the name of the stage.
     * 
     * @return The name of the stage.
     */
    public String getStageName(){
        return this.stageName;
    }

    /**
    * Retrieves the description of the stage.
    * 
    * @return The description of the stage.
    */
    public String getStageDescirption(){
        return this.stageDescription;
    }

    /**
     * Retrieves the length of the stage.
     * 
     * @return The length of the stage.
     */
    public double getStageLength(){
        return this.length;
    }

    /**
     * Retrieves the type of the stage.
     * 
     * @return The type of the stage.
     */
    public StageType getStageType(){
        return this.type;
    }

    /**
     * Retrieves the state of the stage.
     * 
     * @return The state of the stage.
     */
    public StageState getStageState(){
        return state;
    }

    /**
     * Sets the state of the stage.
     * 
     * @param state The state to set for the stage.
     */
    public void setStageState(StageState state){
        this.state = state;
    }

    /**
     * Sets the results of the stage.
     * 
     * @param stageResults The results to set for the stage.
     */
    public void setStageResults(ArrayList<Result> stageResults){
        this.stageResults=stageResults;
    }

    /**
     * Constructs a Stage object with the specified attributes.
     * 
     * @param stageName The name of the stage.
     * @param stageDescription The description of the stage.
     * @param length The length of the stage.
     * @param startTime The start time of the stage.
     * @param type The type of the stage.
     */
    public Stage(String stageName, String stageDescription, double length, LocalDateTime startTime, StageType type ) {
        this.state = StageState.PLANNED;
        this.length = length;
        this.stageName = stageName;
        this.stageDescription = stageDescription;
        this.stageId = ++stageIdCounter;
        this.type = type;
    } 
    
    /**
     * Finds a stage by its ID within the given list of races.
     * 
     * @param stageId The ID of the stage to find.
     * @param myRaces The list of races to search within.
     * @return The stage with the specified ID, or null if not found.
     */
    public static Stage findStageById(int stageId, ArrayList<Race> myRaces) {
        for (Race race : myRaces) {
            for (Stage stage : race.getStages()) {
                if (stage.getStageId() == stageId) {
                    return stage;
                }
            }
        }
        return null; // Return null if no stage with the specified ID is found
    }

    /**
     * Adds a checkpoint to the stage.
     * 
     * @param checkpoint The checkpoint to add.
     * @return The ID of the added checkpoint.
     */
    public int addCheckpoint(IntermediateSprint checkpoint) {
        if (checkpoints == null) {
            checkpoints = new ArrayList<>();
        }
        checkpoints.add(checkpoint);
        return checkpoint.getCheckpointId();
    }
    
    /**
     * Removes a checkpoint from the stage using its ID.
     * 
     * @param checkpointId The ID of the checkpoint to remove.
     * @throws IDNotRecognisedException If the specified checkpoint ID is not recognized.
     * @throws InvalidStageStateException If the stage state is invalid for performing this operation.
     */
    public void removeCheckpointById(int checkpointId) throws IDNotRecognisedException, InvalidStageStateException {
        Iterator<IntermediateSprint> iterator = checkpoints.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            IntermediateSprint checkpoint = iterator.next();
            if (checkpoint.getCheckpointId() == checkpointId) {
                iterator.remove();
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IDNotRecognisedException("Checkpoint ID not recognised: " + checkpointId);
        }
    }

    /**
     * Finds a stage by the checkpoint it contains.
     * 
     * @param checkpoint The checkpoint to search for.
     * @param raceList The list of races to search within.
     * @return The stage containing the specified checkpoint, or null if not found.
     */ 
    public static Stage findStageByCheckpoint(IntermediateSprint checkpoint, ArrayList<Race> raceList) {
        for (Race race : raceList) {
            for (Stage stage : race.getStages()) {
                if (stage.getCheckpoints().contains(checkpoint)) {
                    return stage;
                }
            }
        }
        return null; // Return null if no stage contains the checkpoint
    }

    /**
     * Retrieves all the checkpoints in the stage.
     * 
     * @return A list containing all the checkpoints in the stage.
     */
    public List<IntermediateSprint> getCheckpoints() {
        if (checkpoints == null) {
            return new ArrayList<>(); // Return an empty list if checkpoints is null
        }
        return checkpoints;
    }

    /**
     * Finds a checkpoint in the stage by its ID.
     * 
     * @param checkpointId The ID of the checkpoint to find.
     * @return The checkpoint with the specified ID, or null if not found.
     */
    public IntermediateSprint findCheckpoint(int checkpointId) {
        for (IntermediateSprint checkpoint : checkpoints) {
            if (checkpoint.getCheckpointId() == checkpointId) {
                return checkpoint;
            }
        }
        return null; // Return null if no checkpoint with the specified ID is found
    }

    /**
     * Retrieves the results of the stage.
     * 
     * @return The list of results for the stage.
     */
    public ArrayList<Result> getStageResults() {
        return this.stageResults;
    }

    /**
     * Removes a checkpoint from the stage.
     * 
     * @param checkpoint The checkpoint to remove.
     */
    public void removeCheckpoint(IntermediateSprint checkpoint) {
        checkpoints.remove(checkpoint);
    }

    /**
     * Clears all the checkpoints from the stage.
     */
    public void clearCheckpoints(){
        checkpoints.clear();
    }

    /**
     * Resets the stage ID counter.
     */
    public static void stageIdCounterReset(){
        stageIdCounter = 0;
    }

    /**
     * Checks if there are results for a rider in the stage.
     * 
     * @param riderId The ID of the rider.
     * @return True if there are results for the rider in the stage, otherwise false.
     */
    public boolean hasResultForRider(int riderId) {
        if(stageResults != null){
        for (Result result : stageResults){
        {
            if (result.getRiderId() == riderId) {
                return true;
            }
            
        }
        return false;
    }
        }
        return false;
    }

    /**
     * Clears all the stage results.
     */
    public void clearStageResults(){
        stageResults.clear();
    }

    /**
     * Adds a result to the stage.
     * 
     * @param result The result to add.
     */
    public void addStageResult(Result result) {
        if (stageResults == null) {
            stageResults = new ArrayList<>();
        }
        stageResults.add(result);
        setStageResults(stageResults);
        storeResultsForCheckpoints();
    }

    /**
     * Retrieves the result for a rider in the stage.
     * 
     * @param riderId The ID of the rider.
     * @return The result for the specified rider in the stage, or null if not found.
     */
    public Result getResultForRider(int riderId) {
        for (Result result : stageResults) {
            if (result.getRiderId() == riderId) {
                return result;
            }
        }
        return null; // Return null if no result found for the rider in this stage
    }

    /**
     * Retrieves the adjusted elapsed time for a rider in the stage.
     * 
     * @param riderId The ID of the rider.
     * @return The adjusted elapsed time for the specified rider in the stage, or null if not found.
     */
    public LocalTime getRiderAdjustedElapsedTime(int riderId) {
        // Get the results for this stage
        List<Result> results = getStageResults();
        // Initialize variables to track the previous rider's finishing time and the adjusted elapsed time
        LocalTime prevFinishingTime = null;
        LocalTime adjustedElapsedTime = null;
        // Iterate through the results
        for (Result result : results) {
            // Check if the result belongs to the specified rider
            if (result.getRiderId() == riderId) {
                // Get the finishing time of the current rider
                LocalTime finishingTime = result.getFinishingTime();
                // Calculate the adjusted elapsed time
                if (prevFinishingTime != null && !finishingTime.isAfter(prevFinishingTime.plusSeconds(1))) {
                    adjustedElapsedTime = prevFinishingTime;
                } else {
                    adjustedElapsedTime = finishingTime;
                }
                // Update the previous finishing time
                prevFinishingTime = finishingTime;
                // No need to continue iterating since we found the result for the rider
                break;
            }
        }
        return adjustedElapsedTime;
    }

    /**
     * Deletes the results of a rider in the stage.
     * 
     * @param riderId The ID of the rider whose results are to be deleted.
     * @throws IDNotRecognisedException If the specified rider ID is not recognized.
     */
    public void deleteRiderResultsInStage(int riderId) throws IDNotRecognisedException {
        // Remove the rider's results from the stage
        for (Result result : getStageResults()) {
            if (result.getRiderId() == riderId) {
                getStageResults().remove(result);
                return; // Exit the method once the result is removed
            }
        }
        // If no result is found for the rider, throw IDNotRecognisedException
        throw new IDNotRecognisedException("Result for rider ID " + riderId + " not found in stage " + stageId);
    }

    /**
     * Stores the results of the stage for each checkpoint.
     * 
     * <p>This method iterates through the checkpoints in the stage and updates the checkpoint results
     * with the corresponding results of the stage. It ensures that each checkpoint's results list is
     * initialized before updating the results.
     * </p>
     * 
     * @throws IllegalStateException If the list of checkpoints is null.
     */
    public void storeResultsForCheckpoints() {
        // Ensure that the list of checkpoints is not null
        if (getCheckpoints() == null) {
            throw new IllegalStateException("List of checkpoints is null.");
        }
        
        // Iterate through the checkpoints in the provided stage
        for (IntermediateSprint stageCheckpoint : getCheckpoints()) {
            // Find the corresponding checkpoint in this object's checkpoint list
            for (IntermediateSprint checkpoint : checkpoints) {
                // Check if the checkpoint IDs match
                if (checkpoint.getCheckpointId() == stageCheckpoint.getCheckpointId()) {
                    // Get the index of the current checkpoint
                    int checkpointIndex = getCheckpoints().indexOf(stageCheckpoint);
                    
                    // Ensure that the checkpoint's results list is initialized
                    if (checkpoint.getCheckpointResults() == null) {
                        checkpoint.setCheckpointResults(new ArrayList<>());
                    }
                    
                    // Iterate through the stage results and update checkpoint results
                    for (Result result : getStageResults()) {
                        // Get the checkpoint time for the current result
                        LocalTime checkpointTime = result.getCheckpointTime(checkpointIndex + 1);
                        
                        // Create a new Result with the updated checkpoint time
                        Result updatedResult = new Result(result.getRiderId(), checkpointTime);
                        
                        // Check if the rider's result already exists in checkpoint results
                        boolean exists = false;
                        for (Result existingResult : checkpoint.getCheckpointResults()) {
                            if (existingResult.getRiderId() == updatedResult.getRiderId()) {
                                exists = true;
                                break;
                            }
                        }
                        
                        // Add the updated result to checkpoint results if it doesn't exist
                        if (!exists) {
                            checkpoint.updateCheckpointResults(updatedResult);
                        }
                    }
                    // Break after updating the results for the current checkpoint
                    break;
                }
            }
        }
    }
}