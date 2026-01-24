package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Textures;

/** Specific implementation of a WildlifeVisitor representing a Chicken. */
public class Chicken extends WildlifeVisitors{
    
    public Chicken(World world, float x, float y) {
        super(world, x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        // Get the frame of the walk down animation that corresponds to the current time.

        //maybe change to best practice
        float localDestroyCropTime = getDestroyCropDuration() - this.getDestroyCropTimer();
        if (this.getDestroyCropTimer() > 0){
            return Animations.CHICKEN_DESTROY_CROP.getKeyFrame(localDestroyCropTime, false);
        }


        // Get the frame of the walk down animation that corresponds to the current time.
        if (this.isWalking()) {
            return Animations.CHICKEN_WALKING_RIGHT.getKeyFrame(this.getElapsedTime(), true);
        }

        return Textures.CHICKEN;

    }
}
