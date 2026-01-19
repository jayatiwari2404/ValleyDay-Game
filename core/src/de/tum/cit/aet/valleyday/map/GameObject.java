package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * The base class for all physical entities in the game.
 * It manages a Box2D body (hitbox) and provides a common interface for
 * rendering (Drawable) and logic updates (tick).
 */
public abstract class GameObject implements Drawable {
    protected final Body hitbox;
    protected final World world;

    /**
     * Initializes the GameObject and its physical representation.
     * 
     * @param world The physics world to add the body to.
     * @param x     Initial x-coordinate in tile units.
     * @param y     Initial y-coordinate in tile units.
     */
    public GameObject(World world, float x, float y) {
        this.world = world;
        this.hitbox = createHitbox(this.world, x, y);

        // use now or in subclasses createHitbox method?
        this.hitbox.setUserData(this);

    }

    /**
     * Defines the shape and physics properties of the object.
     * Declared protected to allow subclasses to define specific collision geometry.
     * eg: Obstacles's hitboxes are solid and Polygonal, while MoveableObject's
     * hitboxes
     * were solid and circular
     * Also to make sure that hitnox is created only once per GameObject.
     */
    protected abstract Body createHitbox(World world, float x, float y);

    // Each object decides what it looks like (e.g., based on state/animation)
    @Override
    public abstract TextureRegion getCurrentAppearance();

    //helper method to find distance between two objects
    public static float getEDistance(GameObject A, GameObject B) {
        float diffX = A.getX() - B.getX();
        float diffY = A.getY() - B.getY();
        return (float) Math.sqrt(diffX * diffX + diffY * diffY);
    }

    @Override
    public float getX() {
        return this.hitbox.getPosition().x;
    }

    @Override
    public float getY() {
        return this.hitbox.getPosition().y;
    }

    /** Removes the object's physical body from the physics world. */
    public void destroy() {
        world.destroyBody(this.hitbox);
    }

    /** Updates object logic (e.g., timers or AI) every frame. */
    public abstract void tick(float delta);

    public Body getHitbox() {
        return this.hitbox;
    }

    public World getWorld() {
        return this.world;
    }

}
