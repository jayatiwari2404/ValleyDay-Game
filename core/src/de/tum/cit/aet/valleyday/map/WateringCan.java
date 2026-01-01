package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a watering can collectible item in the game.
 * The watering can is a tool that can be picked up by the player and used to water crops.
 * It may be hidden inside debris and revealed when the debris is removed.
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
        super(world, x, y);
    }
    
    @Override
    public TextureRegion  getCurrentAppearance(){
        return Textures.WATERING_CAN;
    }

    @Override
    public  void tick(float frameTime){
        
    }

}
