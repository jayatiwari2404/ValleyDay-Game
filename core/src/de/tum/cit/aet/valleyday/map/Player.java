package de.tum.cit.aet.valleyday.map;

import java.util.Iterator;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * Represents the player character in the game.
 * The player has a hitbox, so it can collide with other objects in the game.
 */
public class Player implements Drawable {   
    
    //flag for "wants to remove Debris"
    private boolean wantsToRemoveDebris = false;

    //flag for "wants to shoo wildlifeVisitor"
    private boolean wantsToShooWildlifeVisitor = false;

    //flag for if the player already has a shovel
    private boolean hasShovel = false;

    /** Total time elapsed since the game started. We use this for calculating the player movement and animating it. */
    private float elapsedTime;
    
    /** The Box2D hitbox of the player, used for position and collision detection. */
    private final Body hitbox;

    //Constant Speed: 5
    private final float speed = 5.0f;

    //Stores the direction that the player character is currently facing;
    //predefined at Down/South so the game starts with the player facing south.
    private Vector2 facingDirection = new Vector2(0, -1);

    private float dKeyPressed = 0.0f;



    public float getdKeyPressed() {
        return dKeyPressed;
    }


    //Constructor
    public Player(World world, float x, float y) {
        this.hitbox = createHitbox(world, x, y);
    }

    //Time taken to remove debris: 1.0f seconds without shovel and 0.5f with shovel
    public float getDebrisRemovalTime() {
        //return this.hasShovel() ? 0.1f: 1.0f;
        if (this.hasShovel == true) {
            return 0.5f;
        }
        else {
            return 1.0f;
        }
    }
    
    /**
     * Creates a Box2D body for the player.
     * This is what the physics engine uses to move the player around and detect collisions with other bodies.
     * @param world The Box2D world to add the body to.
     * @param startX The initial X position.
     * @param startY The initial Y position.
     * @return The created body.
     */
    private Body createHitbox(World world, float startX, float startY) {
        // BodyDef is like a blueprint for the movement properties of the body.
        BodyDef bodyDef = new BodyDef();
        // Dynamic bodies are affected by forces and collisions.
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        // Set the initial position of the body.
        bodyDef.position.set(startX, startY);
        // Create the body in the world using the body definition.
        Body body = world.createBody(bodyDef);
        // Now we need to give the body a shape so the physics engine knows how to collide with it.
        // We'll use a circle shape for the player.
        CircleShape circle = new CircleShape();
        // Give the circle a radius of 0.3 tiles (the player is 0.6 tiles wide).
        circle.setRadius(0.3f);
        // Attach the shape to the body as a fixture.
        // Bodies can have multiple fixtures, but we only need one for the player.
        body.createFixture(circle, 1.0f);
        // We're done with the shape, so we should dispose of it to free up memory.
        circle.dispose();
        // Set the player as the user data of the body so we can look up the player from the body later.
        body.setUserData(this);
        return body;
    }
    
    /**
     * Move the player around in a circle by updating the linear velocity of its hitbox every frame.
     * This doesn't actually move the player, but it tells the physics engine how the player should move next frame.
     * @param frameTime the time since the last frame.
     */

    //change to reflect input; ifanvaengfnael;mfg;laegntilaengilae;gmangklaegnklae

    //we need to pass the GameMap as a parameter 

    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
        // Make the player move in a circle with radius 2 tiles
        // You can change this to make the player move differently, e.g. in response to user input.
        // See Gdx.input.isKeyPressed() for keyboard input
        /*float xVelocity = (float) Math.sin(this.elapsedTime) * 2;
        float yVelocity = (float) Math.cos(this.elapsedTime) * 2;
        this.hitbox.setLinearVelocity(xVelocity, yVelocity);*/

        /*Implement user control of Player: 
            represent direction as a unit vector. Use this same variable
            for both animations and physics math, and facing direction.
            NORTH: (0, 1) 
            SOUTH: (0, -1)
            EAST: (1, 0)
            WEST: (-1, 0)
        */

        /* using primitive floats instead of Vector objects optimizes the game as the
        java garbage collector doesn't have to create, track, and clean up the Vector objects
        60 times per second. */
        float xVector = 0;
        float yVector = 0;


        //handle movement
        //north
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            yVector = speed; 
            this.facingDirection.set(0, 1); 
        }

        //south
        else if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            yVector = -speed;
            this.facingDirection.set(0, -1);
        }

        //east
        else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            xVector = speed;
            this.facingDirection.set(1, 0);
        }

        //west
        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            xVector = -speed;
            this.facingDirection.set(-1, 0);
        }

        //apply movement to the physics body
        this.hitbox.setLinearVelocity(xVector, yVector);

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            this.dKeyPressed += frameTime;

            // Check if the key has been held long enough
            if(this.dKeyPressed >= this.getDebrisRemovalTime()){
                this.wantsToRemoveDebris = true;
                //reset time after removal of debris
                this.dKeyPressed = 0.0f;
            }
        }
        else{
              // Reset timer when key is released
                this.dKeyPressed = 0.0f;
            }


        //set wantsToShooWildlifeVisitor flag to true when player presses s key.
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            this.setWantsToShooWildlifeVisitor(true);
        }

    }
    
    @Override
    public TextureRegion getCurrentAppearance() {
        // Get the frame of the walk down animation that corresponds to the current time.
        return Animations.CHARACTER_WALK_DOWN.getKeyFrame(this.elapsedTime, true);
    }
    
    @Override
    public float getX() {
        // The x-coordinate of the player is the x-coordinate of the hitbox (this can change every frame).
        return hitbox.getPosition().x;
    }
    
    @Override
    public float getY() {
        // The y-coordinate of the player is the y-coordinate of the hitbox (this can change every frame).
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
    
      public void setWantsToRemoveDebris(boolean wantsToRemoveDebris) {
        this.wantsToRemoveDebris = wantsToRemoveDebris;
    }

    public void setWantsToShooWildlifeVisitor(boolean wantsToShooWildlifeVisitor) {
        this.wantsToShooWildlifeVisitor = wantsToShooWildlifeVisitor;
    }

    

      public boolean hasShovel() {
        return this.hasShovel;
    }

    public void setHasShovel(boolean hasShovel) {
        this.hasShovel = hasShovel;
    }

      /**
     * Removes debris in front of the player and spawns any hidden collectibles.
     * This method is called when the player has held the D key for 1 second.
     * It checks the tile directly in front of the player (based on facing direction),
     * removes any debris found there, and creates a collectible item if the debris contained one.
     * 
     * @param map The game map containing all debris and collectibles.
     */
    public void removeDebris(GameMap map){
        //first calculate the tile in front of the player
        float targetX = this.getX() + facingDirection.x;
        float targetY = this.getY() + facingDirection.y;

        //now that we have a target tile infront of the player we need to check 
        //if the tile contains debris or not

        Debris debrisToRemove = null;
        for(Debris debris : map.getDebris()){

            // Check if debris is within 0.5 tiles of the target position (but not exactly on it)
            if ((Math.abs(debris.getX() - targetX) < 0.5f && Math.abs(debris.getX() - targetX) > 0) && 
            (Math.abs(debris.getY() - targetY) < 0.5f && Math.abs(debris.getY() - targetY) > 0)){
                debrisToRemove = debris;
                break;
            }
        }

        // If debris was found, remove it and spawn any hidden item
        if(debrisToRemove != null){
            map.getDebris().remove(debrisToRemove);

            // Check if there was a hidden item inside
            TileType hiddenItem = debrisToRemove.getHiddenItem();

            // Destroy the debris physics body
            debrisToRemove.destroy();
            if(hiddenItem != null) {

                Collectibles collectible = null;

                switch(hiddenItem){
                    case FERTILIZER:
                        collectible = new Fertilizer(map.getWorld(), debrisToRemove.getX(), debrisToRemove.getY());
                        break;
                    case SHOVEL:
                        collectible = new Shovel(map.getWorld(), debrisToRemove.getX(), debrisToRemove.getY());
                        break;
                    case WATERING_CAN:
                        collectible = new de.tum.cit.aet.valleyday.map.WateringCan(map.getWorld(), debrisToRemove.getX(), debrisToRemove.getY());
                        break;
                    default:
                        return;
                }

                // Add the collectible to the map
                map.getCollectibles().add(collectible);
            }
            
        }
    }

    public void shoo(GameMap map) {
        //gets the target direction to aim in the direction the player is facing.
        float targetX = this.getX() + facingDirection.x;
        float targetY = this.getY() + facingDirection.y;

        //declare wildlifevisitor to shoo
        WildlifeVisitors shooedWildlifeVisitor = null;

        //find wildlifevisitor in the direction of player within 1 tile.
        for (WildlifeVisitors wildlifeVisitor: map.getWildlife()) {
            /*if ((Math.abs(wildlifeVisitor.getX() - targetX) >= 0.0f && (Math.abs(wildlifeVisitor.getX() - targetX) <= 0.5f)) &&
                (Math.abs(wildlifeVisitor.getY() - targetY) >= 0.0f && Math.abs(wildlifeVisitor.getY() - targetY) <= 0.5f)) {
                    shooedWildlifeVisitor = wildlifeVisitor;
                }*/
            
            if ((Math.abs(targetX - wildlifeVisitor.getX()) >= 0.0f && (Math.abs(targetX - wildlifeVisitor.getX()) <= 1.0f)) &&
                (Math.abs(targetY - wildlifeVisitor.getY()) >= 0.0f && (Math.abs(targetY - wildlifeVisitor.getY()) <= 1.0f))) {
                    shooedWildlifeVisitor = wildlifeVisitor;
                }
        }

        //remove the shooedwildlifevisitor from GameMap.
        //destroy the shooedwildlifevisitor from GameScreen.
        if (shooedWildlifeVisitor != null) {
            map.getWildlife().remove(shooedWildlifeVisitor);
            shooedWildlifeVisitor.destroy();
        }
    }

    public void removeCollectible(GameMap map) {

        //initialize iterator
        Iterator<Collectibles> iterator = map.getCollectibles().iterator();

        while (iterator.hasNext()) {
            Collectibles collectible = iterator.next();
        
            if (collectible.isCollected()) {
                //cannot use instanceof in switch statement
                //if collectible is a shovel
                if (collectible instanceof Shovel) {
                    //if (this.hasShovel() != true) {
                        //set hasShovel to true so that time to remove debris is halved.
                        this.setHasShovel(true);
                        Gdx.app.log("DEBUG", "Shovel logic executed. hasShovel is now: " + this.hasShovel);
                        Gdx.app.log("PLAYER_UPGRADE", "Shovel collected! New time: " + this.getDebrisRemovalTime());                  
                    //}
                   
                }

                else if (collectible instanceof Fertilizer) {
                    //advance CropState by 1 stage. eg(Seed -> Sprout)


                }

                else if (collectible instanceof WateringCan) {
                    //Restore all rotten crops to mature and reset mature crop elapsedTimer to 0;

                }

                //remove from gameMap and destroy hitbox/body
                iterator.remove();
                collectible.destroy();
            }

            
        }
    }

    
  
}
