package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;

public class CollisionDetector implements ContactListener {
    @Override
    public void beginContact(Contact contact) {
        // get the object fixtures from the 2 objects in the collision
        Fixture fixtureA = contact.getFixtureA();
        Fixture fixtureB = contact.getFixtureB();

        // Retrieve the "User data" we attached to the bodies earlier
        Object objectA = fixtureA.getBody().getUserData();
        Object objectB = fixtureB.getBody().getUserData();

        
        // check if one is a player and the other is a collectible
        if (objectA instanceof Player && objectB instanceof Collectibles) {
            if (objectB instanceof Shovel && !((Player) objectA).hasShovel()) {
                ((Collectibles) objectB).setCollected(true);
            } else if (!(objectB instanceof Shovel)) {
                ((Collectibles) objectB).setCollected(true);
            }
        } else if (objectB instanceof Player && objectA instanceof Collectibles) {
            // sets collected to true if objectA is shovel and player hasn't collected a
            // shovel yet.
            if (objectA instanceof Shovel && !((Player) objectB).hasShovel()) {
                ((Collectibles) objectA).setCollected(true);
            }
            // sets collected to true if object A is not a shovel since other objects can be
            // collected multiple.
            else if (!(objectA instanceof Shovel)) {
                ((Collectibles) objectA).setCollected(true);
            }
        }

        // check if there is contact between wildlife and mature crop
        if (objectA instanceof Crops && objectB instanceof WildlifeVisitors) {
            Crops crop = (Crops) objectA;
            if (crop.getCropState() == CropStates.MATURE) {
                crop.setDestroyCrop(true);
                // for chicken animation
                ((WildlifeVisitors) objectB).setDestroyCrop(true);
            }
        } else if (objectB instanceof Crops && objectA instanceof WildlifeVisitors) {
            Crops crop = (Crops) objectB;
            if (crop.getCropState() == CropStates.MATURE) {
                crop.setDestroyCrop(true);
                // for chicken animation
                ((WildlifeVisitors) objectA).setDestroyCrop(true);
            }
        }

        // when player gets in contact with any wildlife Visitor
        if (objectA instanceof Player && objectB instanceof WildlifeVisitors) {

            //recent changes
            System.out.println("player: " + ((Player) objectA).getX() + ", " + ((Player) objectA).getY() );
            System.out.println("Wl: " + ((WildlifeVisitors) objectB).getX() + ", " + ((WildlifeVisitors) objectB).getY() );

            //we check the distance of the two objects, and make sure if it is actually colliding with the hitbox
            float dist = (float) Math.sqrt(Math.pow(((Player)objectA).getX() - ((WildlifeVisitors)objectB).getX(), 2) + Math.pow(((Player)objectA).getY() - ((WildlifeVisitors)objectB).getY(), 2));
            if (dist < 1.0f) { // Only die if they are actually close, not just touching hitboxes

                if (objectB instanceof Demogorgan) {
                    ((Player) objectA).setDemogorganTouchesPlayer(true);
                } else {
                    ((Player) objectA).setWildlifeTouchesPlayer(true);
                }
            }

        } else if (objectB instanceof Player && objectA instanceof WildlifeVisitors) {

            //recent changes
            System.out.println("player: " + ((Player) objectB).getX() + ", " + ((Player) objectB).getY() );
            System.out.println("Wl: " + ((WildlifeVisitors) objectA).getX() + ", " + ((WildlifeVisitors) objectA).getY() );
            float dist = (float) Math.sqrt(Math.pow(((WildlifeVisitors)objectA).getX() - ((Player)objectB).getX(), 2) + Math.pow(((WildlifeVisitors)objectA).getY() - ((Player)objectB).getY(), 2));
            if (dist < 1.0f) { // Only die if they are actually close, not just touching hitboxes

                if (objectA instanceof Demogorgan) {
                    ((Player) objectB).setDemogorganTouchesPlayer(true);
                } else {
                    ((Player) objectB).setWildlifeTouchesPlayer(true);
                }
            }
        }

        /*
         * when exit is unlocked, than player has won the game. to detect this, we use
         * collision detector to
         * detect when player enters exit's hitbox after finishing the harvest quota
         */
        if (objectA instanceof Player && objectB instanceof Exit) {
            // check if quota fullfilled, meaning exit has been unlocked
            if (((Exit) (objectB)).isUnlocked()) {
                ((Player) (objectA)).setHasWonTheGame(true);
            }
        }
        // not sure if necessary since player will always be the one initiating

        // collision with exit hitbox
        if (objectB instanceof Player && objectA instanceof Exit) {
            // check if quota fullfilled, meaning exit has been unlocked
            if (((Exit) (objectA)).isUnlocked()) {
                ((Player) (objectB)).setHasWonTheGame(true);
            }
        }

    }

    // necessary to add since part of interface
    @Override
    public void endContact(Contact contact) {
    }

    @Override
    public void preSolve(Contact contact, com.badlogic.gdx.physics.box2d.Manifold oldManifold) {
    }

    @Override
    public void postSolve(Contact contact, com.badlogic.gdx.physics.box2d.ContactImpulse impulse) {
    }

}
