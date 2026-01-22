package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

/**
 * Base class for non-player entities with autonomous movement.
 * Implements a simple "Wander" behavior using randomized velocities and timers.
 */
public abstract class WildlifeVisitors extends MoveableObject {

    //track of the total time the animal has existed
    private float elapsedTime;

    //A countdown. When it hits zero, the animal decides to change direction or stop.
    private float movementTimer;
    private final float speed = 1.0f;

    private boolean walking = false;
    private boolean destroyCrop = false;

    private float destroyCropTimer = 0.0f;
    private static final float DESTROY_CROP_DURATION = 0.5f;

    private Vector2 targetCrop = new Vector2();
    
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

        if (this.movementTimer <= 0 && this.targetCrop.x == 0 && this.targetCrop.y == 0) {
            float weightage = MathUtils.random();
            if (weightage > 0.2) {
                float xVelocity = MathUtils.random(-1f, 1f);
                float yVelocity = MathUtils.random(-1f, 1f);

                this.hitbox.setLinearVelocity(xVelocity, yVelocity);
                this.setWalking(true);

                //change directions every 1 to 5 seconds
                this.movementTimer = MathUtils.random(1f, 4f);
            }
            else {
                this.hitbox.setLinearVelocity(0f,0f);
                this.setWalking(false);
                this.movementTimer = MathUtils.random(1f, 4f);
            }
        }

        //move towards the targetCrop
        if (targetCrop.x != 0 && targetCrop.y != 0) {

            // If animal is to the left of crop, move right (+1). If to the right, move left (-1).
            float xVelocity = (this.getX() - targetCrop.x < 0 ? 1: -1)*speed;
            // If animal is below crop, move up (+1). If above, move down (-1).
            float yVelocity = (this.getY() - targetCrop.y < 0 ? 1: -1)*speed;

            this.hitbox.setLinearVelocity(xVelocity, yVelocity);
        }
        
        
        if (this.destroyCrop == true) {
            this.destroyCropTimer = DESTROY_CROP_DURATION;
            this.destroyCrop = false;
        }
        //Wildlife destroy crop timer, currently relevant for chickens only
        if (this.destroyCropTimer > 0) {
            //countdown
            this.destroyCropTimer -= frameTime;
            this.hitbox.setLinearVelocity(0f, 0f);
        }
    }

    //Method for intelligiant wildlife behaviour (bonus)
    public void getMovementDirection(GameMap map) {

        //Check if close to scare crow
        if (map.getScareCrow() != null && getEDistance(this, map.getScareCrow()) < 3) {
            float runX = ((this.getX() - map.getScareCrow().getX() < 0) ? -1 : 1)*speed;
            float runY = ((this.getY() - map.getScareCrow().getY() < 0) ? -1 : 1)*speed;
            this.hitbox.setLinearVelocity(runX, runY);
            this.targetCrop.x = 0;
            this.targetCrop.y = 0;
            this.movementTimer = MathUtils.random(1f, 4f);
            return;
        }


        Crops closestCrop = null;
        float bestDistance = Float.MAX_VALUE;

        for (Crops crop: map.getCrops()) {
            if (crop.getCropState() == CropStates.MATURE) {
                //check euclidean distance. also check distance between crop and scarecrow
                if (getEDistance(this, crop) < bestDistance) {
                    if (map.getScareCrow() != null && getEDistance(map.getScareCrow(), crop) > 4) {
                        closestCrop = crop;
                        bestDistance = getEDistance(this, crop);
                    }
                }
            }
        }

        if (closestCrop != null && bestDistance < 7) {
            this.targetCrop.x = closestCrop.getX();
            this.targetCrop.y = closestCrop.getY();
        }
        else {
            this.targetCrop.x = 0;
            this.targetCrop.y = 0;
        }
    }
    

    public float getElapsedTime() {
        return this.elapsedTime;
    }

    public float getMovementTimer() {
        return this.movementTimer;
    }

    public boolean isWalking() {
        return walking;
    }

    public void setWalking(boolean walking) {
        this.walking = walking;
    }

    public boolean isDestroyCrop() {
        return destroyCrop;
    }

    public void setDestroyCrop(boolean destroyCrop) {
        this.destroyCrop = destroyCrop;
    }

    public float getDestroyCropTimer() {
        return destroyCropTimer;
    }

    public static float getDestroyCropDuration() {
        return DESTROY_CROP_DURATION;
    }
    
    //implement code so that the animals have occasional breaks/rests in their movement.

}
