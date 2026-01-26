package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Fog class represents a single tile of the "Fog of War" overlay.
 * Unlike GameObjects, Fog implements the Drawable interface directly as it 
 * does not require a physics body or complex tick logic. 
 * Purpose:
 * Obscures parts of the map that the player has not yet explored.
 * Managed by the GameMap to create an atmospheric and challenging environment 
 * Player is forced to explore the map and be vigilant of wildlifevisitors
 * Can be disabled through the fogOfWar flag in gameMap.
*/
public class Fog implements Drawable{
    private final int x;
    private final int y;  

    /**
     * Constructs a Fog tile at the specified coordinates.
     * @param x The X-coordinate on the game grid.
     * @param y The Y-coordinate on the game grid.
     */
    public Fog(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Retrieves the visual texture for the fog.
     * returns a custom dark cloud texture.
     * @return The TextureRegion corresponding to the fog asset.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FOG;
    }
    

    // Getters and Setters--

    @Override
    public float getX() {
        return x;
    }
    
    @Override
    public float getY() {
        return y;
    }


}
