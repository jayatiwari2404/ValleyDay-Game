package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;


/**
 * Represents a fence obstacle in the game world.
 * Fences block player movement and define boundaries on the map.
 * Hierarchy:
 * Extends Obstacle: Inherits the static Box2D body properties from the Obstacle class.
 * Unlike non obstacles like collectibles or crops, Fences have a solid hitbox that prevents
 * the player and wildlifevisitors from passing through them.
 */
public class Fence extends Obstacle{
    

    /**
     * Constructor for a fence obstacle.
     * physics body is automatically created via the Obstacle superclass
     * 
     * @param world The Box2D world to add the fence to.
     * @param x The X position of the fence in tile coordinates.
     * @param y The Y position of the fence in tile coordinates.
     */
    public Fence(World world, float x, float y) {
        super(world, x, y);
    }

    /**
     * Provides the visual texture used to render the fence in the GameMap.
     * Fences use a static texture rather than an animation.
     * @return The TextureRegion associated with the fence asset.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FENCE;
    }

    /**
     * Updates the internal state of the fence.
     * Fences are static environmental objects and do not require logic updates per frame.
     * @param frameTime The time elapsed since the last rendering update.
     */
    @Override
    public void tick(float frameTime) {
        // Not needed
    }
}
