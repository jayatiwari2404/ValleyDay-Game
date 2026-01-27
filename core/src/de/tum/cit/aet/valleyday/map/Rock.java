package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Rock class represents a high-durability obstacle within the game world.
 * It shares the physical properties of Debris by extending it.
 * Tool Requirement: Unlike standard debris, Rocks can only be cleared if the 
 * player has collected the Shovel item.
*/
public class Rock extends Debris{

/**
     * Constructor for a debris obstacle.
     * Creates a debris object at the specified position with no hidden item by default.
     * 
     * 
     * @param world The Box2D world to add the debris to.
     * @param x The X position of the debris in tile coordinates.
     * @param y The Y position of the debris in tile coordinates.
     */
    public Rock(World world, float x, float y) {
        super(world, x, y);
    }


    /**
     * Returns the texture to display for this debris.
     *
     * @return The texture region for the debris.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.ROCK;
    }

    //implement debris covering other objects

    /**
     * Updates the internal logic of the Rock.
     * Rocks are static environmental objects and do not require per-frame updates.
     * * @param delta The time in seconds since the last frame.
     */
    @Override
    public void tick(float delta) {
        // No logic updates needed for stationary obstacles
    }

}
