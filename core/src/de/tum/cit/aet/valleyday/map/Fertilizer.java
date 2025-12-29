package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a fertilizer collectible item in the game.
 * Fertilizer can be picked up by the player and used to enhance crop growth.
 * It may be hidden inside debris and revealed when the debris is removed.
 */
public class Fertilizer extends Collectibles {

    /**
     * Constructor for a fertilizer collectible.
     * Creates a fertilizer item at the specified position.
     * 
     * @param world The Box2D world to add the fertilizer to.
     * @param x     The X position of the fertilizer in tile coordinates.
     * @param y     The Y position of the fertilizer in tile coordinates.
     */
    public Fertilizer(World world, float x, float y) {
        super(world, x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FERTILIZER;
    }

    /**
     * Updates the fertilizer state each frame.
     * 
     * @param FrameTime The time in seconds since the last frame.
     */
    @Override
    public void tick(float FrameTime) {
    }

}
