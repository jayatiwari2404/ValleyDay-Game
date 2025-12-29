package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;
import de.tum.cit.aet.valleyday.texture.Textures;


/**
 * Represents a fence obstacle in the game world.
 * Fences block player movement and define boundaries on the map.
 */
public class Fence extends Obstacle{
    

    /**
     * Constructor for a fence obstacle.
     * 
     * @param world The Box2D world to add the fence to.
     * @param x The X position of the fence in tile coordinates.
     * @param y The Y position of the fence in tile coordinates.
     */
    public Fence(World world, float x, float y) {
        super(world, x, y);
    }


    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FENCE;
    }
}
