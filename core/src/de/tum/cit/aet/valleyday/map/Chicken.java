package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Chicken class represents a specific type of WildlifeVisitor.
 * It has unique animations for wandering behavior and crop destruction logic.
 * This class extends the base WildlifeVisitors with specific textures for chickens.
 */
public class Chicken extends WildlifeVisitors{
    /**
     * Constructs a new Chicken at the specified coordinates.
     * @param world The Box2D world where the physics body will be created.
     * @param x     The initial X-coordinate in tile units.
     * @param y     The initial Y-coordinate in tile units.
     */
    public Chicken(World world, float x, float y) {
        super(world, x, y);
    }


    /**
     * Determines the current graphics of the chicken based on its state.
     * It prioritizes the crop-destruction animation over the walking or idle textures.
     * * @return The TextureRegion corresponding to the chicken's current action.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        // Get the frame of the walk down animation that corresponds to the current time.

        //handle crop destruction animation
        float localDestroyCropTime = getDestroyCropDuration() - this.getDestroyCropTimer();
        if (this.getDestroyCropTimer() > 0){
            return Animations.CHICKEN_DESTROY_CROP.getKeyFrame(localDestroyCropTime, false);
        }


        // Get the frame of the walk down animation that corresponds to the current time.
        if (this.isWalking()) {
            return Animations.CHICKEN_WALKING_RIGHT.getKeyFrame(this.getElapsedTime(), true);
        }

        // Default: Return idle static texture
        return Textures.CHICKEN;

    }
}
