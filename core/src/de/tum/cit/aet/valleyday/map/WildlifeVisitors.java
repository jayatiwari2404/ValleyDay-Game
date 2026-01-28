package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.audio.SoundEffects;

/**
 * WildlifeVisitors serves as the base class for non-player entities with autonomous movement.
 * Implements a simple "Wander" behavior using randomized velocities and timers.
 * It implements a state-based movement system including wandering, crop targeting, 
 * and avoidance (Scarecrow).
 * Behavior outline:
 * 1. Avoidance: If a Scarecrow is nearby, flee in the opposite direction.
 * 2. Targeting: If a mature crop is within detection range and safe, move toward it.
 * 3. Wandering: If idle, move in randomized directions to simulate natural behavior.
 */
public abstract class WildlifeVisitors extends MoveableObject {

    /** 
     * track of the total time the animal has existed
     * used for animations
    */
    private float elapsedTime;

    /** 
     * Countdown timer that dictates when the entity should re-evaluate its direction.
     * When it hits zero, the animal decides to change direction or stop.
     * used in random movement to a natural flow.
     */
    private float movementTimer;

    /** 
     * The uniform movement speed for wildlife entities. 
    */
    private final float speed = 1.0f;

    /** 
     * Flag indicating if the entity is currently in a walking state for animation. 
    */
    private boolean walking = false;

    /**
     * Flag used to signal that the animal has successfully reached and begun eating a crop.
     */
    private boolean destroyCrop = false;

    /** 
     * Timer to lock the animal in place while the "eating" animation/logic occurs. 
     * stop any action from overriding the eating animation before it's finished.
    */
    private float destroyCropTimer = 0.0f;

    /** 
     * Total duration required for an animal to fully complete the
     * destroy crop animation.
     * Total duration required for an animal to successfully consume a crop.
    */
    private static final float DESTROY_CROP_DURATION = 0.5f;

    /** 
     * The world-space coordinates of the specific crop being targeted by the AI. 
    */
    private Vector2 targetCrop = new Vector2();

    


    /**
     * Constructs a wildlife entity and initializes its AI timers.
     * @param world The Box2D physics world context.
     * @param x     The horizontal spawn coordinate.
     * @param y     The vertical spawn coordinate.
     */
    public WildlifeVisitors(World world, float x, float y) {
        super(world, x, y);
        this.elapsedTime = 0.0f;
        this.movementTimer = 0.0f;
    }



    /**
     * Updates the AI state and physics velocity every frame.
     * @param frameTime Delta time in seconds.
    */
    @Override
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        //movementTimer tracking amount of time since last change of direction
        this.movementTimer -= frameTime;

        
        /**
         * STATE A: IDLE WANDERING
         * If no target crop exists and the timer expires, pick a new random direction.
         * Includes a weightage check to allow for "rest" periods (standing still).
         */
        if (this.movementTimer <= 0 && this.targetCrop.x == 0 && this.targetCrop.y == 0) {
            float weightage = MathUtils.random();
            if (weightage > 0.2) {
                // Generate a randomized velocity vector (directional only since speed will be applied later )
                float xVelocity = MathUtils.random(-1f, 1f);
                float yVelocity = MathUtils.random(-1f, 1f);

                this.hitbox.setLinearVelocity(xVelocity, yVelocity);
                this.setWalking(true);

                //change directions every 1 to 4 seconds 
                //random duration maintain movement for before changing direction
                this.movementTimer = MathUtils.random(1f, 4f);
            }
            else {
                //20% chance to pause movement and rest between 1 and 4 seconds for
                //realistic movement behavior
                this.hitbox.setLinearVelocity(0f,0f);
                this.setWalking(false);
                this.movementTimer = MathUtils.random(1f, 4f);
            }
        }

        /**
         * STATE B: ACTIVE TARGETING
         * If a target crop coordinate is set, calculate the vector needed 
         * to move the entity toward that tile.
         */
        //move towards the targetCrop
        if (targetCrop.x != 0 && targetCrop.y != 0) {

            // If animal is to the left of crop, move right (+1). If to the right, move left (-1).
            float xVelocity = (this.getX() - targetCrop.x < 0 ? 1: -1)*speed;
            // If animal is below crop, move up (+1). If above, move down (-1).
            float yVelocity = (this.getY() - targetCrop.y < 0 ? 1: -1)*speed;

            this.hitbox.setLinearVelocity(xVelocity, yVelocity);
        }
        
        
        /**
         * STATE C: CROP DESTRUCTION
         * When the 'destroyCrop' flag is toggled, the animal stops moving 
         * to simulate the time taken to eat the crop and play the corresponding
         * animation.
        */
        if (this.destroyCrop == true) {
            this.destroyCropTimer = DESTROY_CROP_DURATION;
            SoundEffects.HARVEST.play();
            this.destroyCrop = false;
        }
        //Wildlife destroy crop timer
        if (this.destroyCropTimer > 0) {
            //countdown
            this.destroyCropTimer -= frameTime;
            //Force velocity to zero during the interaction
            this.hitbox.setLinearVelocity(0f, 0f);
        }
    }



    /**
     * AI PERCEPTION SYSTEM:
     * Scans the world for threats (Scarecrows) and opportunities (Mature Crops).
     * This method handles the high-level decision making for the entity.
     * @param map The GameMap used to query other entity positions.
    */
    //Method for intelligiant wildlife behaviour (bonus)
    public void getMovementDirection(GameMap map) {

        /**
         * SENSOR 1: THREAT DETECTION
         * If a Scarecrow is within a 3-tile radius, the animal panics 
         * and flees in the opposite direction, abandoning its current target.
         */
        //Check if close to scare crow
        if (map.getScareCrow() != null && getEDistance(this, map.getScareCrow()) < 3) {
            float runX = ((this.getX() - map.getScareCrow().getX() < 0) ? -1 : 1)*speed;
            float runY = ((this.getY() - map.getScareCrow().getY() < 0) ? -1 : 1)*speed;
            this.hitbox.setLinearVelocity(runX, runY);
            this.targetCrop.x = 0;
            this.targetCrop.y = 0;
            this.movementTimer = MathUtils.random(1f, 4f);
            return; //no targetting until wildlife is out of the ScareCrow's radius
        }


        /**
         * SENSOR 2: CROP OPPORTUNITY
         * Identify the closest mature crop that is not protected by a Scarecrow.
         */
        Crops closestCrop = null;
        float bestDistance = Float.MAX_VALUE;

        for (Crops crop: map.getCrops()) {
            if (crop.getCropState() == CropStates.MATURE) {
                //check euclidean distance. also check distance between crop and scarecrow
                float dist = getEDistance(this, crop);
                if (dist < bestDistance) {
                    // Safety check: Only target crops more than 4 tiles away from a Scarecrow or if there is no scarecrow
                    if (map.getScareCrow() == null || getEDistance(map.getScareCrow(), crop) > 4) {
                        closestCrop = crop;
                        bestDistance = dist;
                    }
                }
            }
        }

        /**
         * TARGET Locking:
         * If a suitable crop is found within a 7-tile detection radius, lock on.
         */
        if (closestCrop != null && bestDistance < 7) {
            this.targetCrop.x = closestCrop.getX();
            this.targetCrop.y = closestCrop.getY();
        }
        else {
            this.targetCrop.x = 0;
            this.targetCrop.y = 0;
        }
    }
    

    // -- GETTERS AND SETTERS -- //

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
