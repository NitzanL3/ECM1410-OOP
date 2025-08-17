package cycling;

import java.util.ArrayList;
import java.util.Arrays;
import java.time.LocalTime;

/**
 * Represents the result of a rider in a race, including checkpoint times, finishing time, and points earned.
 * 
 * @authors Michael Porter, Nitzan Lahav
 * @version 1.0
 */
public class Result {
    private int riderId;
    private int pointsEarned;
    private double adjustedTime;
    private LocalTime[] checkpointTimes;
    private LocalTime finishingTime;
    private LocalTime startingTime;
    private LocalTime checkpoinTime;

    /**
     * Constructs a Result object with the given rider ID and checkpoint times.
     * 
     * @param riderId The ID of the rider.
     * @param checkpointTimes The array of checkpoint times.
     */
    public Result(int riderId, LocalTime[] checkpointTimes) {
        this.riderId = riderId;
        this.checkpointTimes = checkpointTimes;
        this.startingTime = checkpointTimes[0];
        this.finishingTime = checkpointTimes[checkpointTimes.length - 1];
    }

    /**
     * Constructs a Result object with the given rider ID and a single checkpoint time.
     * 
     * @param riderId The ID of the rider.
     * @param checkpointTime The checkpoint time.
     */
    public Result(int riderId, LocalTime checkpointTime){
        this.riderId = riderId;
        this.checkpoinTime = checkpointTime;
    }

    /**
     * Gets the ID of the rider.
     * 
     * @return The rider ID.
     */
    public int getRiderId() {
        return this.riderId;
    }

    /**
     * Gets the starting time of the rider.
     * 
     * @return The starting time.
     */
    public LocalTime getStartingTime(){
        return this.startingTime;
    }

    /**
     * Gets the adjusted time of the rider.
     * 
     * @return The adjusted time.
     */
    public double getAdjustedTime() {
        return this.adjustedTime;
    }

    /**
     * Gets the points earned by the rider.
     * 
     * @return The points earned.
     */
    public int getPointsEarned() {
        return this.pointsEarned;
    }

    /**
     * Gets the checkpoint time of the rider.
     * 
     * @return The checkpoint time.
     */
    public LocalTime getCheckpointTime(){
        return this.checkpoinTime;
    }

    /**
     * Adds a result to the list of results.
     * 
     * @param result The result to add.
     * @param resultsList The list of results.
     */
    public void addResult(Result result, ArrayList<Result> resultsList) {
        resultsList.add(result);
    }

    /**
     * Gets the array of checkpoint times.
     * 
     * @return The array of checkpoint times.
     */
    public LocalTime[] getCheckpointTimes() {
        return this.checkpointTimes;
    }

    /**
     * Gets the finishing time of the rider.
     * 
     * @return The finishing time.
     */
    public LocalTime getFinishingTime() {
        return this.finishingTime;
    }

    /**
     * Calculates the elapsed time between the starting and finishing times.
     * 
     * @param startingTime The starting time.
     * @param finishingTime The finishing time.
     * @return The elapsed time.
     */
    public LocalTime getElapsedTime(LocalTime startingTime, LocalTime finishingTime) {
        if (checkpointTimes.length < 2) {
            // Not enough checkpoint times to calculate elapsed time
            return null;
        }
        // Calculate elapsed time
        return LocalTime.ofNanoOfDay(finishingTime.toNanoOfDay() - startingTime.toNanoOfDay());
    }
    

    public LocalTime getCheckpointTime(int checkpointPosition) {
        if (checkpointPosition < 0 || checkpointPosition >= checkpointTimes.length) {
            throw new IllegalArgumentException("Invalid sprint checkpoint position.");
        }
        return checkpointTimes[checkpointPosition];
    }

    /**
     * Calculates the total points earned by each rider based on assigned points and sprint points.
     * 
     * @param rankedRiderIds The array of ranked rider IDs.
     * @param assignedPoints The array of assigned points.
     * @param sprintPoints The array of sprint points.
     * @return The array of total points.
     * @throws IllegalArgumentException If the array lengths do not match.
     */
    public static int[] calculateTotalPoints(int[] rankedRiderIds, int[] assignedPoints, int[] sprintPoints) {
    if (rankedRiderIds.length != assignedPoints.length || rankedRiderIds.length != sprintPoints.length) {
        throw new IllegalArgumentException("Array lengths do not match.");
    }
    int[] totalPoints = new int[rankedRiderIds.length];
    for (int i = 0; i < rankedRiderIds.length; i++) {
        // Add assigned points and sprint points for each rider
        totalPoints[i] = assignedPoints[i] + sprintPoints[i];
    }
    // Create a copy of rankedRiderIds to avoid modifying the original array
    int[] sortedRiderIds = Arrays.copyOf(rankedRiderIds, rankedRiderIds.length);
    // Sort the array of rider IDs based on their total points
    Arrays.sort(sortedRiderIds);
    // Create an array to store the total points ordered based on rider rank
    int[] orderedTotalPoints = new int[sortedRiderIds.length];
    // Populate the ordered total points array based on rider rank
    for (int i = 0; i < sortedRiderIds.length; i++) {
        orderedTotalPoints[i] = totalPoints[getIndex(rankedRiderIds, sortedRiderIds[i])];
    }
    return orderedTotalPoints;
}

    /**
     * Helper method to get the index of an element in an array.
     * 
     * @param array The array to search.
     * @param element The element to find.
     * @return The index of the element in the array, or -1 if not found.
     */
    private static int getIndex(int[] array, int element) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == element) {
            return i;
        }
    }
    return -1; // Element not found
}
}
