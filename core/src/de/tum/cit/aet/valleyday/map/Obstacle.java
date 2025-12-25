package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
//import de.tum.cit.aet.valleyday.texture.Drawable;

/**
 * Represents static, non-moving objects like Fences or Debris.
 * Uses a square PolygonShape and StaticBody type.
 */
public abstract class Obstacle extends GameObject{
    
    public Obstacle(World world, float x, float y) {
        super(world, x, y);
    }

    @Override 
    protected Body createHitbox(World world, float startX, float startY) {
       
        //acts as a blueprint or template for creating a physical body
        BodyDef bodyDef = new BodyDef();

        bodyDef.type = BodyDef.BodyType.StaticBody; 
        bodyDef.position.set(startX, startY);

        //create the body in the world using the body definition
        Body body = world.createBody(bodyDef);

        //use Polygon shape for Static and Solid objects like fence and debris
        PolygonShape polygon = new PolygonShape();
        // Give the polygon a radius of 0.5 tiles (the obstacles are 1 tile wide).
        polygon.setAsBox(0.5f, 0.5f);
        //attach the polygon shape to the body as a fixture
        //density 1.0f?
        body.createFixture(polygon, 0.0f);
        // We're done with the shape, so we should dispose of it to free up memory.
        polygon.dispose();

        //added body.setUserData(this); via the GameObject class that this class is extending
        return body;
    }


    //Dont need a tick method because obstacles dont move
    //Dont need a getAppearence() because already in Parent class GameObject
    //Dont need getters same reason.

    @Override
    public void tick(float delta) {
        // does nothing
    }


}
