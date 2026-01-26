package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Exit class represents the farm gate or finish line of the level.
 * It acts as a physical sensor in the world that remains "locked" until the 
 * player meets the specific harvest requirements of the map.
 * Logic flow:
 * Initial State: Locked (Texture: EXIT_LOCKED).
 * Interaction: Detection via CollisionDetector.
 * Win Condition: If unlocked, touching this object triggers the win screen.
 * Texture changes based on whether it is locked or unlocked.
 * 
 */
public class Exit extends GameObject {

    /** 
     * Tracks whether the player has fulfilled the level requirements to exit. 
     * Flag used in collisionDetector to determine when to set wonGame flag in 
     * player to true.
    */
    private boolean unlocked = false;

    
    /**
     * Constructs the Exit object at a specific grid position.
     * * @param world The Box2D physics world.
     * @param x The horizontal grid coordinate.
     * @param y The vertical grid coordinate.
     */
    public Exit(World world, float x, float y){
        super(world, x, y);
    }


    /**
     * Creates the physics body for the Exit. 
     * It is a static sensor, meaning it doesn't block movement but detects overlap.
     * Has the same createHitbox as collectibles but cannot extend as it serves a different purpose
     * and therefore has to be a subclass of GameObjects
     * @param world  The Box2D world context.
     * @param startX Initial X coordinate.
     * @param startY Initial Y coordinate.
     * @return The configured Box2D Body.
     */
    @Override
    protected  Body createHitbox(World world, float startX, float startY){
        // Define the physics body properties
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.StaticBody;
        bodyDef.position.set(startX, startY);

        // Instantiate the body in the physics world
        Body body = world.createBody(bodyDef);


        // Define the shape of the gate (standard 1x1 tile size)
        PolygonShape polygonShape = new PolygonShape();
        polygonShape.setAsBox(0.5f, 0.5f);

        // Define the fixture properties
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.isSensor = true; // Crucial: sensor allows player to overlap the exit and so isnt blocked by it
        fixtureDef.shape = polygonShape;

        // Finalize the body and clean up resources
        body.createFixture(fixtureDef);
        polygonShape.dispose();

        // Attach this Java object to the body for the CollisionDetector to find
        body.setUserData(this);

        return body;
    }

    /**
     * Mandatory override from GameObject. 
     * The Exit does not require frame-by-frame internal logic updates.
     * @param frameTime Time elapsed since last frame.
     */
    @Override
    public void tick(float frameTime){
        // Not needed
    };

    /**
     * Selects the texture based on whether the exit conditions are met.
     * @return The texture region for the locked or unlocked gate.
     */
    @Override
    public TextureRegion getCurrentAppearance(){
        if (!this.isUnlocked()) {
            return Textures.EXIT_LOCKED;
        }
        else {
            return Textures.EXIT_UNLOCKED;
        }

    }


    // --- getters and Setters ---


    public boolean isUnlocked() {
        return unlocked;
    }

    public void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    };

    

}
