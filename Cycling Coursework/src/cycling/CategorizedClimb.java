package cycling;

import java.util.Comparator;
import java.util.List;

/**
 * The CategorizedClimb class represents a categorized climb checkpoint in a cycling race.
 * It extends the IntermediateSprint class and provides additional functionality related to mountain points calculation.
 * 
 * @authors Nitzan Lahav, Michael Porter
 * @version 1.0
 */
public class CategorizedClimb extends IntermediateSprint {

    private double averageGradient;
    private double length;

    /**
     * Constructs a new CategorizedClimb object with the specified location, checkpoint type, average gradient, and length.
     * 
     * @param location The location of the categorized climb.
     * @param type The type of the categorized climb checkpoint.
     * @param averageGradient The average gradient of the climb.
     * @param length The length of the climb.
     */
    public CategorizedClimb(double location, CheckpointType type, double averageGradient, double length){
    super(location, type);
    this.averageGradient = averageGradient;
    this.length = length;
    }

    /**
     * Gets the average gradient of the climb.
     * 
     * @return The average gradient of the climb.
     */
    public double getAverageGradient(){
        return this.averageGradient;
    }

    /**
     * Gets the length of the climb.
     * 
     * @return The length of the climb.
     */
    public double getLength(){
        return this.length;
    }

    /**
     * Calculates the mountain points earned by riders based on their rankings in the stage.
     * 
     * @param riderRankInStage The ranking of riders in the stage.
     * @return An array containing the mountain points earned by each rider.
     */
    public int[] getMountainPoints(int[] riderRankInStage) {
        // Create an array to hold mountain points for each rider
        int[] mountainPoints = new int[riderRankInStage.length];
        // Sort the checkpoint results based on checkpoint time
        List<Result> sortedResults = getCheckpointResults();
        sortedResults.sort(Comparator.comparing(Result::getCheckpointTime));
        // Determine the maximum points based on the checkpoint type
        int maxPoints = determineMaxPointsForMountainCheckpointType();
        // Assign points based on the ranking of the riders and their checkpoint times
        int points = maxPoints;
        for (Result result : sortedResults) {
            int riderId = result.getRiderId();
            int position = findPosition(riderRankInStage, riderId);
            if (position != -1) {
                mountainPoints[position] = points--;
            }
        }
        // Assign 0 points to riders not found in checkpoint results
        for (int i = 0; i < mountainPoints.length; i++) {
            if (mountainPoints[i] == 0) {
                mountainPoints[i] = -1; // Assign -1 points to riders not found in checkpoint results
            }
        }
        return mountainPoints;
    }
    
    /**
     * Determines the maximum points for the categorized climb checkpoint based on its type.
     * 
     * @return The maximum points for the categorized climb checkpoint.
     */
    private int determineMaxPointsForMountainCheckpointType() {
        // Determine the points based on the checkpoint type and other criteria
        int points = 0;
        switch (getType()) {
            case HC:
                // Assign more points for HC checkpoints
                points = 10;
                break;
            case C1:
                points = 8;
                break;
            case C2:
                points = 6;
                break;
            case C3:
                points = 4;
                break;
            case C4:
                points = 2;
                break;
            default:
                points = 1;
                break;
        }
        return points;
    }

}


