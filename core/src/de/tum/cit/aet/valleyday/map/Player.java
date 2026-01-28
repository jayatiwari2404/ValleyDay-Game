package de.tum.cit.aet.valleyday.map;

import java.util.Iterator;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.audio.SoundEffects;
import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents the player character in the game.
 * The player has a hitbox, so it can collide with other objects in the game.
 * Uses a dynamic Box2D circular hitbox for smooth navigation, 0.6 wide hitbox can 
 * fit between 2 square hitbox obstacles.
 * Manages inventory flags (Shovel) and action buffers (Debris removal)
 * 
 */
public class Player extends MoveableObject implements Drawable {

    /**
     * Interaction flags
     * 
    */
    // flag for "wants to remove Debris"
    private boolean wantsToRemoveDebris = false;

    // flag for "wants to shoo wildlifeVisitor"
    private boolean wantsToShooWildlifeVisitor = false;

    // flag for if the player already has a shovel
    private boolean hasShovel = false;

    // flag for "player wants to plant/harvest a crop"
    private boolean wantsToPlantOrHarvestCrop = false;



    /** 
     * GAME STATE FLAGS 
     * 
    */
    // flag for "player has been touched by a wildlife visitor"
    private boolean wildlifeTouchesPlayer = false;

    // flag for "player has been killed by the demogorgan "
    private boolean DemogorganTouchesPlayer = false;

    // flag for "ran out of time"
    private boolean ranOutOfTime = false;

    // flag for "player has won the game"
    private boolean hasWonTheGame = false;

    // flag for "timeOver"
    private boolean timeOver = false;



    /**
     *  GAME SETTINGS AND STATS
     * 
    */
    // time until sunset
    private float sunsetCountdown = 260;

    // number of watering cans collected
    private int counterWateringCans = 0;

    // number of fertilizers collected
    private int counterFertilizers = 0;

    // Harvest quota
    private int harvestQuota = 2;

    // number of crops harvested
    private int numOfCropsHarvested = 0;

    /**
     * Total time elapsed since the game started. We use this for calculating the
     * player movement and animating it.
     */
    private float elapsedTime;

    /**
     * The Box2D hitbox of the player, used for position and collision detection.
     */
    private final Body hitbox;

    // Constant Speed: 5
    private final float speed = 5.0f;


    
    /**
     * ANIMATION TIMERS 
     * 
    */
    // is stationary flag
    private boolean stationary = true;

    // timers for stable shoo animation
    private float shooTimer = 0.0f;
    private static final float SHOO_DURATION = 0.5f;

    // Timers for stable shovel animation
    private float shovelTimer = 0.0f;
    private static final float SHOVEL_DURATION = 0.5f;

    // Stores the direction that the player character is currently facing;
    // predefined at Down/South so the game starts with the player facing south.
    private Vector2 facingDirection = new Vector2(0, -1);

    //Accumulator for how long the 'D' key has been continuously pressed.
    private float dKeyPressed = 0.0f;




    /**
     * Initializes the player with a dynamic physics body.
     * @param world The Box2D world context.
     * @param x Initial grid X position.
     * @param y Initial grid Y position.
     */
    // Constructor
    public Player(World world, float x, float y) {
        super(world, x, y);
        this.hitbox = createHitbox(world, x, y);
    }


    /**  
     * Time taken to remove debris: 
     * @return 1.0f seconds without shovel and 0.5f with shovel 
    */
    public float getDebrisRemovalTime() {
        // return this.hasShovel() ? 0.1f: 1.0f;
        if (this.hasShovel == true) {
            return 0.5f;
        } else {
            return 1.0f;
        }
    }

    /**
     * Creates a Box2D body for the player.
     * This is what the physics engine uses to move the player around and detect
     * collisions with other bodies.
     * uses a circular shape to avoid the corner catch issue of square hitboxes.
     * 
     * @param world  The Box2D world to add the body to.
     * @param startX The initial X position.
     * @param startY The initial Y position.
     * @return The created body.
     */

    @Override
    protected Body createHitbox(World world, float startX, float startY) {
        // BodyDef is like a blueprint for the movement properties of the body.
        BodyDef bodyDef = new BodyDef();
        // Dynamic bodies are affected by forces and collisions.
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        // Set the initial position of the body.
        bodyDef.position.set(startX, startY);
        // Create the body in the world using the body definition.
        Body body = world.createBody(bodyDef);
        // Now we need to give the body a shape so the physics engine knows how to
        // collide with it.
        // We'll use a circle shape for the player.
        CircleShape circle = new CircleShape();
        // Give the circle a radius of 0.3 tiles (the player is 0.6 tiles wide).
        circle.setRadius(0.3f);
        // Attach the shape to the body as a fixture.
        // Bodies can have multiple fixtures, but we only need one for the player.
        body.createFixture(circle, 1.0f);
        // We're done with the shape, so we should dispose of it to free up memory.
        circle.dispose();
        // Set the player as the user data of the body so we can look up the player from
        // the body later.
        body.setUserData(this);
        return body;
    }

    /**
     * Move the player around in a circle by updating the linear velocity of its
     * hitbox every frame.
     * This doesn't actually move the player, but it tells the physics engine how
     * the player should move next frame.
     * 
     * @param frameTime the time since the last frame.
     */
    // change to reflect input; ifanvaengfnael;mfg;laegntilaengilae;gmangklaegnklae
    // we need to pass the GameMap as a parameter
    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        // Make the player move in a circle with radius 2 tiles
        // You can change this to make the player move differently, e.g. in response to
        // user input.
        // See Gdx.input.isKeyPressed() for keyboard input
        /*
         * float xVelocity = (float) Math.sin(this.elapsedTime) * 2;
         * float yVelocity = (float) Math.cos(this.elapsedTime) * 2;
         * this.hitbox.setLinearVelocity(xVelocity, yVelocity);
         */


        
        /*
         * Implement user control of Player:
         * represent direction as a unit vector. Use this same variable
         * for both animations and physics math, and facing direction.
         * NORTH: (0, 1)
         * SOUTH: (0, -1)
         * EAST: (1, 0)
         * WEST: (-1, 0)
         */

        /*
         * using primitive floats instead of Vector objects optimizes the game as the
         * java garbage collector doesn't have to create, track, and clean up the Vector
         * objects
         * 60 times per second.
         */
        float xVector = 0;
        float yVector = 0;

        /** 
         * Bonus task: Diagonal movement:
         * 
        */
        //Northeast
        if (Gdx.input.isKeyPressed(Input.Keys.UP) && Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            xVector = (float) (speed * (1/Math.sqrt(2)));
            yVector = (float) (speed * (1/Math.sqrt(2)));
            this.facingDirection.set(1,0);
        }

        //Southeast
        else if (Gdx.input.isKeyPressed(Input.Keys.DOWN) && Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            xVector = (float) (speed * (1/Math.sqrt(2)));
            yVector = (float) (-speed * (1/Math.sqrt(2)));
            this.facingDirection.set(1, 0);
        }

        //Southwest
        else if (Gdx.input.isKeyPressed(Input.Keys.DOWN) && Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            xVector = (float) (-speed * (1/Math.sqrt(2)));
            yVector = (float) (-speed * (1/Math.sqrt(2)));
            this.facingDirection.set(-1, 0);
        }

        //Northwest
        else if (Gdx.input.isKeyPressed(Input.Keys.UP) && Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            xVector = (float) (-speed * (1/Math.sqrt(2)));
            yVector = (float) (speed * (1/Math.sqrt(2)));
            this.facingDirection.set(-1, 0);
        }
        

        // handle basic movement
        // north
        else if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            yVector = speed;
            this.facingDirection.set(0, 1);
        }

        // south
        else if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            yVector = -speed;
            this.facingDirection.set(0, -1);
        }

        // east
        else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            xVector = speed;
            this.facingDirection.set(1, 0);
        }

        // west
        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            xVector = -speed;
            this.facingDirection.set(-1, 0);
        }

        //Determine stationary state for animation logic;
        if (xVector == 0 && yVector == 0) {
            setStationary(true);
        } else {
            setStationary(false);
        }

        // apply movement to the physics body using calculating vectors
        this.hitbox.setLinearVelocity(xVector, yVector);

        /** 
         * Handles holding 'D' for debris clearing
         * 
         */
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            this.dKeyPressed += frameTime;
            this.shovelTimer = SHOVEL_DURATION;

            // Check if the key has been held long enough
            if (this.dKeyPressed >= this.getDebrisRemovalTime()) {
                this.wantsToRemoveDebris = true;
                // reset time after removal of debris
                this.dKeyPressed = 0.0f;
            }
        } else {
            // Reset timer when key is released
            this.dKeyPressed = 0.0f;
        }

        /*
         * set wantsToShooWildlifeVisitor flag to true when player presses s key.
         * set shooTimer equals to Shoo_duration so that shooing animation is not
         * overrided before it completes
         * 
         * set shovelTimer equals to Shovel_duration so that shoveling animation is not
         * overrided before it completes
         */
        if (this.shooTimer > 0) {
            this.shooTimer -= frameTime;
        }
        if (this.shovelTimer > 0) {
            this.shovelTimer -= frameTime;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            this.shooTimer = SHOO_DURATION;
            this.setWantsToShooWildlifeVisitor(true);
        }

        /*
         * used IsKeyjustPressed to avoid replanting immedietely after harvesting a
         * crop.
         */
        if (Gdx.input.isKeyJustPressed(Input.Keys.A)) {
            this.setWantsToPlantOrHarvestCrop(true);
        }

        // check if elapsed time less than sunsetCountdown
        if (this.elapsedTime >= this.sunsetCountdown) {
            this.setRanOutOfTime(true);
        }
    }


    /**
     * This method acts as the visual controller for the player.
     * Determines which texture or animation frame should be rendered based on movement, 
     * direction, and action state.
     * @return The specific TextureRegion to be drawn on the current frame
    */
    @Override
    public TextureRegion getCurrentAppearance() {

        float dx = this.getFacingDirection().x;
        float dy = this.getFacingDirection().y;

        boolean isShooing = this.shooTimer > 0 ? true : false;

        /*
         * Get the frame of the walk down animation that corresponds to the current
         * time.
         * We determine the primary animation set based on the player's orientation
         * The priority within each branch is managed by the getAnimationFrame helper.
         */

        //CASE: SOUTH 
        if (dx == 0 && dy == -1) {
            /*
             * if (this.isStationary()) {
             * return Textures.PLAYER_STATIONARY_DOWN;
             * }
             * else {
             * return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
             * }
             */

            return getAnimationFrame(Animations.CHARACTER_SHOO_DOWN, Animations.CHARACTER_SHOO_DOWN_MOVING,
                    Animations.CHARACTER_WALK_DOWN, Textures.PLAYER_STATIONARY_DOWN, Animations.CHARACTER_SHOVEL_DOWN);
        }
        // NORTH
        else if (dx == 0 && dy == 1) {
            /*
             * if (this.isStationary()) {
             * return Textures.PLAYER_STATIONARY_UP;
             * }
             * else {
             * return Animations.CHARACTER_WALK_UP.getKeyFrame(this.elapsedTime, true);
             * }
             */
            return getAnimationFrame(Animations.CHARACTER_SHOO_UP, Animations.CHARACTER_SHOO_UP_MOVING,
                    Animations.CHARACTER_WALK_UP, Textures.PLAYER_STATIONARY_UP, Animations.CHARACTER_SHOVEL_UP);
        }
        // EAST
        else if (dx == 1 && dy == 0) {
            return getAnimationFrame(Animations.CHARACTER_SHOO_RIGHT, Animations.CHARACTER_SHOO_RIGHT_MOVING,
                    Animations.CHARACTER_WALK_RIGHT, Textures.PLAYER_STATIONARY_RIGHT,
                    Animations.CHARACTER_SHOVEL_RIGHT);
        }
        // WEST
        else if (dx == -1 && dy == 0) {
            return getAnimationFrame(Animations.CHARACTER_SHOO_LEFT, Animations.CHARACTER_SHOO_LEFT_MOVING,
                    Animations.CHARACTER_WALK_LEFT, Textures.PLAYER_STATIONARY_LEFT, Animations.CHARACTER_SHOVEL_LEFT);
        } 
        //DEFAULT
        //Returns the downward walking animation to prevent rendering null textures.
        else {
            return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
        }
    }

    /*
     * Helper method for player movement animations
     * Prioritizes actions (Shooing/Shoveling) over movement.
     * @param shooAnimation The animation for scaring wildlife while standing still.
     * @param shooMoveAnimation The animation for scaring wildlife while moving.
     * @param walkAnimation The standard directional walking loop.
     * @param idleTexture The static texture used when the player is not moving.
     * @param shovelAnimation The specific digging animation for debris/farming.
     * @return The prioritized TextureRegion.
     */
    public TextureRegion getAnimationFrame(Animation<TextureRegion> shooAnimation,
            Animation<TextureRegion> shooMoveAnimation, Animation<TextureRegion> walkAnimation,
            TextureRegion idleTexture, Animation<TextureRegion> shovelAnimation) {
        // animations for when player is shooing, timer added so the animations are not
        // overriden on next frame
        /**
         * PRIORITY 1: SHOOING (S-Key Action)
         * If the shooTimer is active, we display the shooing frames.
         * We check the 'stationary' flag to decide between the standing or walking shoo animations.
        */
        if (this.shooTimer > 0) {
            float localShooTime = SHOO_DURATION - shooTimer;
            return (!this.isStationary() ? shooMoveAnimation : shooAnimation).getKeyFrame(localShooTime, false);
        }
        /**
         * PRIORITY 2: SHOVELING (D-Key Action)
         * If the shovelTimer is active, we override the movement animation to show the digging action.
        */
        if (this.shovelTimer > 0) {
            float localShovelTime = SHOVEL_DURATION - shovelTimer;
            return shovelAnimation.getKeyFrame(localShovelTime, false);
        }
        /** 
         *  animations for when player is moving 
        */
        if (!this.isStationary()) {
            return walkAnimation.getKeyFrame(this.elapsedTime, true);
        }
        // animations for when Player is stationary. (simple directional texture)
        return idleTexture;
    }





    /* -- GETTERS AND SETTERS -- */
    
    @Override
    public float getX() {
        // The x-coordinate of the player is the x-coordinate of the hitbox (this can
        // change every frame).
        return hitbox.getPosition().x;
    }

    @Override
    public float getY() {
        // The y-coordinate of the player is the y-coordinate of the hitbox (this can
        // change every frame).
        return hitbox.getPosition().y;
    }

    public void setdKeyPressed(float dKeyPressed) {
        this.dKeyPressed = dKeyPressed;
    }

    public boolean WantsToRemoveDebris() {
        return wantsToRemoveDebris;
    }

    public boolean WantsToShooWildlifeVisitor() {
        return wantsToShooWildlifeVisitor;
    }

    public void setDemogorganTouchesPlayer(boolean demogorganTouchesPlayer) {
        DemogorganTouchesPlayer = demogorganTouchesPlayer;
    }

    public void setWantsToRemoveDebris(boolean wantsToRemoveDebris) {
        this.wantsToRemoveDebris = wantsToRemoveDebris;
    }

    public void setWantsToShooWildlifeVisitor(boolean wantsToShooWildlifeVisitor) {
        this.wantsToShooWildlifeVisitor = wantsToShooWildlifeVisitor;
    }

    public boolean isWantsToPlantOrHarvestCrop() {
        return wantsToPlantOrHarvestCrop;
    }

    public void setWantsToPlantOrHarvestCrop(boolean wantsToPlantOrHarvestCrop) {
        this.wantsToPlantOrHarvestCrop = wantsToPlantOrHarvestCrop;
    }

    public boolean hasShovel() {
        return this.hasShovel;
    }

    public void setHasShovel(boolean hasShovel) {
        this.hasShovel = hasShovel;
    }

    public Vector2 getFacingDirection() {
        return facingDirection;
    }

    public boolean isWildlifeTouchesPlayer() {
        return wildlifeTouchesPlayer;
    }

    public void setWildlifeTouchesPlayer(boolean wildlifeTouchesPlayer) {
        this.wildlifeTouchesPlayer = wildlifeTouchesPlayer;
    }

    public boolean isRanOutOfTime() {
        return ranOutOfTime;
    }

    public void setRanOutOfTime(boolean ranOutOfTime) {
        this.ranOutOfTime = ranOutOfTime;
    }

    public int getHarvestQuota() {
        return harvestQuota;
    }
    public void setHarvestQuota(int harvestQuota) {
        this.harvestQuota = harvestQuota;
    }

    public int getNumOfCropsHarvested() {
        return numOfCropsHarvested;
    }

    public void setNumOfCropsHarvested(int numOfCropsHarvested) {
        this.numOfCropsHarvested = numOfCropsHarvested;
    }

    public boolean isHasWonTheGame() {
        return hasWonTheGame;
    }

    public void setHasWonTheGame(boolean hasWonTheGame) {
        this.hasWonTheGame = hasWonTheGame;
    }

    public boolean isTimeOver() {
        return timeOver;
    }

    public void setTimeOver(boolean timeOver) {
        this.timeOver = timeOver;
    }

    public float getSunsetCountdown() {
        return sunsetCountdown;
    }

    public void setSunsetCountdown(float sunsetCountdown) {
        this.sunsetCountdown = sunsetCountdown;
    }

    public float getElapsedTime() {
        return elapsedTime;
    }

    public void setElapsedTime(float elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public int getCounterWateringCans() {
        return counterWateringCans;
    }

    public int getCounterFertilizers() {
        return counterFertilizers;
    }

    public boolean isStationary() {
        return stationary;
    }

    public void setStationary(boolean stationary) {
        this.stationary = stationary;
    }

    public boolean isDemogorganTouchesPlayer() {
        return DemogorganTouchesPlayer;
    }

    public float getdKeyPressed() {
        return dKeyPressed;
    }




    /* BACK TO METHODS */

    /**
     * Removes debris in front of the player and spawns any hidden collectibles.
     * This method is called when the player has held the D key for 1 second.
     * It checks the tile directly in front of the player (based on facing
     * direction),
     * removes any debris found there, and creates a collectible item if the debris
     * contained one.
     * 
     * @param map The game map containing all debris and collectibles.
     */
    public void removeDebris(GameMap map) {
        /**  first calculate the tile in front of the player 
         * We project the player's current facing unit vector onto the world grid 
         * to determine which specific tile the player is attempting to clear.
        */
        float targetX = this.getX() + facingDirection.x;
        float targetY = this.getY() + facingDirection.y;

        // now that we have a target tile infront of the player we need to check
        // if the tile contains debris or not

        Debris debrisToRemove = null;

        /**
         * LINEAR SEARCH FOR DEBRIS:
         * We iterate through the list of active debris objects on the map.
         * We check to see if a debris hitbox overlaps 
         * with our calculated target tile.
        */
        for (Debris debris : map.getDebris()) {
            // Check if debris is within 0.5 tiles of the target position (but not exactly
            // on it)
            if ((Math.abs(debris.getX() - targetX) < 0.5f && Math.abs(debris.getX() - targetX) >= 0) &&
                    (Math.abs(debris.getY() - targetY) < 0.5f && Math.abs(debris.getY() - targetY) >= 0)) {
                debrisToRemove = debris;
                break;
            }
        }

        /**  
         * If debris was found, remove it and spawn any hidden item 
        */
        if (debrisToRemove != null) {

            /**
             * Heavy debris (Rocks) require the Shovel collectible.
             * If the player lacks the shovel, the action is cancelled and logged.
             */
            if (debrisToRemove instanceof Rock && !hasShovel()) {
                Gdx.app.log("error", "Cannot break without shovel");
                return;
            } 
            /**
             * if player can break the debris
             * Remove debris from GameMap debris list and gameObjects list
             * Destroy obstacle hitbox to prevent ghost collisions
             */
            else {
                map.getDebris().remove(debrisToRemove);
                map.getGameObjects().remove(debrisToRemove);
                // Check if there was a hidden item inside
                TileType hiddenItem = debrisToRemove.getHiddenItem();
                // Destroy the debris physics body
                debrisToRemove.destroy();

                //play sound effects based on context(type of debris)
                if ((debrisToRemove) instanceof Rock) {
                    SoundEffects.ROCK.play();
                } else {
                    SoundEffects.DEBRIS.play();
                }


                /**
                 * Collectible SPAWNING:
                 * If the cleared debris contained a hidden item, we instantiate the 
                 * new Collectible at the exact same world coordinates.
                */
                if (hiddenItem != null) {

                    Collectibles collectible = null;
                    Exit exit = null;

                    switch (hiddenItem) {
                        case FERTILIZER:
                            collectible = new Fertilizer(map.getWorld(), debrisToRemove.getX(), debrisToRemove.getY());
                            break;
                        case SHOVEL:
                            collectible = new Shovel(map.getWorld(), debrisToRemove.getX(), debrisToRemove.getY());
                            break;
                        case WATERING_CAN:
                            collectible = new de.tum.cit.aet.valleyday.map.WateringCan(map.getWorld(),
                                    debrisToRemove.getX(), debrisToRemove.getY());
                            break;
                        case EXIT:
                            exit = new Exit(map.getWorld(), debrisToRemove.getX(), debrisToRemove.getY());
                            break;
                        default:
                            return;
                    }

                    // Add the collectible to the gameMap
                    if (collectible != null) {
                        map.getCollectibles().add(collectible);
                    }
                    if (exit != null) {
                        map.setExit(exit);
                        map.getGameObjects().add(exit);
                    }

                }
            }
        }

    }

    /**
     * Shoos wildlife visitors away from the farm.
     * Includes a Line-of-Sight check to ensure players cannot shoo animals 
     * through solid walls or debris.
     * @param map The current gameMap.
    */
    public void shoo(GameMap map) {
        // gets the target direction to aim in the direction the player is facing.
        float targetX = this.getX() + facingDirection.x;
        float targetY = this.getY() + facingDirection.y;

        // declare wildlifevisitor to shoo
        WildlifeVisitors shooedWildlifeVisitor = null;


        /**
         * TARGETTING LOGIC
         * find wildlifevisitor in the direction of player within 1 tile. 
        */
        for (WildlifeVisitors wildlifeVisitor : map.getWildlife()) {
            
            if ((Math.abs(targetX - wildlifeVisitor.getX()) >= 0.0f
                    && (Math.abs(targetX - wildlifeVisitor.getX()) <= 1.0f)) &&
                    (Math.abs(targetY - wildlifeVisitor.getY()) >= 0.0f
                            && (Math.abs(targetY - wildlifeVisitor.getY()) <= 1.0f))) {
                shooedWildlifeVisitor = wildlifeVisitor;
            }

        }


        /**
         * LINE OF SIGHT (LOS) check:
         * We must ensure there is no Fence or Debris in between player and wildlifeVisitor
         * This prevents scaring animals through solid gameObjects.
        */
        // flag to check if there's a debris or fence in between player and
        // shooedWildlifeVisitor
        boolean debrisExists = false;

        // distance bw player and wildlifeVisitor
        float diffX;
        float diffY;

        // if shooedWildlifeVisitor found, than check for debris/fence in between player
        // and visitor.
        for (GameObject obj : map.getGameObjects()) {
            if (shooedWildlifeVisitor != null) {
                // distance bw player and wildlifeVisitor
                diffX = Math.abs(shooedWildlifeVisitor.getX() - this.getX());
                diffY = Math.abs(shooedWildlifeVisitor.getY() - this.getY());

                if ((obj instanceof Fence || obj instanceof Debris) ) {
                    // if direction is east or west: x axis blocking
                    if (this.getFacingDirection().x != 0 && diffX > Math.abs(obj.getX() - this.getX())) {
                        // check if it has the same y (obj is in the same y direction)
                        if (Math.abs(obj.getY() - this.getY()) < 0.5) {
                            debrisExists = true;
                        }
                    }
                    // if directon is north or south: y axis blocking
                    else if (this.getFacingDirection().y != 0 && diffY > Math.abs(obj.getY() - this.getY())) {
                        // check if it has the same x (obj is in the same x direction)
                        if (Math.abs(obj.getX() - this.getX()) < 0.5) {
                            debrisExists = true;
                        }
                    }
                    // debrisExists = true;
                }
            }
        }

        /**  
         * if shooedwildLifeVisitor found, no debris blocking, and shooedwildLifeVisitor not a boss entity
         * remove the shooedwildlifevisitor from GameMap.
         * destroy the shooedwildlifevisitor from GameScreen. 
        */
        if (shooedWildlifeVisitor != null && debrisExists == false && !(shooedWildlifeVisitor instanceof Demogorgan)) {
            map.getWildlife().remove(shooedWildlifeVisitor);
            map.getGameObjects().remove(shooedWildlifeVisitor);
            shooedWildlifeVisitor.destroy();
            SoundEffects.SHOOO.play();
        }
    }




    /**
     * Iterates through uncollected items, picks them and
     * applies their unique effects to the player or
     * the world state. 
    */
    public void removeCollectible(GameMap map) {

        // initialize iterator
        Iterator<Collectibles> iterator = map.getCollectibles().iterator();

        while (iterator.hasNext()) {
            Collectibles collectible = iterator.next();

            // Only process items that have been flagged as 'collected' via the CollisionDetector
            if (collectible.isCollected()) {
                
                // cannot use instanceof in switch statement

                // CASE1: SHOVEL
                if (collectible instanceof Shovel) {
                    // if (this.hasShovel() != true) {
                    // set hasShovel to true so that time to remove debris is halved
                    // also possible to clear rocks now
                    this.setHasShovel(true);
                    Gdx.app.log("DEBUG", "Shovel logic executed. hasShovel is now: " + this.hasShovel);
                    Gdx.app.log("PLAYER_UPGRADE", "Shovel collected! New time: " + this.getDebrisRemovalTime());
                }

                //CASE 2: FERTILIZER
                else if (collectible instanceof Fertilizer) {
                    // advance CropState by 1 stage. eg(Seed -> Sprout)
                    for (Crops crop : map.getCrops()) {
                        switch (crop.getCropState()) {
                            case SEED: {
                                crop.setCropState(CropStates.SPROUT);
                                break;
                            }
                            case SPROUT: {
                                crop.setCropState(CropStates.MATURE);
                                break;
                            }
                        }
                    }
                    counterFertilizers++;
                }

                //CASE 3: WATERINGCAN
                else if (collectible instanceof WateringCan) {
                    // Restore all rotten crops to mature and reset mature crop elapsedTimer to 0;
                    for (Crops crop : map.getCrops()) {
                        if (crop.getCropState() == CropStates.ROTTEN) {
                            crop.setCropState(CropStates.MATURE);
                            crop.setElapsedTime(0);
                        } else if (crop.getCropState() == CropStates.MATURE) {
                            crop.setElapsedTime(0);
                        }
                    }
                    counterWateringCans++;
                }

                // remove from gameMap and destroy hitbox/body
                iterator.remove();
                SoundEffects.COLLECTIBLES.play();
                collectible.destroy();
            }
        }
    }



    /**
     * The primary interaction method for the agricultural system.
     * Manages a context based logic: Harvesting if a crop exists, Planting if soil is empty.
    */
    public void harvestOrPlantCrop(GameMap map) {
        // use Math.round() instead of int casting here to remove weird behaviour
        // and to snap player position to the nearest grid center.

        // x and y of the player centered to the tile
        int playerX = Math.round(this.getX());
        int playerY = Math.round(this.getY());

        int targetX = Math.round(playerX + facingDirection.x);
        int targetY = Math.round(playerY + facingDirection.y);

        GameObject found = null;

        // search through gameObjects list to see if tile is empty or if an objects alr
        // exists here
        for (GameObject gameObject : map.getGameObjects()) {
            if (gameObject.getX() == targetX && gameObject.getY() == targetY) {
                found = gameObject;
                break;
            }
        }

        // BRANCH A: HARVEST LOGIC
        if (found != null && found instanceof Crops) {
            // check if crop found at target coordinate is mature
            Crops cropFound = (Crops) found;
            if (cropFound.getCropState() == CropStates.MATURE) {
                // harvest procedure
                map.getGameObjects().remove(cropFound);
                SoundEffects.HARVEST.play();
                map.getCrops().remove(cropFound);
                found.destroy();
                numOfCropsHarvested += cropFound.getHarvestScore();
                return;
                // implement quota
            }
        }
        /**
         * BRANCH B: PLANT LOGIC
         * target tile is empty, we can plant a seed. 
         * We roll a random float to decide which specific crop to plant.
        */
         else if (found == null) {
            float random = MathUtils.random();
            Crops crop;
            if(random < 0.05){
                crop = new GoldenCrop(map.getWorld(), targetX, targetY);
            }
            else if (random < 0.2) {
                 crop = new Pumpkin(map.getWorld(), targetX, targetY);
            }
            else if(random >= 0.2 && random < 0.4){
                crop = new Tomato(map.getWorld(), targetX, targetY);

            }
            else if(random >= 0.4 && random < 0.6){
                crop = new Potatoes(map.getWorld(), targetX, targetY);
            }
            else if (random >= 0.6 && random < 0.8) {
                crop = new CornPlant(map.getWorld(), targetX, targetY);
            }
            else {
                 crop = new Crops(map.getWorld(), targetX, targetY);
            }
            SoundEffects.PLANT.play();
            
            map.getCrops().add(crop);
            map.getGameObjects().add(crop);
            
        }
        }
    

    /**
     * Calculates the player's final score based on surplus harvest and time remaining.
     * @return The final integer score.
     */
    public int scoringSystem(){
        int eachCropPoint = 400;
        int eachExtraSec = 200;
        int cropHarvestingScore;
        int timeScore;
        int finalScore;

        // Points awarded for harvesting more than the required quota
        cropHarvestingScore = (this.numOfCropsHarvested - this.harvestQuota) * eachCropPoint;
        // Points awarded for speed (remaining time until sunset)
        timeScore = (int) (this.sunsetCountdown - this.elapsedTime) * eachExtraSec;
        // final score 
        finalScore = cropHarvestingScore + timeScore;
        
        return finalScore;
        }


    /**
     * Evaluates the player's final performance and returns a graphical badge.
     * @return The TextureRegion for Bronze, Silver, or Gold badges.
    */
    public TextureRegion badgesSystem(){
        int difference = this.numOfCropsHarvested - this.harvestQuota;
        if(this.scoringSystem() <= 35000){
            return Textures.BADGES_BRONZE;
        }
        else if(this.scoringSystem() > 35000 && this.scoringSystem() <= 50000){
            return Textures.BADGES_SILVER;
        }
        else {
            return Textures.BADGES_GOLD;
        }
    }
    }
