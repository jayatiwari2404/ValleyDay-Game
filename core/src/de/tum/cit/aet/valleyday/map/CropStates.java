package de.tum.cit.aet.valleyday.map;

/**
 * Enumeration representing the biological growth stages of a crop in the game.
 * The lifecycle is sequential: SEED -> SPROUT -> MATURE -> ROTTEN.
 * Each state determines the texture rendered and the player's ability to interact.
 * Enum used in the logic when determining whether to harvest crop or not.
 * Wildlife uses enum values to target mature crops and ignore the rest.
 */
public enum  CropStates  {

    /** Initial stage after planting. 
     * The crop is at the beginning of the lifecycle
     * Cannot be harvested.
     */
    SEED,

    /** Intermediate growth stage. 
     * The plant is visible above ground but not yet ready for harvesting.
     * Indicates that the growth process is roughly half complete.
     */
    SPROUT,

    /** Peak growth stage. 
     * The crop is fully grown and provides the harvestScore when harvested.
     * This is the only state where the player can successfully harvest the crop.
     */
    MATURE,

    /** * Terminal stage due to late or neglected harvest. 
     * The crop has withered and is no longer harvestable.
     * Can be recovered to mature and it's timer reset by collecting a
     * Watering Can which also resets elapsedTime of crop to zero.
     */
    ROTTEN;

}
