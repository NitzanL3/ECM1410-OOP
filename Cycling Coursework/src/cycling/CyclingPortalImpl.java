package cycling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

/**
 * CyclingPortalImpl is a compiling implementor
 * of the CyclingPortal interface.
 * 
 * @authors Michael Porter, Nitzan Lahav
 * @version 1.0
 *
 */
public class CyclingPortalImpl implements CyclingPortal{
    
    private ArrayList<Race> myRaces = new ArrayList<>();
    private ArrayList<Team> myTeams = new ArrayList<>();
    private ArrayList<Rider> myRiders = new ArrayList<>();
    
    @Override
    public int[] getRaceIds() {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        int[] raceIds = new int[myRaces.size()]; 
        // Populate the array with race IDs
        for (int i = 0; i < myRaces.size(); i++) {
            raceIds[i] = myRaces.get(i).getRaceId();
        }
        assert raceIds.length == myRaces.size() : "The size of raceIds must match the size of myRaces.";
        return raceIds;
    }

    @Override
    public int createRace(String name, String description) throws IllegalNameException, InvalidNameException {
        assert name != null && !name.isEmpty() && name.length() <= 30 && !name.contains(" ") : "Invalid race name.";
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        assert !Race.raceNameExists(name, myRaces) : "Race name already exists.";
        // Check if the name is valid
        if (name == null || name.isEmpty() || name.length() > 30 || name.contains(" ")) {
            throw new InvalidNameException("Invalid race name");
        }
        // Check if the name already exists in the platform
        if (Race.raceNameExists(name, myRaces)) {
            throw new IllegalNameException("Race name already exists");
        }
        // Create a new race instance with the generated raceId
        Race race = new Race(name, description);
        // Add the new race to the platform
        myRaces.add(race);
        // Return the unique ID of the created race
        return race.getRaceId();
    }

    @Override
    public String viewRaceDetails(int raceId) throws IDNotRecognisedException {
        return Race.viewRaceDetails(raceId, myRaces);
    }

    @Override
    public void removeRaceById(int raceId) throws IDNotRecognisedException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        Race raceToRemove = Race.findRaceById(raceId, myRaces);
        if (raceToRemove == null) {
            throw new IDNotRecognisedException("Race ID not recognized: " + raceId);
        }
        // Remove the race
        myRaces.remove(raceToRemove);
    }

    @Override
    public int getNumberOfStages(int raceId) throws IDNotRecognisedException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        // Find the race with the given raceId
        Race race = Race.findRaceById(raceId, myRaces);
        if (race == null) {
            throw new IDNotRecognisedException("Race ID not recognised: " + raceId);
        }
        // Get the number of stages associated with the race
        return race.getNumberOfStages();
    }

    @Override
    public int addStageToRace(int raceId, String stageName, String description, double length, LocalDateTime startTime, StageType type)
        throws IDNotRecognisedException, IllegalNameException, InvalidNameException, InvalidLengthException {
    // Find the race by its ID
    Race race = Race.findRaceById(raceId, myRaces);
    // If race is not found, throw IDNotRecognisedException
    if (race == null) {
        throw new IDNotRecognisedException("Race ID not recognised: " + raceId);
    }
    // Check if the provided stage name is valid
    if (stageName == null || stageName.trim().isEmpty() || stageName.length() > 30 || stageName.contains(" ")) {
        throw new InvalidNameException("Invalid stage name: " + stageName);
    }
    // Check if the stage name already exists in the platform
    if (race.hasStageName(stageName, myRaces)) {
        throw new IllegalNameException("Stage name already exists: " + stageName);
    }
    // Check if the length of the stage is at least 5km
    if (length < 5) {
        throw new InvalidLengthException("Stage length must be at least 5km.");
    }
    // Create a new stage
    Stage newStage = new Stage(stageName, description, length, startTime, type);
    // Add the new stage to the race
    race.addStage(newStage);
    // Update the total length of the race
    race.updateTotalLength(length);
    // Update the number of stages in the race
    race.incrementNumberOfStages();
    // Return the unique ID of the added stage
    return newStage.getStageId();
    }

    @Override
    public int[] getRaceStages(int raceId) throws IDNotRecognisedException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        Race race = Race.findRaceById(raceId, myRaces);
        assert race != null : "Race ID not recognized: " + raceId;
    
        int[] stageIds = race.getStageIds();
        assert stageIds != null : "The list of stage IDs must not be null.";
    
        return stageIds;
    }

    @Override
    public double getStageLength(int stageId) throws IDNotRecognisedException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        Stage stage = Stage.findStageById(stageId, myRaces);
        assert stage != null : "Stage ID not recognised: " + stageId;
    
        double stageLength = stage.getStageLength();
        assert stageLength >= 0 : "Stage length must be non-negative.";
    
        return stageLength;
    }   

    @Override
    public void removeStageById(int stageId) throws IDNotRecognisedException {
        // Find the stage with the given stageId
        Stage stageToRemove = null;
        Race raceToRemoveFrom = null;
        for (Race race : myRaces) {
            for (Stage stage : race.getStages()) {
                if (stage.getStageId() == stageId) {
                    stageToRemove = stage;
                    raceToRemoveFrom = race;
                    break;
                }
            }
        }
        if (stageToRemove == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Remove the stage and its related data
        raceToRemoveFrom.removeStage(stageToRemove);
    } 

    @Override
    public int addCategorizedClimbToStage(int stageId, Double location, CheckpointType type, Double averageGradient, Double length) throws IDNotRecognisedException, InvalidLocationException, InvalidStageStateException, InvalidStageTypeException {
        // Find the stage with the given stageId
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Check if the stage is in a valid state to add a checkpoint
        if (stage.getStageState() == StageState.WAITING_FOR_RESULTS) {
            throw new InvalidStageStateException("The stage is in 'waiting for results' state.");
        }
        // Check if the stage type allows adding a checkpoint
        if (stage.getStageType() == StageType.TT) {
            throw new InvalidStageTypeException("Time-trial stages cannot contain any checkpoint.");
        }
        // Check if the location is within the stage length
        if (location < 0 || location > stage.getStageLength()) {
            throw new InvalidLocationException("The location is out of bounds of the stage length.");
        }
        // Create the climb checkpoint
        IntermediateSprint checkpoint = new CategorizedClimb(location, type, averageGradient, length);
        // Add the checkpoint to the stage
        return stage.addCheckpoint(checkpoint);
    }

    @Override
    public int addIntermediateSprintToStage(int stageId, double location) throws IDNotRecognisedException,
        InvalidLocationException, InvalidStageStateException, InvalidStageTypeException {
        // Find the stage with the given stageId
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Check if the stage is in a valid state to add a checkpoint
        if (stage.getStageState() == StageState.WAITING_FOR_RESULTS) {
            throw new InvalidStageStateException("The stage is in 'waiting for results' state.");
        }
        // Check if the stage type allows adding a checkpoint
        if (stage.getStageType() == StageType.TT) {
            throw new InvalidStageTypeException("Time-trial stages cannot contain any checkpoint.");
        }
        // Check if the location is within the stage length
        if (location < 0 || location > stage.getStageLength()) {
            throw new InvalidLocationException("The location is out of bounds of the stage length.");
        }
        // Create the intermediate sprint checkpoint
        IntermediateSprint checkpoint = new IntermediateSprint(location, CheckpointType.SPRINT);
        // Add the checkpoint to the stage
        return stage.addCheckpoint(checkpoint);
    }
    
    @Override
    public void removeCheckpoint(int checkpointId) throws IDNotRecognisedException, InvalidStageStateException {
        IntermediateSprint checkpoint = null;
        // Iterate through races and stages to find the checkpoint
        outerloop:
        for (Race race : myRaces) {
            for (Stage stage : race.getStages()) {
                for (IntermediateSprint cp : stage.getCheckpoints()) {
                    if (cp.getCheckpointId() == checkpointId) {
                        checkpoint = cp;
                        break outerloop; // Break out of all loops once checkpoint is found
                    }
                }
            }
        }
        // Check if the checkpoint exists
        if (checkpoint == null) {
            throw new IDNotRecognisedException("Checkpoint ID not recognised: " + checkpointId);
        }
        // Check if the associated stage is not in "waiting for results" state
        Stage stage = Stage.findStageByCheckpoint(checkpoint, myRaces);
        if (stage == null) {
            throw new IllegalStateException("Checkpoint not associated with any stage.");
        }
        if (stage.getStageState() == StageState.WAITING_FOR_RESULTS) {
            throw new InvalidStageStateException("The stage is in 'waiting for results' state.");
        }
        // Remove the checkpoint
        stage.removeCheckpointById(checkpointId);
    }

    @Override
    public void concludeStagePreparation(int stageId) throws IDNotRecognisedException, InvalidStageStateException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        Stage stage = Stage.findStageById(stageId, myRaces);
        assert stage != null : "Stage ID not recognised: " + stageId;
    
        if (stage.getStageState() == StageState.WAITING_FOR_RESULTS) {
            throw new InvalidStageStateException("The stage is already in 'waiting for results' state.");
        }
    
        stage.setStageState(StageState.WAITING_FOR_RESULTS);
    }

    @Override
    public int[] getStageCheckpoints(int stageId) throws IDNotRecognisedException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        Stage stage = Stage.findStageById(stageId, myRaces);
        assert stage != null : "Stage ID not recognised: " + stageId;
    
        List<IntermediateSprint> checkpoints = stage.getCheckpoints();
        assert checkpoints != null : "The list of checkpoints must not be null.";
    
        int[] checkpointIds = new int[checkpoints.size()];
        for (int i = 0; i < checkpoints.size(); i++) {
            checkpointIds[i] = checkpoints.get(i).getCheckpointId();
        }
        return checkpointIds;
    }
    
    @Override
    public int createTeam(String name, String description) throws IllegalNameException, InvalidNameException {
        assert myTeams != null : "The list of teams (myTeams) must not be null.";
    
        if (name == null || name.isEmpty() || name.length() > 30 || name.contains(" ")) {
            throw new InvalidNameException("Invalid team name");
        }
    
        if (Team.teamNameExists(name, myTeams)) {
            throw new IllegalNameException("Team name already exists");
        }

        Team team = new Team(name, description);
        this.myTeams.add(team);
        return team.getTeamId();
    }

    @Override
    public void removeTeam(int teamId) throws IDNotRecognisedException {
        assert myTeams != null : "The list of teams (myTeams) must not be null.";
    
        Team teamToRemove = null;
        for (Team team : myTeams) {
            if (team.getTeamId() == teamId) {
                teamToRemove = team; // Correctly set the team to remove
                break; // Stop iterating once the team is found
            }
        }
        if (teamToRemove == null) {
            throw new IDNotRecognisedException("ID does not match to any team in the system.");
        }

        myTeams.remove(teamToRemove); // Remove the found team
    }

    @Override
    public int[] getTeams() {
        assert myTeams != null : "The list of teams (myTeams) must not be null.";
    
        int[] ids = new int[myTeams.size()]; // Create an array to hold team IDs
        for (int i = 0; i < myTeams.size(); i++) {
            ids[i] = myTeams.get(i).getTeamId(); // Copy team IDs from list to array
        }
        return ids;
    }

    @Override
    public int[] getTeamRiders(int teamId) throws IDNotRecognisedException {
        assert myTeams != null : "The list of teams (myTeams) must not be null.";
        assert myRiders != null : "The list of riders (myRiders) must not be null.";
    
        return Rider.getTeamRiders(teamId, myRiders, myTeams);
    }

    @Override
    public int createRider(int teamId, String name, int yearOfBirth) throws IDNotRecognisedException, IllegalArgumentException {
        assert myTeams != null : "The list of teams (myTeams) must not be null.";
        assert myRiders != null : "The list of riders (myRiders) must not be null.";
        // Check if the team ID is recognized
        if (Team.teamExists(teamId, myTeams)) {
            // Validate name and yearOfBirth
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null or empty.");
            }
            if (yearOfBirth < 1900) {
                throw new IllegalArgumentException("Year of birth must be 1900 or later.");
            }
        
            // Create the rider and add it to the ridersList
            Rider rider = new Rider(teamId, name, yearOfBirth, myRiders);
            myRiders.add(rider);
            return rider.getRiderID();
        } else {
            // If the team ID is not recognized, throw an exception
            throw new IDNotRecognisedException("Team ID not recognized.");
        }
    }
    
    @Override
    public void removeRider(int riderId) throws IDNotRecognisedException {
    // Iterate over the list of riders
    for (int i = 0; i < myRiders.size(); i++) {
        Rider rider = myRiders.get(i);
        // If rider ID matches, remove the rider
        if (rider.getRiderID() == riderId) {
            // Remove rider's results from all stages in all races
            for (Race race : myRaces) {
                for (Stage stage : race.getStages()) {
                    // Remove rider's results from stage results
                    stage.deleteRiderResultsInStage(riderId);
                    for (IntermediateSprint checkpoint : stage.getCheckpoints()) {
                        // Remove rider's results from checkpoint results
                        checkpoint.deleteRiderResultsInCheckpoint(riderId);
                    }
                }
            }
            // Remove the rider from the list of riders
            myRiders.remove(i);
            return; // Exit method after removing rider
        }
    }
        // If rider ID is not found, throw an exception
        throw new IDNotRecognisedException("Rider ID not recognized.");
    }

    @Override
    public void registerRiderResultsInStage(int stageId, int riderId, LocalTime... checkpointTimes)
            throws IDNotRecognisedException, DuplicatedResultException, InvalidCheckpointTimesException,
            InvalidStageStateException {
        // Find the stage with the given stageId
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Check if the stage is in "waiting for results" state
        if (stage.getStageState() != StageState.WAITING_FOR_RESULTS) {
            throw new InvalidStageStateException("Results can only be added to a stage while it is 'waiting for results'.");
        }
        // Check if the rider already has a result for the stage
        if (stage.hasResultForRider(riderId)) {
            throw new DuplicatedResultException("The rider already has a result for the stage.");
        }
        // Validate the checkpoint times
        int expectedCheckpointCount = stage.getCheckpoints().size() + 2; // +2 for start and finish times
        if (checkpointTimes.length != expectedCheckpointCount) {
            throw new InvalidCheckpointTimesException("The length of checkpointTimes is not equal to " +
                    expectedCheckpointCount + ".");
        }
        // Create a new result with the checkpoint times and add it to the stage
        Result result = new Result(riderId, checkpointTimes);
        stage.addStageResult(result);
    }

    @Override
    public LocalTime[] getRiderResultsInStage(int stageId, int riderId) throws IDNotRecognisedException {
        // Find the stage with the given stageId
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Get the result for the specified rider in the stage
        Result result = stage.getResultForRider(riderId);
        if (result == null) {
            return new LocalTime[0]; // Return an empty array if no result is found for the rider
        }
        // Return the checkpoint times for the rider in the stage
        return result.getCheckpointTimes();
    }

    @Override
    public LocalTime getRiderAdjustedElapsedTimeInStage(int stageId, int riderId)
            throws IDNotRecognisedException {
        // Find the stage with the given stageId
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }

        // Call the method in the Stage class to get the adjusted elapsed time for the rider
        return stage.getRiderAdjustedElapsedTime(riderId);
    }
    
    @Override
    public void deleteRiderResultsInStage(int stageId, int riderId) throws IDNotRecognisedException {
        for (int i = 0; i < myRiders.size(); i++) {
        Rider rider = myRiders.get(i);
        // If rider ID matches, remove the rider
        if (rider.getRiderID() == riderId) {
            // Remove rider's results from all stages in all races
            for (Race race : myRaces) {
                for (Stage stage : race.getStages()) {
                    // Remove rider's results from stage results
                    stage.deleteRiderResultsInStage(riderId);
                    for (IntermediateSprint checkpoint : stage.getCheckpoints()) {
                        // Remove rider's results from checkpoint results
                        checkpoint.deleteRiderResultsInCheckpoint(riderId);
                    }
                }
            }
            return; // Exit method after removing rider
        }
    }
        // If rider ID is not found, throw an exception
        throw new IDNotRecognisedException("Rider ID not recognized.");
    }

    @Override
    public int[] getRidersRankInStage(int stageId) throws IDNotRecognisedException {
        // Find the stage
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Get the results for the stage
        ArrayList<Result> results = stage.getStageResults();
        if (results.isEmpty()) {
            return new int[0];
        }
        // Sort the results based on elapsed time
        Collections.sort(results, Comparator.comparing(result -> result.getElapsedTime(result.getStartingTime(), result.getFinishingTime())));
        // Extract rider IDs from sorted results
        int[] riderIds = new int[results.size()];
        for (int i = 0; i < results.size(); i++) {
            riderIds[i] = results.get(i).getRiderId();
        }
        return riderIds;
    }    

    @Override
    public LocalTime[] getRankedAdjustedElapsedTimesInStage(int stageId) throws IDNotRecognisedException {
        // Find the stage
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
    
        // Get the ranked rider IDs
        int[] rankedRiderIds = getRidersRankInStage(stageId);
    
        // Get the adjusted elapsed times for the ranked rider IDs
        LocalTime[] adjustedElapsedTimes = new LocalTime[rankedRiderIds.length];
        for (int i = 0; i < rankedRiderIds.length; i++) {
            adjustedElapsedTimes[i] = stage.getRiderAdjustedElapsedTime(rankedRiderIds[i]);
        }
    
        return adjustedElapsedTimes;
    }

    @Override
    public int[] getRidersPointsInStage(int stageId) throws IDNotRecognisedException {
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
        // Get the ranked rider IDs in the stage
        int[] rankedRiderIds = getRidersRankInStage(stageId);
        // Initialize arrays to hold total points for each rider
        int[] sprintPoints = new int[rankedRiderIds.length];
        int[] assignedPoints = new int[rankedRiderIds.length];
        // Iterate through all checkpoints in the stage
        for (IntermediateSprint checkpoint : stage.getCheckpoints()) {
            if (checkpoint.getType() == CheckpointType.SPRINT) {
                int[] checkpointSprintPoints = checkpoint.getSprintPoints(rankedRiderIds);
                // Add sprint points for each rider to their total
                for (int i = 0; i < checkpointSprintPoints.length; i++) {
                    sprintPoints[i] += checkpointSprintPoints[i];
                    
                }
            }
        }
        // Assign points based on ranking
        for (int i = 0; i < rankedRiderIds.length; i++) {
            assignedPoints[i] = rankedRiderIds.length - i;
        }
        // Calculate total points for each rider
        int[] totalPoints = new int[rankedRiderIds.length];
        for (int i = 0; i < rankedRiderIds.length; i++) {
            totalPoints[i] = assignedPoints[i] + sprintPoints[i];
        }
        return totalPoints; 
    }
    
    @Override
    public int[] getRidersMountainPointsInStage(int stageId) throws IDNotRecognisedException {
        Stage stage = Stage.findStageById(stageId, myRaces);
        if (stage == null) {
            throw new IDNotRecognisedException("Stage ID not recognised: " + stageId);
        }
    
        // Get the ranked rider IDs in the stage
        int[] rankedRiderIds = getRidersRankInStage(stageId);
        
        // Initialize an array to hold total mountain points for each rider
        int[] totalMountainPoints = new int[rankedRiderIds.length];
        
        // Iterate through all checkpoints in the stage
        for (IntermediateSprint checkpoint : stage.getCheckpoints()) {
            if (checkpoint instanceof CategorizedClimb) {
                CategorizedClimb categorizedClimb = (CategorizedClimb) checkpoint;
                
                // Get the mountain points for each rider in this checkpoint
                int[] mountainPoints = categorizedClimb.getMountainPoints(rankedRiderIds);
                
                // Add mountain points for each rider to their total
                for (int i = 0; i < mountainPoints.length; i++) {
                    // Ensure that the index is within bounds of totalMountainPoints
                    if (i < totalMountainPoints.length) {
                        totalMountainPoints[i] += mountainPoints[i];
                    }
                }
            }
        }
        
        // Assign points based on ranked rider IDs
        int[] pointsBasedOnRank = new int[rankedRiderIds.length]; // Initialize pointsBasedOnRank array
        for (int i = 0; i < rankedRiderIds.length; i++) {
            int riderId = rankedRiderIds[i];
            // Find the index of the riderId in the rankedRiderIds array
            int riderIndex = CategorizedClimb.findPosition(rankedRiderIds, riderId);
            if (riderIndex != -1 && riderIndex < totalMountainPoints.length) {
                pointsBasedOnRank[i] = totalMountainPoints[riderIndex];
            }
        }
    
        return pointsBasedOnRank;
    }

    @Override
    public void eraseCyclingPortal() {
        for (Race race : myRaces) {
            for (Stage stage : race.getStages()){
                for(IntermediateSprint checkpoint: stage.getCheckpoints()){
                    checkpoint.clearCheckpointResults();
                }
            stage.clearCheckpoints(); 
            stage.clearStageResults();
            }
            race.clearStages(); 
        }
        for(Team team : myTeams){
            team.clearTeamIds();
        }
        myRaces.clear();
        myTeams.clear();
        myRiders.clear();
        Race.raceIdCounterReset();
        Stage.stageIdCounterReset();
        IntermediateSprint.checkpointIdCounterReset(); 
        Team.teamIdCounterReset();
        Rider.riderIdCounterReset();
    }
    
    public void saveCyclingPortal(String filename) throws IOException {
        try (FileOutputStream fileOut = new FileOutputStream(filename);
             ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {
            // Serialize the CyclingPortalImpl object
            objectOut.writeObject(this);
        }
    }
    
    public void loadCyclingPortal(String filename) throws IOException, ClassNotFoundException {
        try (FileInputStream fileIn = new FileInputStream(filename);
             ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {
            // Deserialize the object
            Object obj = objectIn.readObject();
            
            // Check if the deserialized object is an instance of CyclingPortalImpl
            if (obj instanceof CyclingPortalImpl) {
                // Cast the object to CyclingPortalImpl
                CyclingPortalImpl portal = (CyclingPortalImpl) obj;
                
                // Update the state of the current object with the deserialized object
                this.myRaces = portal.myRaces;
                this.myTeams = portal.myTeams;
                this.myRiders = portal.myRiders;
            } else {
                throw new IOException("Invalid object type found in file: " + filename);
            }
        }
    }

    @Override
    public void removeRaceByName(String name) throws NameNotRecognisedException {
        assert myRaces != null : "The list of races (myRaces) must not be null.";
        Race race = Race.findRaceByName(name, myRaces);
        if(race == null){
            throw new NameNotRecognisedException("Race name not recognised: " + name);
        }
        myRaces.remove(race);
    }
        
    @Override
    public int[] getRidersGeneralClassificationRank(int raceId) throws IDNotRecognisedException {
        // Find the race
        Race race = Race.findRaceById(raceId, myRaces);
        if (race == null) {
            throw new IDNotRecognisedException("Race ID not recognised: " + raceId);
        }
        // Get the stages for the race
        List<Stage> stages = race.getStages();
        // Create a map to store the sum of adjusted elapsed times for each rider
        Map<Integer, Long> riderTimesMap = new HashMap<>();
        // Iterate through each stage
        for (Stage stage : stages) {
            // Get the ranked adjusted elapsed times for the stage
            LocalTime[] rankedAdjustedElapsedTimes = getRankedAdjustedElapsedTimesInStage(stage.getStageId());
    
            // Iterate through the ranked adjusted elapsed times
            for (int i = 0; i < rankedAdjustedElapsedTimes.length; i++) {
                int riderId = getRidersRankInStage(stage.getStageId())[i]; // Assuming you have a method to get ranked rider IDs in a stage
                long adjustedElapsedTimeInSeconds = rankedAdjustedElapsedTimes[i].toSecondOfDay();
                riderTimesMap.put(riderId, riderTimesMap.getOrDefault(riderId, 0L) + adjustedElapsedTimeInSeconds);
            }
        }
        // Convert the map entries to a list of pairs (rider ID, total adjusted elapsed time)
        List<Map.Entry<Integer, Long>> riderTimesList = new ArrayList<>(riderTimesMap.entrySet());
        // Sort the list based on the total adjusted elapsed time (ascending order)
        riderTimesList.sort(Map.Entry.comparingByValue());
        // Extract the rider IDs from the sorted list
        int[] rankedRiderIds = new int[riderTimesList.size()];
        for (int i = 0; i < riderTimesList.size(); i++) {
            rankedRiderIds[i] = riderTimesList.get(i).getKey();
        }
        return rankedRiderIds;
    }

    @Override
    public LocalTime[] getGeneralClassificationTimesInRace(int raceId) throws IDNotRecognisedException {
    // Find the race
    Race race = Race.findRaceById(raceId, myRaces);
    if (race == null) {
        throw new IDNotRecognisedException("Race ID not recognised: " + raceId);
    }
    
    // Get the ranked rider IDs in the race
    int[] rankedRiderIds = getRidersGeneralClassificationRank(raceId);
    
    // If there are no ranked riders, return an empty array
    if (rankedRiderIds.length == 0) {
        return new LocalTime[0];
    }
    
    // Initialize an array to store the total adjusted elapsed time for each rider
    LocalTime[] totalTimes = new LocalTime[rankedRiderIds.length];
    Arrays.fill(totalTimes, LocalTime.of(0, 0)); // Initialize with zero time
    
    // Iterate through each stage in the race
    for (Stage stage : race.getStages()) {
        // Get the ranked adjusted elapsed times in the stage
        LocalTime[] rankedAdjustedElapsedTimes = getRankedAdjustedElapsedTimesInStage(stage.getStageId());
        
        // Iterate through the ranked adjusted elapsed times
        for (int i = 0; i < rankedAdjustedElapsedTimes.length; i++) {
            // Update the total time for each rider
            totalTimes[i] = totalTimes[i].plusSeconds(rankedAdjustedElapsedTimes[i].toSecondOfDay());
        }
    }
    
    return totalTimes;
    }

    @Override
    public int[] getRidersPointsInRace(int raceId) throws IDNotRecognisedException {
        // Find the race
        Race race = Race.findRaceById(raceId, myRaces);
        if (race == null) {
            throw new IDNotRecognisedException("Race ID not recognised: " + raceId);
        }
        // Get the ranked rider IDs in the race based on general classification
        int[] generalClassificationRank = getRidersGeneralClassificationRank(raceId);
        // If there are no ranked riders, return an empty array
        if (generalClassificationRank.length == 0) {
            return new int[0];
        }
        // Initialize an array to store the total points for each rider
        int[] totalPoints = new int[generalClassificationRank.length];
        // Iterate through each stage in the race
        for (Stage stage : race.getStages()) {
            // Get the riders' points for the current stage
            int[] stagePoints = getRidersPointsInStage(stage.getStageId());   
            // Adjust the stage points array to match the order of general classification rankings
            int[] reorderedStagePoints = new int[generalClassificationRank.length];
            Arrays.fill(reorderedStagePoints, 0); // Initialize with zeros
            for (int i = 0; i < generalClassificationRank.length; i++) {
                int riderPosition = i;
                reorderedStagePoints[riderPosition] = stagePoints[i];
            }
            // Add stage points to the total points for each rider
            for (int i = 0; i < reorderedStagePoints.length; i++) {
                totalPoints[i] += reorderedStagePoints[i];
            }
        }   
        return totalPoints;
    }
    
    @Override
    public int[] getRidersMountainPointsInRace(int raceId) throws IDNotRecognisedException {
        // Find the race
        Race race = Race.findRaceById(raceId, myRaces);
        if (race == null) {
            throw new IDNotRecognisedException("Race ID not recognised: " + raceId);
        }
        // Get the ranked rider IDs in the race based on general classification
        int[] generalClassificationRank = getRidersGeneralClassificationRank(raceId);
        // If there are no ranked riders, return an empty array
        if (generalClassificationRank.length == 0) {
            return new int[0];
        }
        // Initialize an array to store the total mountain points for each rider
        int[] totalMountainPoints = new int[generalClassificationRank.length];
        // Iterate through each stage in the race
        for (Stage stage : race.getStages()) {  
            // Get the mountain points for the current stage
            int[] stageMountainPoints = getRidersMountainPointsInStage(stage.getStageId());   
            // Adjust the mountain points array to match the order of general classification rankings
            int[] reorderedMountainPoints = new int[generalClassificationRank.length];
            Arrays.fill(reorderedMountainPoints, 0); // Initialize with zeros
            for (int i = 0; i < generalClassificationRank.length; i++) {
                int riderPosition = i; // Position in the reordered array
                reorderedMountainPoints[riderPosition] = stageMountainPoints[i]; 
            }
            // Add stage mountain points to the total mountain points for each rider
            for (int i = 0; i < reorderedMountainPoints.length; i++) {
                totalMountainPoints[i] += reorderedMountainPoints[i];
            }
        }
        return totalMountainPoints;
    }

    @Override
    public int[] getRidersPointClassificationRank(int raceId) throws IDNotRecognisedException {
        // Get the sprint points for the race
        int[] sprintPointsInRace = getRidersPointsInRace(raceId);
        int[] generalClassificationRank = getRidersGeneralClassificationRank(raceId);
        // Initialize an array to store rider indices
        Integer[] riderIndices = IntStream.range(0, generalClassificationRank.length).boxed().toArray(Integer[]::new);
        
        // Sort the rider indices based on their sprint points (descending order)
        Arrays.sort(riderIndices, (a, b) -> {
            int result = Integer.compare(sprintPointsInRace[b], sprintPointsInRace[a]);
            if(result==0){
                return Integer.compare(sprintPointsInRace[b], sprintPointsInRace[a]);
            }
            return result;
        });
        // Convert Integer[] to int[]
        int[] rankedRiderIds = Arrays.stream(riderIndices).mapToInt(index -> generalClassificationRank[index]).toArray();
        return rankedRiderIds;
    }

    @Override
    public int[] getRidersMountainPointClassificationRank(int raceId) throws IDNotRecognisedException {
    // Get the mountain points for the race
    int[] mountainPointsInRace = getRidersMountainPointsInRace(raceId);
    
    // Get the general classification rank
    int[] generalClassificationRank = getRidersGeneralClassificationRank(raceId);
    
    // Initialize an array to store rider indices
    Integer[] riderIndices = IntStream.range(0, generalClassificationRank.length).boxed().toArray(Integer[]::new);
    
    // Sort the rider indices based on their mountain points (descending order)
    Arrays.sort(riderIndices, (a, b) -> {
        int result = Integer.compare(mountainPointsInRace[b], mountainPointsInRace[a]);
        if (result == 0) {
            // If mountain points are the same, prioritize by general classification rank
            return Integer.compare(generalClassificationRank[a], generalClassificationRank[b]);
        }
        return result;
    });
    
    // Convert Integer[] to int[], mapping to actual rider IDs
    int[] rankedRiderIds = Arrays.stream(riderIndices).mapToInt(index -> generalClassificationRank[index]).toArray();
    
    return rankedRiderIds;
}

}



    
    

