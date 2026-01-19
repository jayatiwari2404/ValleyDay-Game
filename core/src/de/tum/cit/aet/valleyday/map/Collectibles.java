package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

/**
 * Abstract base class for all collectible items in the game.
 * Collectibles are items that the player can pick up, such as tools (Shovel,
 * WateringCan) and resources (Fertilizer).
 * Each collectible has a physics body that acts as a sensor to detect when the
 * player walks over it.
 */
public abstract class Collectibles extends GameObject {


    //collected flag set to true when contact between player and collectible.
    private boolean collected = false;

    public boolean isCollected() {
        return collected;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }


    /**
     * Constructor for a collectible item.
     * Creates a collectible at the specified position in the game world.
     * 
     * @param world The Box2D world to add the collectible to.
     * @param x     The X position of the collectible in tile coordinates.
     * @param y     The Y position of the collectible in tile coordinates.
     */
    public Collectibles(World world, float x, float y) {
        super(world, x, y);
    }

    /**
     * Creates a Box2D body for the collectible.
     * The body is a static sensor that detects collisions without blocking
     * movement.
     * This allows the player to walk over collectibles and pick them up.
     * 
     * @param world  The Box2D world to add the body to.
     * @param startX The initial X position of the hitbox.
     * @param startY The initial Y position of the hitbox.
     * @return The created physics body.
     */
    protected Body createHitbox(World world, float startX, float startY) {
        // Create a body definition
        BodyDef bodyDef = new BodyDef();

        // Static bodies don't move and aren't affected by forces
        bodyDef.type = BodyDef.BodyType.StaticBody;
        bodyDef.position.set(startX, startY);

        Body body = world.createBody(bodyDef);

        // Create a square shape for the collectible's hitbox to fit a 1x1 tile
        PolygonShape polygon = new PolygonShape();

        // Set the shape to be a 1x1 tile box (0.5f extends from center in each
        // direction)
        polygon.setAsBox(0.5f, 0.5f);

        // Create a fixture definition to attach the shape to the body
        // this is necessary in order to set isSensor to true so that player can pass
        // through or interact
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = polygon;
        fixtureDef.isSensor = true;

        // Attach the fixture to the body
        body.createFixture(fixtureDef);

        // Dispose of the shape to free up memory
        polygon.dispose();

        return body;

    }

}
