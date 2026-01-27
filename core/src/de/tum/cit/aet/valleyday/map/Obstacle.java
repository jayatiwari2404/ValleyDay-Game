package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
//import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * Obstacle is an abstract base class for all environmental entities that are 
 * stationary and impassable.
 * Represents static, non-moving objects like Fences or Debris.
 * Uses a square PolygonShape and StaticBody type.
 * StaticBody makes them immune to movement and forces from other GameObjects such
 * as wildlife and player.
 * Provides a solid physical boundary that stops the Player and Wildlife.
 * Other GameObjects like collectibles and exit are hidden beneath a certain
 * Obstacle called debris and only appear when the aformentioned debris is cleared.
 */
public abstract class Obstacle extends GameObject{
    
    /**
     * Constructs an Obstacle and initializes its static physical presence.
     * @param world The Box2D physics world.
     * @param x     The horizontal grid position.
     * @param y     The vertical grid position.
     */
    public Obstacle(World world, float x, float y) {
        // Triggers the GameObject constructor which calls createHitbox
        super(world, x, y);
    }

    /**
     * Defines the physical properties of the obstacle.
     * Obstacles use StaticBodies to ensure they never move, even if hit by a high-velocity object.
     * @param world  The physics world context.
     * @param startX Initial X position.
     * @param startY Initial Y position.
     * @return A fully configured Static Body.
     */
    @Override 
    protected Body createHitbox(World world, float startX, float startY) {
       
        /**
         * acts as a blueprint/template/settings for creating a physical body
         * static is optical for obstacles as they don't need to move and so don't 
         * need to calculate velocity or forces for these objects
        */
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.StaticBody; 
        bodyDef.position.set(startX, startY);

        //create the body in the world using the body definition
        Body body = world.createBody(bodyDef);

        /** 
         * Shape Configuration
         * We use a PolygonShape to create a square hitbox.
         * The parameters (0.5f, 0.5f) represent the half-width and half-height,
         * resulting in a solid 1.0 x 1.0 world unit square.
         */
        //use Polygon shape for Static and Solid objects like fence and debris
        PolygonShape polygon = new PolygonShape();
        // Give the polygon a radius of 0.5 tiles (the obstacles are 1 tile wide).
        polygon.setAsBox(0.5f, 0.5f);

        /** 
         * attach the polygon shape to the body as a fixture
         * density set to 0.0f because static bodies are treated as having
         * infinite mass.
        */
        body.createFixture(polygon, 0.0f);

        // We're done with the shape, so we should dispose of it to free up memory.
        polygon.dispose();

        //added body.setUserData(this); via the GameObject class that this class is extending
        return body;
    }

    

    /**
     * Updates the internal state of the obstacle.
     * Since obstacles are static environmental objects, this method 
     * implementation remains empty as they do not require per-frame logic or updates.
     * @param delta The time elapsed since the last frame.
    */
    @Override
    public void tick(float delta) {
        // does nothing
    }


}
