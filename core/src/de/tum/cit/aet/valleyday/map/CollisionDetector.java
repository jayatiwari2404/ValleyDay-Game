package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;


/**
 * CollisionDetector handles the physics interactions within the Box2D world.
 * It listens for contacts between fixtures and triggers gameplay events such as
 * item collection, crop destruction, and player death conditions.
 * This class is responsible for detecting when the player touches items, when wildlife
 * destroys crops, and when the player encounters dangerous visitors or the exit gate.
 * cannot change status of colliding objects such as deletion, so must use flags to trigger
 * removal of gameObject in the gameMap tick method.
 */
public class CollisionDetector implements ContactListener {

    /**
     * Triggered when two physics bodies begin their contact.
     * This method extracts the UserData from the fixtures to identify which 
     * game objects are involved in the collision.
     * @param contact The Box2D contact object containing the two colliding fixtures.
     */
    @Override
    public void beginContact(Contact contact) {
        // get the object fixtures from the 2 objects in the collision
        Fixture fixtureA = contact.getFixtureA();
        Fixture fixtureB = contact.getFixtureB();

        /*// Safety check: ensure both fixtures have associated bodies
        if (fixtureA.getBody() == null || fixtureB.getBody() == null) {
            return;
        }*/

        // Retrieve the "User data" we attached to the bodies earlier
        Object objectA = fixtureA.getBody().getUserData();
        Object objectB = fixtureB.getBody().getUserData();

        
        // check if one is a player and the other is a collectible
        /**
         * PLAYER AND COLLECTIBLES
         * This block handles the logic for picking up items like the Shovel, Fertilizer and WateringCan.
         * We must check both (A=Player, B=Item) and (B=Player, A=Item) because
         * Box2D does not guarantee the order of fixtures in a collision.
         */
        if (objectA instanceof Player && objectB instanceof Collectibles) {
            if (objectB instanceof Shovel && !((Player) objectA).hasShovel()) {
                ((Collectibles) objectB).setCollected(true);
            } 
            else if (!(objectB instanceof Shovel)) {
                ((Collectibles) objectB).setCollected(true);
            }
        } 
        else if (objectB instanceof Player && objectA instanceof Collectibles) {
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
        /**
         * WILDLIFE AND CROPS
         * Wildlife visitors roam the map and attempt to consume mature harvestable crops.
         */
        if (objectA instanceof Crops && objectB instanceof WildlifeVisitors) {
            Crops crop = (Crops) objectA;
            if (crop.getCropState() == CropStates.MATURE) {
                crop.setDestroyCrop(true);
                // for chicken animation
                ((WildlifeVisitors) objectB).setDestroyCrop(true);
            }
        } 
        else if (objectB instanceof Crops && objectA instanceof WildlifeVisitors) {
            Crops crop = (Crops) objectB;
            if (crop.getCropState() == CropStates.MATURE) {
                crop.setDestroyCrop(true);
                // for chicken animation
                ((WildlifeVisitors) objectA).setDestroyCrop(true);
            }
        }




        // when player gets in contact with any wildlife Visitor
        /**
         * PLAYER AND WILDLIFE
         * Handles the 'Lose Condition' when a player collides with a hostile visitor.
         * We include a distance check to prevent deaths from overlapping hitboxes
         * that do not visually touch.
         */
        if (objectA instanceof Player && objectB instanceof WildlifeVisitors) {

            //recent changes
            System.out.println("player: " + ((Player) objectA).getX() + ", " + ((Player) objectA).getY() );
            System.out.println("Wl: " + ((WildlifeVisitors) objectB).getX() + ", " + ((WildlifeVisitors) objectB).getY() );

            //we check the distance of the two objects, and make sure if it is actually colliding with the hitbox
            // Calculate Euclidean distance: sqrt((x2-x1)^2 + (y2-y1)^2)
            float dist = (float) Math.sqrt(Math.pow(((Player)objectA).getX() - ((WildlifeVisitors)objectB).getX(), 2) + Math.pow(((Player)objectA).getY() - ((WildlifeVisitors)objectB).getY(), 2));
            

            if (dist < 1.0f) { // Only die if they are actually close, not just touching hitboxes

                if (objectB instanceof Demogorgan) {
                    ((Player) objectA).setDemogorganTouchesPlayer(true);
                } 
                else {
                    ((Player) objectA).setWildlifeTouchesPlayer(true);
                }
            }

        } 
        else if (objectB instanceof Player && objectA instanceof WildlifeVisitors) {

            //recent changes
            System.out.println("player: " + ((Player) objectB).getX() + ", " + ((Player) objectB).getY() );
            System.out.println("Wl: " + ((WildlifeVisitors) objectA).getX() + ", " + ((WildlifeVisitors) objectA).getY() );
            float dist = (float) Math.sqrt(Math.pow(((WildlifeVisitors)objectA).getX() - ((Player)objectB).getX(), 2) + Math.pow(((WildlifeVisitors)objectA).getY() - ((Player)objectB).getY(), 2));


            if (dist < 1.0f) { // Only die if they are actually close, not just touching hitboxes

                if (objectA instanceof Demogorgan) {
                    ((Player) objectB).setDemogorganTouchesPlayer(true);
                } 
                else {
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
    /**
     * Called when two fixtures cease to touch.
     * @param contact Information about the contact.
     */
    @Override
    public void endContact(Contact contact) {
        //not needed
    }

    /**
     * Called before the physics engine calculates the collision result.
     * Can be used to disable certain collisions dynamically.
     */
    @Override
    public void preSolve(Contact contact, com.badlogic.gdx.physics.box2d.Manifold oldManifold) {
        //not needed
    }


    /**
     * Called after the physics engine has processed the collision.
     * Provides information about the impulses applied.
     */
    @Override
    public void postSolve(Contact contact, com.badlogic.gdx.physics.box2d.ContactImpulse impulse) {
        //not needed
    }

}
