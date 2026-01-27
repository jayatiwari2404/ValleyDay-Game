package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;

    /**
     * MoveableObject is an abstract extension of GameObject designed for entities 
     * that require dynamic movement and physics-based interactions.
     * Key Characteristics:
     * Dynamic Body: Unlike static obstacles, these objects react to forces.
     * Circular Hitbox: Uses a CircleShape to allow for smoother navigation around 
     * corners and obstacles compared to polygonal shapes.
     * Hierarchy:
     * extends gameObject as it's an abstract class for dyanamic objects that need
     * circular and dynamic hitboxes.
     * Provides a standardized physics template for the Player and Wildlife.
    */
public abstract class MoveableObject extends GameObject {
    
    /**
     * Constructs a MoveableObject and initializes its dynamic physics body.
     * @param world The Box2D world where the entity will be simulated.
     * @param x     Starting X-coordinate in world units.
     * @param y     Starting Y-coordinate in world units.
     */
    public MoveableObject(World world, float x, float y) {
        super(world, x, y);
    }

    /**
     * Creates a Dynamic Box2D body for the object.
     * Dynamic bodies are fully simulated, having velocity and reacting to collisions
     * Collisions are handled by the Collision Detector class which is registered in GameMap
     * @param world  The physics world context.
     * @param startX Initial X position.
     * @param startY Initial Y position.
     * @return A fully configured Dynamic Body.
    */
    @Override
    protected Body createHitbox(World world, float startX, float startY) {

        /**
         * BodyDef is settings for the movement properties of the body.
         * Since Moveable, BodyType is DynamicBody 
         * so the physics engine applies forces to it
         * */
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(startX, startY);

        //create body from the bodyDef settings  
        Body body = world.createBody(bodyDef);

        /**  
         * Now we need to give the body a shape so the physics engine 
         * knows how to collide with it.
         * We'll use a circle shape for the MoveableObjects.
         * Circular hitboxes are ideal for 
         * top-down movement as they prevent the object from 
         * getting stuck on the sharp corners of square tiles.
         *
        */
        CircleShape circle = new CircleShape();
        //// Give the circle a radius of 0.3 tiles (the player is 0.6 tiles wide).
        circle.setRadius(0.3f);

        // Attach the shape to the body as a fixture.
        body.createFixture(circle, 1.0f);

        // Dispose of the shape memory once the fixture is created
        circle.dispose();

        return body;
    }

}
