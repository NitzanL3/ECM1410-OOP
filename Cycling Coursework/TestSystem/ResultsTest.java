
import java.time.LocalDateTime;
import java.time.LocalTime;

import cycling.CheckpointType;
import cycling.CyclingPortalImpl;
import cycling.DuplicatedResultException;
import cycling.IDNotRecognisedException;
import cycling.IllegalNameException;
import cycling.InvalidCheckpointTimesException;
import cycling.InvalidLengthException;
import cycling.InvalidLocationException;
import cycling.InvalidNameException;
import cycling.InvalidStageStateException;
import cycling.InvalidStageTypeException;
import cycling.StageType;


public class ResultsTest {
    public static void main(String[] args) {
        try {
            // Create an instance of your CyclingPortalImplementation
            CyclingPortalImpl portal = new CyclingPortalImpl();

            // Create a race
            int raceId = portal.createRace("France", "The famous cycling race");

            // Add the first stage to the race
            int stageId1 = portal.addStageToRace(raceId, "Stage1", "Description of Stage 1", 100.5, LocalDateTime.now(), StageType.MEDIUM_MOUNTAIN);
            
            // Add a categorized climb and an intermediate sprint to the stage
            int checkpointId1=portal.addCategorizedClimbToStage(stageId1, 50.0, CheckpointType.HC, 8.0, 2.0);
            portal.addIntermediateSprintToStage(stageId1, 50.0);
            portal.removeCheckpoint(checkpointId1);
            // Conclude stage preparation
            portal.concludeStagePreparation(stageId1);
            // Create three riders
            int teamId = portal.createTeam("Team1", "single");
            int riderId1 = portal.createRider(teamId, "Rider 1", 1990);
            int riderId2 = portal.createRider(teamId, "Rider 2", 1995);
            int riderId3 = portal.createRider(teamId, "Rider 3", 1985);

            // Set checkpoint times for each rider for the first stage
            LocalTime[] checkpointTimes1 = {LocalTime.of(8, 0),  LocalTime.of(11, 0), LocalTime.of(20, 0)};
            LocalTime[] checkpointTimes2 = {LocalTime.of(8, 0),  LocalTime.of(15, 30), LocalTime.of(21, 0)};
            LocalTime[] checkpointTimes3 = {LocalTime.of(8, 0), LocalTime.of(12, 0), LocalTime.of(19, 0)};
            // Register results for each rider to the first stage
            portal.registerRiderResultsInStage(stageId1, riderId1, checkpointTimes1);
            portal.registerRiderResultsInStage(stageId1, riderId2, checkpointTimes2);
            portal.registerRiderResultsInStage(stageId1, riderId3, checkpointTimes3);

            // Add the second stage to the race (same as the first stage)
            int stageId2 = portal.addStageToRace(raceId, "Stage2", "Description of Stage 2", 100.5, LocalDateTime.now(), StageType.MEDIUM_MOUNTAIN);
            portal.addCategorizedClimbToStage(stageId2, 50.0, CheckpointType.HC, 8.0, 2.0);
            // Conclude stage preparation
            
            // Add a categorized climb and an intermediate sprint to the second stage
            //portal.addIntermediateSprintToStage(stageId2, 50.0);
            portal.concludeStagePreparation(stageId2);
            // Register results for each rider to the second stage (same as the first stage)
            portal.registerRiderResultsInStage(stageId2, riderId1, checkpointTimes1);
            portal.registerRiderResultsInStage(stageId2, riderId2, checkpointTimes2);
            portal.registerRiderResultsInStage(stageId2, riderId3, checkpointTimes3);
            
            // Print the results for the first stage
            printResults(portal, stageId1, "Results for Stage 1:");
            //portal.removeStageById(stageId1);
            //Print the results for the second stage
            //portal.removeRider(riderId1);
            
            printResults(portal, stageId2, "Results for Stage 2");
            //portal.deleteRiderResultsInStage(stageId1, riderId2);
            //printResults(portal, stageId1, "Results for Stage 1 after rider 2 results remvoed");
            printRaceResults(portal, raceId, "Results for Race:");

        } catch (IDNotRecognisedException | IllegalNameException | InvalidNameException | InvalidLengthException |
                InvalidLocationException | InvalidStageStateException | DuplicatedResultException |
                InvalidCheckpointTimesException | IllegalArgumentException | InvalidStageTypeException e) {
            // Handle exceptions
            e.printStackTrace();
        }
    }
    private static void printResults(CyclingPortalImpl portal, int stageId, String message) throws IDNotRecognisedException {
        System.out.println(message);
        // Get the riders rank in the stage
        int[] ridersRank = portal.getRidersRankInStage(stageId);
        for (int i = 0; i < ridersRank.length; i++) {
            System.out.println((i + 1) + ". Rider ID: " + ridersRank[i]);
        }

        // Get riders mountain points in the stage
        int[] mountainPoints = portal.getRidersMountainPointsInStage(stageId);
        System.out.println("Mountain points for riders in the stage:");
        for (int i = 0; i < mountainPoints.length; i++) {
            System.out.println("Mountain Points: " + mountainPoints[i]);
        }

        // Get riders sprint points in the stage
        int[] sprintPoints = portal.getRidersPointsInStage(stageId);
        System.out.println("Sprint points for riders in the stage:");
        for (int i = 0; i < sprintPoints.length; i++) {
            System.out.println("Sprint Points: " + sprintPoints[i]);
        }
    }
private static void printRaceResults(CyclingPortalImpl portal, int raceId, String message) throws IDNotRecognisedException {
    System.out.println(message);
    // Get the riders rank in the race
    int[] ridersRank = portal.getRidersGeneralClassificationRank(raceId);
    System.out.println("General Classification:");
    for (int i = 0; i < ridersRank.length; i++) {
        System.out.println((i + 1) + ". Rider ID: " + ridersRank[i]);
    }

    // Get riders mountain points in the race
    int[] mountainPoints = portal.getRidersMountainPointsInRace(raceId);
    System.out.println("Mountain points for riders in the race:");
    for (int i = 0; i < mountainPoints.length; i++) {
        System.out.println("Mountain Points: " + mountainPoints[i]);
    }

    // Get sprint points for riders in the race
    int[] sprintPoints = portal.getRidersPointsInRace(raceId);
    System.out.println("Sprint points for riders in the race:");
    for (int i = 0; i < sprintPoints.length; i++) {
        System.out.println("Sprint Points: " + sprintPoints[i]);
    }
    int[] ridersMountainRank = portal.getRidersMountainPointClassificationRank(raceId);
    System.out.println("Mountain Classification:");
    for (int i = 0; i < ridersMountainRank.length; i++) {
        System.out.println((i + 1) + ". Rider ID: " + ridersMountainRank[i]);
    }
    int[] ridersPointsRank = portal.getRidersPointClassificationRank(raceId);
    System.out.println("Point Classification:");
    for (int i = 0; i < ridersPointsRank.length; i++) {
        System.out.println((i + 1) + ". Rider ID: " + ridersPointsRank[i]);
    }
}
}


