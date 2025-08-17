package cycling;
/**
 * This enum is used to represent stage state from when it is created to when it is concluded.
 * 
 * @authors Nitzan Lahav, Michael Porter
 * @version 1.0
 *
 */

public enum StageState {

    /**
     * Used when stage is created
     */
    PLANNED,

    /**
     * Used when stage is concluded 
     */
    WAITING_FOR_RESULTS,
}