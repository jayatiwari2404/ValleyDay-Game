package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/*
 * Represents a shovel collectible item in the game.
 * The shovel is a tool that can be picked up by the player and used for removing debris 
 * at a faster pace.
 * Possession of the shovel halves the time required to clear debris 
 * from the world (from 1.0s down to 0.5s)
 * It allows the player to clear rocks, making it a versatile too.
 * It may be hidden inside debris and revealed when the debris is removed.
 * It is a permanent upgrade and does not degrade with
 * use.
 */
public class Shovel extends Collectibles{

    /**
     * Constructor for a shovel collectible.
     * Creates a shovel item at the specified position.
     * 
     * 
     * @param world The Box2D world to add the shovel to.
     * @param x The X position of the shovel in tile coordinates.
     * @param y The Y position of the shovel in tile coordinates.
    */
    public Shovel(World world, float x, float y){
        /**
         * Initialization of Shovel
         * initialized when the debris containing it has been cleared
         * We pass the coordinates to the superclass which handles the 
         * creation of a Static Sensor body, this allows the player to 
         * walk over the item and trigger the collection logic.
         */
        super (world, x, y);  
      }

    /**
     * Retrieves the visual texture associated with the Shovel tool.
     * * @return The TextureRegion for the Shovel icon.
    */
    @Override
    public TextureRegion getCurrentAppearance(){
        return Textures.SHOVEL;
    }

    /**
     * Updates the internal state of the Shovel.
     * Since the shovel is a static collectible that waits for player contact,
     * no per-frame logic is required in the tick method as contact is handled
     * by the Collision Detector class
     * @param frameTime The time in seconds elapsed since the last frame.
     */
    //implement effects of Shovel
    @Override
    public void tick(float frameTime){
      /**
       * Not needed
       * Behavior managed by player class removeCollectible method 
       * and Collision Detector class.
      */
    }



}
