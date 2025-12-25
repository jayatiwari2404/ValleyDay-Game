package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.World;

public abstract class MoveableObject extends GameObject {
    
    public MoveableObject(World world, float x, float y) {
        super(world, x, y);
    }

    @Override
    protected Body createHitbox(World world, float startX, float startY) {

        // BodyDef is like a blueprint for the movement properties of the body.
        //Since Moveable, BodyType is DynamicBody
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(startX, startY);

        //create body from the bodyDef settings
        Body body = world.createBody(bodyDef);

        // Now we need to give the body a shape so the physics engine knows how to collide with it.
        // We'll use a circle shape for the MoveableObjects.
        CircleShape circle = new CircleShape();
        //// Give the circle a radius of 0.3 tiles (the player is 0.6 tiles wide).
        circle.setRadius(0.3f);

        // Attach the shape to the body as a fixture.
        body.createFixture(circle, 1.0f);

        circle.dispose();

        return body;
    }

   



}
