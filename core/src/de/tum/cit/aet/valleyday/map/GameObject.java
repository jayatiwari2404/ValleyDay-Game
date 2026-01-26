package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * The base class for all physical entities in the game.
 * It manages a Box2D body (hitbox) and provides a common interface for
 * rendering (Drawable) and logic updates (tick).
 * Every GameObject owns a 'Body' (hitbox) that handles movement and collision.
 * Implements Drawable to provide coordinates and textures to the SpriteBatch.
 * 
 */
public abstract class GameObject implements Drawable {
    /** 
     * The Box2D body representing this object in the physics simulation. 
     * 
    */
    protected final Body hitbox;

    /** 
     * Reference to the physics world where this object's body resides. 
     * 
    */
    protected final World world;

    /**
     * Initializes the GameObject and its physical representation.
     * 
     * @param world The physics world to add the body to.
     * @param x  Initial x-coordinate in tile units.
     * @param y  Initial y-coordinate in tile units.
     */
    public GameObject(World world, float x, float y) {
        this.world = world;
        // abstract subclasses such as obstacles and wildlifevisitors will have different hitbox creation methods
        // Strategy : Delegate specific hitbox creation to the subclass implementation.
        this.hitbox = createHitbox(this.world, x, y);

        /** 
         * USER DATA LINKAGE:
         * We attach a reference of 'this' object to the Box2D body.
         * This allows the CollisionDetector to retrieve the Java object from a fixture
         * during contact events (e.g., distinguishing between a Player and a Chicken).
         */
        if (this.hitbox != null) {
            this.hitbox.setUserData(this);
        }
    }

    /**
     * Defines the shape and physics properties of the object.
     * Declared protected to allow subclasses to define specific collision geometry.
     * eg: Obstacles's hitboxes are solid and Polygonal, while MoveableObject's
     * hitboxes
     * were solid and circular
     * Also to make sure that hitbox is created only once per GameObject.
     * @param world The physics world reference.
     * @param x     Spawn X coordinate.
     * @param y     Spawn Y coordinate.
     * @return A fully configured Box2D Body.
     */
    protected abstract Body createHitbox(World world, float x, float y);



    
    /**
     * Determines the texture to be rendered for this frame.
     * Subclasses should return textures based on state, direction, or animation timers.
     * @return The TextureRegion to be drawn by the SpriteBatch.
     */
    // Each object decides what it looks like (e.g., based on state/animation)
    @Override
    public abstract TextureRegion getCurrentAppearance();

    //helper method to find distance between two objects
    /**
     * Maths helper to calculate the Euclidean distance between two Drawables.
     * Formula: sqrt((x2-x1)^2 + (y2-y1)^2)
     * @param A The first drawable entity.
     * @param B The second drawable entity.
     * @return The distance in world units(pixels/(SCALE*TILE_SIZE_PX).
     */
    public static float getEDistance(Drawable A, Drawable B) {
        float diffX = A.getX() - B.getX();
        float diffY = A.getY() - B.getY();
        return (float) Math.sqrt(diffX * diffX + diffY * diffY);
    }

    /**
     * Retrieves the current X-coordinate directly from the physics body.
     * This ensures the visual sprite always follows the physical hitbox.
     * Incase of player, used in the camera settings
     * Incase of wildlifevisitors, used in shooing, touching player,
     * and wildlife destroying crops logic
     * @return Horizontal position in world units.
     */
    @Override
    public float getX() {
        return this.hitbox.getPosition().x;
    }

    /**
     * Retrieves the current Y-coordinate directly from the physics body.
     * Incase of player, used in the camera settings
     * Incase of wildlifevisitors, used in shooing, touching player,
     * and wildlife destroying crops logic
     * @return Vertical position in world units.
     * 
     */
    @Override
    public float getY() {
        return this.hitbox.getPosition().y;
    }

    /** 
     * Removes the object's physical body from the physics world. 
     * 
    */
    public void destroy() {
        if (this.hitbox != null) {
            world.destroyBody(this.hitbox);
        }
    }

    /** 
     * Updates object logic (e.g., timers or AI) every frame. 
     * @param delta The time in seconds elapsed since the last frame.
    */
    public abstract void tick(float delta);



    
    // -- Getters --

    public Body getHitbox() {
        return this.hitbox;
    }

    public World getWorld() {
        return this.world;
    }

}
