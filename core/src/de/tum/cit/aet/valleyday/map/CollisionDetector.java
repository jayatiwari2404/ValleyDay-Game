package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;



public class CollisionDetector implements ContactListener {
    @Override
    public void beginContact(Contact contact) {
        //get the object fixtures from the 2 objects in the collision
        Fixture fixtureA = contact.getFixtureA();
        Fixture fixtureB = contact.getFixtureB();

        //Retrieve the "User data" we attached to the bodies earlier
        Object objectA = fixtureA.getBody().getUserData();
        Object objectB = fixtureB.getBody().getUserData();

        //check if one is a player and the other is a collectible
        if (objectA instanceof Player && objectB instanceof Collectibles) {
            if (objectB instanceof Shovel && !((Player) objectA).hasShovel()) {
                ((Collectibles) objectB).setCollected(true);
            }
            else if (!(objectB instanceof Shovel)) {
                ((Collectibles) objectB).setCollected(true);
            }
        }
        else if (objectB instanceof Player && objectA instanceof Collectibles) {
            //sets collected to true if objectA is shovel and player hasn't collected a shovel yet.
            if (objectA instanceof Shovel && !((Player) objectB).hasShovel()) {
                ((Collectibles) objectA).setCollected(true);
            }
            //sets collected to true if object A is not a shovel since other objects can be collected multiple.
            else if (!(objectA instanceof Shovel)) {
                ((Collectibles) objectA).setCollected(true);
            }
        }

        //check if there is contact between wildlife and mature crop
        if (objectA instanceof Crops && objectB instanceof WildlifeVisitors){
            Crops crop = (Crops) objectA;
            if(crop.getCropState() == CropStates.MATURE){
                crop.setDestroyCrop(true);    
            }
        }

        else if (objectB instanceof Crops && objectA instanceof WildlifeVisitors){
            Crops crop = (Crops) objectB;
            if(crop.getCropState() == CropStates.MATURE){
                crop.setDestroyCrop(true);    
            }
        }

        //when player gets in contact with any wildlife Visitor

        if(objectA instanceof Player && objectB instanceof WildlifeVisitors){
            ((Player) objectA).setWildlifeTouchesPlayer(true);

        }
        else if (objectB instanceof Player && objectA instanceof WildlifeVisitors){
            ((Player) objectB).setWildlifeTouchesPlayer(true);

        }
    }

    //necessary to add since part of interface
    @Override 
    public void endContact(Contact contact) {}
    @Override 
    public void preSolve(Contact contact, com.badlogic.gdx.physics.box2d.Manifold oldManifold) {}
    @Override 
    public void postSolve(Contact contact, com.badlogic.gdx.physics.box2d.ContactImpulse impulse) {}

}

   

   
