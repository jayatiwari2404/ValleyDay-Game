package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Grass class represents a single background tile in the game world.
 * It serves as the base visual layer upon which all other GameObjects are placed.
 * Note:
 * Unlike most entities, Grass does not extend GameObject because it does not 
 * require physics (Box2D bodies) or complex logic (tick methods). By implementing 
 * Drawable directly, we keep the background layer lightweight and efficient.
 */
public class Grass implements Drawable {

    /** 
     * The fixed horizontal grid coordinate for this tile. 
    */
    private final int x;
    /** 
     * The fixed vertical grid coordinate for this tile.
    */
    private final int y;   

    /**
     * flag for changing grass texture when there's a drought
     */
    private boolean toggleDrought = false;
    
    
    
    /**
     * Constructs a Grass tile at a specific grid position.
     * @param x The horizontal index on the map grid.
     * @param y The vertical index on the map grid.
    */
    public Grass(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Retrieves the visual texture for the grass tile.
     * Since grass is static, it returns a single texture region
     * (potential change in case of drought implementation).
     * @return The TextureRegion associated with the grass asset.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        if (!this.toggleDrought) {
            return Textures.GRASS;
        }
        else {
            return Textures.DROUGHT_GRASS;
        }
    }
    
    /**
     * Returns the horizontal position of the tile for rendering.
     * Override required by the Drawable interface.
     * * @return The X-coordinate in world units.
     */
    @Override
    public float getX() {
        return x;
    }
    
    /**
     * Returns the vertical position of the tile for rendering.
     * Override required by the Drawable interface.
     * @return The Y-coordinate in world units.
     */
    @Override
    public float getY() {
        return y;
    }

    /**
     * is there a drought going on?
     * plays in GameMap tick method continously to update 
     * toggleDrought flag in grass and change texture accordingly.
     * bonus 11;
     */
    public void getDroughtInfo(GameMap map) {
        this.toggleDrought = map.isDrought();
    }
    
    
}
