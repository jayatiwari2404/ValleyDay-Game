package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a fertilizer collectible item in the game.
 * Fertilizer can be picked up by the player and used to enhance crop growth.
 * It is hidden inside debris and revealed when the debris is cleared.
 * collection is handled by the collision detector which sets the 
 * collected flag to true when collision is detected
 * Hierarchy:
 * Extends Collectibles: Inherits the static sensor hitbox from the Collectibles class.
 * 
 */
public class Fertilizer extends Collectibles {

    /**
     * Constructor for a fertilizer collectible.
     * Creates a fertilizer item at the specified position.
     * body creation from the collectibles superclass
     * 
     * @param world The Box2D world to add the fertilizer to.
     * @param x     The X position of the fertilizer in tile coordinates.
     * @param y     The Y position of the fertilizer in tile coordinates.
     */
    public Fertilizer(World world, float x, float y) {
        // Initializes the collectible as uncollected and creates its static sensor hitbox
        super(world, x, y);
    }

    /**
     * Retrieves the visual representation of the fertilizer bag for rendering.
     * @return The TextureRegion associated with the Fertilizer asset.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FERTILIZER;
    }

    /**
     * Updates the fertilizer state each frame.
     * As a static collectible, no real-time state changes are required
     * 
     * @param FrameTime The time in seconds since the last frame.
     */
    @Override
    public void tick(float FrameTime) {
        //not needed
        // since fertilizer state is managed externally by the removeCollectibles method in
        // the player class and contact between player and itself by the 
        // collision detector
    }

}
