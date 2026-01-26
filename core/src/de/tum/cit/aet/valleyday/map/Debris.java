package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a debris obstacle in the game world 
 * Debris blocks the player's movement and can be removed by holding the 'D' key for 1 second.
 * Some debris may contain hidden items (shovel, fertilizer, watering can and exit) that are revealed when the debris is removed.
 */
public class Debris extends Obstacle{

     /** 
     * The type of item hidden inside this debris (e.g., SHOVEL, FERTILIZER, WATERING_CAN, EXIT).
     * Can be null if the debris contains no hidden item.
     */
    private TileType hiddenItem;
    
       
    /**
     * Constructor for a debris obstacle.
     * Creates a debris object at the specified position with no hidden item by default.
     * 
     * @param world The Box2D world to add the debris to.
     * @param x The X position of the debris in tile coordinates.
     * @param y The Y position of the debris in tile coordinates.
     */
    public Debris(World world, float x, float y) {
        super(world, x, y);
    }


    /**
     * Returns the texture to display for this debris.
     *
     * @return The texture region for the debris.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.Debris;
    }

    public TileType getHiddenItem() {
        return hiddenItem;
    }

    public void setHiddenItem(TileType hiddenItem) {
        this.hiddenItem = hiddenItem;
    }

    //implement debris covering other objects
}
