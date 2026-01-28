package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The GoldenCrop class represents a high-value agricultural asset in the game.
 * GAMEPLAY ROLE:
 * Compared to standard crops, GoldenCrop has a significantly longer growth cycle 
 * (35s per stage vs 10s) but offer a higher Harvest Score 'numberOfCropsHarvest'
 * (10 points instead of 1). 
 * Although this is less points per time investment than a tomato, it is still
 * worth it if combined with a fertiliser pick up.
 * Hierarchy:
 * Extends Crops: Inherits the physics hitbox logic, tick and getCurrentAppearence
 * are overriden.
*/
public class GoldenCrop extends Crops {
    /** 
     * Accumulator for the GoldenCrop's internal growth timer. 
     * Shadowed from the parent class "Crops" to ensure specialized timing logic. 
    */

    /**
     * Constructs a GoldenCrop Plant instance at a specific grid coordinate.
     * @param world The Box2D physics world.
     * @param X     Horizontal position on the map grid.
     * @param Y     Vertical position on the map grid.
    */
    public GoldenCrop(World world, float X, float Y){
        // Initialize the base crop properties (State: SEED and elapsedTime = 0)
        super(world, X, Y);
        // GoldenCrop are harder to grow but more rewarding for the harvest quota
        this.setHarvestScore(10);
    }

    /**
     * Determines the visual texture for the GoldenCrop based on its current growth state.
     * @return The specific TextureRegion from the GoldenCrop asset.
    */
    @Override
    public TextureRegion getCurrentAppearance() {

        switch (this.getCropState()) {
            case SEED:
                return Textures.GOLDENCROP_SEED;
            case SPROUT:
                return Textures.GOLDENCROP_SPROUTS;
            case MATURE:
                return Textures.GOLDENCROP_MATURE;
            case ROTTEN:
                return Textures.GOLDENCROP_ROTTEN;

            default:
                return null;

        }
    }

    /**
     * Advances the growth state of the GoldenCrop over time.
     * GROWTH TIMINGS (Specialized for GoldenCrop):
     * SEED to SPROUT: 35 seconds (Slow Growth)
     * SPROUT to MATURE: 35 seconds (Slow Growth)
     * MATURE to ROTTEN: 60 seconds (Standard Rot Time)
     * @param frameTime Delta time since the last frame update.
     */
    @Override
    public void tick(float frameTime) {
        /**
         * Growth Speed modifier:
         * applied to the elapsedTime accumulator 
         * when there is rain
         * remove if and else
         */
        if(this.getCropGrowthSpeed() == 1){
            this.elapsedTime += frameTime;
        }
        else{
            this.elapsedTime += frameTime * getCropGrowthSpeed();
        }


        /**
         * Updates the GoldenCrop's growth state based on elapsed time.
         */
        //SEED to SPROUT (Threshold: 35 seconds)
        if (this.elapsedTime >= 35 && this.getCropState() == CropStates.SEED) {
            this.setCropState(CropStates.SPROUT);
            this.elapsedTime = 0; //reset timer for next phase
        }
        //SPROUT to MATURE (Threshold: 35 seconds) 
        else if (this.elapsedTime >= 35 && this.getCropState() == CropStates.SPROUT) {
            this.setCropState(CropStates.MATURE);
            this.elapsedTime = 0; //reset timer for countdown from mature to rotten
        }
        //// Transition from MATURE to ROTTEN (Threshold: 60 seconds) 
        else if (this.elapsedTime >= 60 && this.getCropState() == CropStates.MATURE) {
            this.setCropState(CropStates.ROTTEN);
        }
    }
}