package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Rock extends Debris{

/**
     * Constructor for a debris obstacle.
     * Creates a debris object at the specified position with no hidden item by default.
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

}
