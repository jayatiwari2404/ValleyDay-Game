package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Tomato class represents a slow growing, high value crop.
 * Tomatoes serve as the ideal crop for the player. They grow only slightly 
 * slower than pumpkins (25s per stage vs 20s) but provide a higher harvest score 
 * of 3 point which makes it the best crop for time invest.
 * This makes them ideal for quickly meeting the harvest quota.
 * HIERARCHY:
 * Extends Crops: Utilizes the shared Growth State logic and physics definitions.
 */
public class Tomato extends Crops{

    /** Accumulator for the tomato's growth progress. */


    /**
     * Constructs a Tomato instance at a specific grid position.
     * @param world The Box2D physics world context.
     * @param X     Horizontal grid coordinate.
     * @param Y     Vertical grid coordinate.
     */
    public Tomato(World world, float X, float Y){
        super(world, X, Y);
        this.setHarvestScore(3);
    }



    /**
     * Retrieves the visual asset for the tomato based on its current lifecycle stage.
     * @return The TextureRegion for the Seed, Sprout, Mature, or Rotten state.
    */
    @Override
    public TextureRegion getCurrentAppearance() {
        // Switch-case to map states to unique tomato textures
        switch (this.getCropState()) {
            case SEED:
                return Textures.TOMATO_SEED;
            case SPROUT:
                return Textures.TOMATO_SPROUTS;
            case MATURE:
                return Textures.TOMATO_MATURE;
            case ROTTEN:
                return Textures.TOMATO_ROTTEN;

            default:
                return null;
        }
    }



    /**
     * Advances the biological state of the tomato.
     * GROWTH TIMINGS (Specialized for Tomato):
     * - SEED to SPROUT: 10 seconds (Standard Growth)
     * - SPROUT to MATURE: 10 seconds (Standard Growth)
     * - MATURE to ROTTEN: 60 seconds (Standard Rot Time)
     * Can speed up when it's raining
     * @param frameTime Delta time in seconds.
     */
    @Override
    public void tick(float frameTime) {
        float updatedTime;
        /** 
         * Weather Influence:
         * Growth is multiplied by the map's current growth speed (e.g., Rain effects).
        */
        if(this.getCropGrowthSpeed() == 1){
        updatedTime = this.getElapsedTime() + frameTime;
        }
        else{
            updatedTime = this.getElapsedTime() + frameTime *getCropGrowthSpeed();
        }


        /** 
         * State transition Logic
         * Thresholds are lower than the Pumpkin to reward early-game planting.
         */
        //Seed -> Sprout (25s)

        if (this.elapsedTime >= 25 && this.getCropState() == CropStates.SEED) {
            this.setCropState(CropStates.SPROUT);
            this.elapsedTime = 0;
        } 
        //Sprout -> Mature (25s)
        else if (this.elapsedTime >= 25 && this.getCropState() == CropStates.SPROUT) {
            this.setCropState(CropStates.MATURE);
            this.elapsedTime = 0;
        }
        //Mature -> Rotten (60s) 
        else if (this.elapsedTime >= 60 && this.getCropState() == CropStates.MATURE) {
            this.setCropState(CropStates.ROTTEN);
        }
    }

}
