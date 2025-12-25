package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.World;

/**
 * Base class for non-player entities with autonomous movement.
 * Implements a simple "Wander" behavior using randomized velocities and timers.
 */
public abstract class WildlifeVisitors extends MoveableObject {
    private float elapsedTime;
    private float movementTimer;
    
    public WildlifeVisitors(World world, float x, float y) {
        super(world, x, y);
        this.elapsedTime = 0.0f;
        this.movementTimer = 0.0f;
    }

    @Override
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        //movementTimer tracking amount of time since last change of direction
        this.movementTimer -= frameTime;

        if (this.movementTimer <= 0) {
            float weightage = MathUtils.random(0, 1);
            if (weightage > 0.3) {
                float xVelocity = MathUtils.random(-1f, 1f);
                float yVelocity = MathUtils.random(-1f, 1f);

                this.hitbox.setLinearVelocity(xVelocity, yVelocity);

                //change directions every 1 to 5 seconds
                this.movementTimer = MathUtils.random(1f, 4f);
            }
            else {
                this.hitbox.setLinearVelocity(0f,0f);
                this.movementTimer = MathUtils.random(1f, 4f);
            }
        }    
    }

    public float getElapsedTime() {
        return this.elapsedTime;
    }

    public float getMovementTimer() {
        return this.movementTimer;
    }

    
    //implement code so that the animals have occasional breaks/rests in their movement.

}
