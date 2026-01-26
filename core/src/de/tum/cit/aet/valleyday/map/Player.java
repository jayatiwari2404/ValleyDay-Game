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
 */
public class Player extends MoveableObject implements Drawable {

    // flag for "wants to remove Debris"
    private boolean wantsToRemoveDebris = false;

    // flag for "wants to shoo wildlifeVisitor"
    private boolean wantsToShooWildlifeVisitor = false;

    // flag for if the player already has a shovel
    private boolean hasShovel = false;

    // flag for "player wants to plant/harvest a crop"
    private boolean wantsToPlantOrHarvestCrop = false;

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

    private float dKeyPressed = 0.0f;

    public float getdKeyPressed() {
        return dKeyPressed;
    }

    // Constructor
    public Player(World world, float x, float y) {
        super(world, x, y);
        this.hitbox = createHitbox(world, x, y);
    }

    // Time taken to remove debris: 1.0f seconds without shovel and 0.5f with shovel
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



        /*Bonus task: Diagonal movement:  */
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

        if (xVector == 0 && yVector == 0) {
            setStationary(true);
        } else {
            setStationary(false);
        }

        // apply movement to the physics body
        this.hitbox.setLinearVelocity(xVector, yVector);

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

    @Override
    public TextureRegion getCurrentAppearance() {

        float dx = this.getFacingDirection().x;
        float dy = this.getFacingDirection().y;

        boolean isShooing = this.shooTimer > 0 ? true : false;

        /*
         * Get the frame of the walk down animation that corresponds to the current
         * time.
         * south
         */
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
        // north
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
        // east
        else if (dx == 1 && dy == 0) {
            return getAnimationFrame(Animations.CHARACTER_SHOO_RIGHT, Animations.CHARACTER_SHOO_RIGHT_MOVING,
                    Animations.CHARACTER_WALK_RIGHT, Textures.PLAYER_STATIONARY_RIGHT,
                    Animations.CHARACTER_SHOVEL_RIGHT);
        }
        // west
        else if (dx == -1 && dy == 0) {
            return getAnimationFrame(Animations.CHARACTER_SHOO_LEFT, Animations.CHARACTER_SHOO_LEFT_MOVING,
                    Animations.CHARACTER_WALK_LEFT, Textures.PLAYER_STATIONARY_LEFT, Animations.CHARACTER_SHOVEL_LEFT);
        } else {
            return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
        }


    }

    /*
     * Helper method for player movement animations
     */
    public TextureRegion getAnimationFrame(Animation<TextureRegion> shooAnimation,
            Animation<TextureRegion> shooMoveAnimation, Animation<TextureRegion> walkAnimation,
            TextureRegion idleTexture, Animation<TextureRegion> shovelAnimation) {
        // animations for when player is shooing, timer added so the animations are not
        // overriden on next frame
        if (this.shooTimer > 0) {
            float localShooTime = SHOO_DURATION - shooTimer;
            return (!this.isStationary() ? shooMoveAnimation : shooAnimation).getKeyFrame(localShooTime, false);
        }
        if (this.shovelTimer > 0) {
            float localShovelTime = SHOVEL_DURATION - shovelTimer;
            return shovelAnimation.getKeyFrame(localShovelTime, false);
        }
        // animations for when player is moving
        if (!this.isStationary()) {
            return walkAnimation.getKeyFrame(this.elapsedTime, true);
        }
        // animations for when Player is stationary. (simple directional texture)
        return idleTexture;
    }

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
        // first calculate the tile in front of the player
        float targetX = this.getX() + facingDirection.x;
        float targetY = this.getY() + facingDirection.y;

        // now that we have a target tile infront of the player we need to check
        // if the tile contains debris or not

        Debris debrisToRemove = null;
        for (Debris debris : map.getDebris()) {

            // Check if debris is within 0.5 tiles of the target position (but not exactly
            // on it)
            if ((Math.abs(debris.getX() - targetX) < 0.5f && Math.abs(debris.getX() - targetX) >= 0) &&
                    (Math.abs(debris.getY() - targetY) < 0.5f && Math.abs(debris.getY() - targetY) >= 0)) {
                debrisToRemove = debris;
                break;
            }
        }

        // If debris was found, remove it and spawn any hidden item
        if (debrisToRemove != null) {

            if (debrisToRemove instanceof Rock && !hasShovel()) {
                Gdx.app.log("error", "Cannot break without shovel");
                return;
            } else {
                map.getDebris().remove(debrisToRemove);
                map.getGameObjects().remove(debrisToRemove);

                // Check if there was a hidden item inside
                TileType hiddenItem = debrisToRemove.getHiddenItem();

                // Destroy the debris physics body
                debrisToRemove.destroy();
                if ((debrisToRemove) instanceof Rock) {
                    SoundEffects.ROCK.play();
                } else {
                    SoundEffects.DEBRIS.play();
                }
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

                    // Add the collectible to the map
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

        /*
         * //logic to clear rocks
         * Rock rockToRemove = null;
         * for (Rock rock : map.getRocks()) {
         * 
         * // Check if debris is within 0.5 tiles of the target position (but not
         * exactly
         * // on it)
         * if ((Math.abs(rock.getX() - targetX) < 0.5f && Math.abs(rock.getX() -
         * targetX) >= 0) &&
         * (Math.abs(rock.getY() - targetY) < 0.5f && Math.abs(rock.getY() - targetY) >=
         * 0)) {
         * rockToRemove = rock;
         * break;
         * }
         * }
         * 
         * if (rockToRemove != null && hasShovel()) {
         * map.getDebris().remove(rockToRemove);
         * map.getGameObjects().remove(rockToRemove);
         * }
         */
    }

    public void shoo(GameMap map) {
        // gets the target direction to aim in the direction the player is facing.
        float targetX = this.getX() + facingDirection.x;
        float targetY = this.getY() + facingDirection.y;

        // declare wildlifevisitor to shoo
        WildlifeVisitors shooedWildlifeVisitor = null;

        // find wildlifevisitor in the direction of player within 1 tile.
        for (WildlifeVisitors wildlifeVisitor : map.getWildlife()) {
            /*
             * if ((Math.abs(wildlifeVisitor.getX() - targetX) >= 0.0f &&
             * (Math.abs(wildlifeVisitor.getX() - targetX) <= 0.5f)) &&
             * (Math.abs(wildlifeVisitor.getY() - targetY) >= 0.0f &&
             * Math.abs(wildlifeVisitor.getY() - targetY) <= 0.5f)) {
             * shooedWildlifeVisitor = wildlifeVisitor;
             * }
             */

            if ((Math.abs(targetX - wildlifeVisitor.getX()) >= 0.0f
                    && (Math.abs(targetX - wildlifeVisitor.getX()) <= 1.0f)) &&
                    (Math.abs(targetY - wildlifeVisitor.getY()) >= 0.0f
                            && (Math.abs(targetY - wildlifeVisitor.getY()) <= 1.0f))) {
                shooedWildlifeVisitor = wildlifeVisitor;
            }

        }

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

                //
                if ((obj instanceof Fence || obj instanceof Debris) /*
                                                                     * && diffX > Math.abs(obj.getX() - this.getX()) &&
                                                                     * diffY > Math.abs(obj.getY() - this.getY())
                                                                     */) {
                    // if direction is east or west
                    if (this.getFacingDirection().x != 0 && diffX > Math.abs(obj.getX() - this.getX())) {
                        // check if it has the same y (obj is in the same y direction)
                        if (Math.abs(obj.getY() - this.getY()) < 0.5) {
                            debrisExists = true;
                        }
                    }
                    // if directon is north or south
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

        // remove the shooedwildlifevisitor from GameMap.
        // destroy the shooedwildlifevisitor from GameScreen.
        if (shooedWildlifeVisitor != null && debrisExists == false && !(shooedWildlifeVisitor instanceof Demogorgan)) {
            map.getWildlife().remove(shooedWildlifeVisitor);
            map.getGameObjects().remove(shooedWildlifeVisitor);
            shooedWildlifeVisitor.destroy();
            SoundEffects.SHOOO.play();
        }
    }

    public void removeCollectible(GameMap map) {

        // initialize iterator
        Iterator<Collectibles> iterator = map.getCollectibles().iterator();

        while (iterator.hasNext()) {
            Collectibles collectible = iterator.next();

            if (collectible.isCollected()) {
                // cannot use instanceof in switch statement
                // if collectible is a shovel
                if (collectible instanceof Shovel) {
                    // if (this.hasShovel() != true) {
                    // set hasShovel to true so that time to remove debris is halved.
                    this.setHasShovel(true);
                    Gdx.app.log("DEBUG", "Shovel logic executed. hasShovel is now: " + this.hasShovel);
                    Gdx.app.log("PLAYER_UPGRADE", "Shovel collected! New time: " + this.getDebrisRemovalTime());
                    // }
                }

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

    public void harvestOrPlantCrop(GameMap map) {
        // use Math.round() instead of int casting here to remove weird behaviour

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

        // check for harvest crop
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
        // target tile is empty, we can plant a seed.
        else if (found == null) {
            float random = MathUtils.random();
            Crops crop;
            if (random < 0.3) {
                 crop = new Pumpkin(map.getWorld(), targetX, targetY);
            }
            else if(random >= 0.3 && random < 0.6){
                crop = new Tomato(map.getWorld(), targetX, targetY);

            }
            else {
                 crop = new Crops(map.getWorld(), targetX, targetY);
            }
            SoundEffects.PLANT.play();
            
            map.getCrops().add(crop);
            map.getGameObjects().add(crop);
            
        }
    }

    public int scoringSystem(){
        int eachCropPoint = 100;
        int eachExtraSec = 200;
        int cropHarvestingScore;
        int timeScore;
        int finalScore;

        cropHarvestingScore = (this.numOfCropsHarvested - this.harvestQuota) * eachCropPoint;
        timeScore = (int) (this.sunsetCountdown - this.elapsedTime) * eachExtraSec;
        finalScore = cropHarvestingScore + timeScore;
        
        return finalScore;
        }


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
