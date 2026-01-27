package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a watering can collectible item in the game.
 * The watering can is a tool that can be picked up by the player and 
 * used to water crops.
 * It may be hidden inside debris and revealed when the debris is removed.
 * FUNCTION;
 * When collected, the Watering Can instantly reverts any ROTTEN'
 * crops back to their MATURE state.
 * It also resets the elapsedTime of mature crops, preventing them 
 * from rotting for a fresh duration.
 * Hierarchy:
 * Extends Collectibles: Inherits the static sensor body logic for player contact detection.
 */
public class WateringCan extends Collectibles{

    /**
     * Constructor for a watering can collectible.
     * Creates a watering can item at the specified position.
     * 
     * @param world The Box2D world to add the watering can to.
     * @param x The X position of the watering can in tile coordinates.
     * @param y The Y position of the watering can in tile coordinates.
     */
    public WateringCan(World world, float x, float y){
        /**
         * Calls the Collectibles superconstructor to create a static sensor.
         * This allows the player to pass through the item while triggering 
         * the collision logic in the CollisionDetector.
         */
        super(world, x, y);
    }
    
    
    /**
     * Retrieves the visual texture for the Watering Can.
     * @return The TextureRegion corresponding to the Watering Can asset.
     */
    @Override
    public TextureRegion  getCurrentAppearance(){
        return Textures.WATERING_CAN;
    }


    /**
     * Advances the internal state of the Watering Can.
     * * @param frameTime The time in seconds elapsed since the last frame.
     */
    @Override
    public  void tick(float frameTime){
        /**
         * The Watering Can is a stationary item. 
         * Its primary effect is applied in Player.removeCollectible()
         * immediately upon the 'collected' flag being set to true in
         * the Collision Detector class.
         */
        
    }

}
