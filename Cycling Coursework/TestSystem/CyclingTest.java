import java.time.LocalDateTime;

import cycling.CyclingPortalImpl;
import cycling.IDNotRecognisedException;
import cycling.IllegalNameException;
import cycling.InvalidLengthException;
import cycling.InvalidNameException;
import cycling.MiniCyclingPortal;
import cycling.StageType;

public class CyclingTest{
    public static void main (String[]args) throws IllegalNameException, InvalidNameException, IDNotRecognisedException{
        
		MiniCyclingPortal portal1 = new CyclingPortalImpl();
		MiniCyclingPortal portal2 = new CyclingPortalImpl();

		assert (portal1.getRaceIds().length == 0)
				: "Innitial Portal not empty as required or not returning an empty array.";
		assert (portal1.getTeams().length == 0)
				: "Innitial Portal not empty as required or not returning an empty array.";

		try {
			portal1.createTeam("TeamOne", "My favorite");
			portal2.createTeam("TeamOne", "My favorite");
		} catch (IllegalNameException e) {
			e.printStackTrace();
		} catch (InvalidNameException e) {
			e.printStackTrace();
		}

		assert (portal1.getTeams().length == 1)
				: "Portal1 should have one team.";

		assert (portal2.getTeams().length == 1)
				: "Portal2 should have one team.";
		
		MiniCyclingPortal portal = new CyclingPortalImpl(); // Assuming you have a MiniCyclingPortal instance
        
        // Create a race
        int raceId = portal.createRace("France", "The famous cycling race") ;
		int[] raceIds = portal.getRaceIds();
		System.out.println("raceIds:"+raceIds[0]);
        // View race details before adding a stage
        try {
            System.out.println("Race details before adding stage:");
            System.out.println(portal.viewRaceDetails(raceId));
        } catch (IDNotRecognisedException e) {
            System.out.println("Error: Race ID not recognized");
        }

        // Add a stage to the race
        try {
            portal.addStageToRace(raceId, "Stage1", "First stage of the race", 150.5, LocalDateTime.now(), StageType.TT);
        } catch (IDNotRecognisedException | IllegalNameException | InvalidNameException | InvalidLengthException e) {
            System.out.println("Error adding stage to race: " + e.getMessage());
        }
		int[] raceStages=portal.getRaceStages(raceId);
		System.out.println("raceStages:"+raceStages[0]);
        // View race details after adding stage
        try {
            System.out.println("Race details after adding stage:");
            System.out.println(portal.viewRaceDetails(raceId));
        } catch (IDNotRecognisedException e) {
            System.out.println("Error: Race ID not recognized");
        }
		int[] stageIds = portal.getRaceStages(raceId);
        System.out.println("Stage IDs for Race " + raceId + ":");
        for (int stageId : stageIds) {
            System.out.println(stageId);
    }
	try {
		portal.addStageToRace(raceId, "Stage2", "Second stage of the race", 150.5, LocalDateTime.now(), StageType.TT);
	} catch (IDNotRecognisedException | IllegalNameException | InvalidNameException | InvalidLengthException e) {
		System.out.println("Error adding stage to race: " + e.getMessage());
	}
	try {
		System.out.println("Race details after adding stage:");
		System.out.println(portal.viewRaceDetails(raceId));
	} catch (IDNotRecognisedException e) {
		System.out.println("Error: Race ID not recognized");
	}
	int[] stageIdsAfterNextStage = portal.getRaceStages(raceId);
	System.out.println("Stage IDs for Race " + raceId + ":");
	for (int stageId : stageIdsAfterNextStage) {
		System.out.println(stageId);

}
	}
}
    
