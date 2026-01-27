package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The ScareCrow class represents a specialized static obstacle on the farm.
 * Any wildlifevisitor that has found itself within a certain radius of 
 * a scarecrow will automatically run in the opposite direction, they'll also
 * avoid targetting mature crops that are within this radius of a scarecrow.
 * Implementation Details:
 * Inherits a solid, square PolygonShape from the Obstacle class.
 * Also acts as a permanent barrier that cannot be cleared by the player.
 */
public class ScareCrow extends Obstacle {
   
    /**
     * Constructs a ScareCrow instance at a specific grid coordinate.
     * * @param world The Box2D physics world where this object is registered.
     * @param x     The horizontal tile coordinate.
     * @param y     The vertical tile coordinate.
     */
    public ScareCrow(World world, float x, float y) {
        // Triggers the super constructor to handle BodyDef and Fixture creation
        super(world, x, y);
    }
    


    /**
     * Retrieves the visual texture associated with the Scarecrow asset.
     * * @return The TextureRegion for rendering the Scarecrow in the world.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SCARECROW;
    }

    
    /**
     * Updates the internal state of the Scarecrow.
     * As an environmental obstacle, the Scarecrow does not require per-frame updates.
     * * @param frameTime The time in seconds elapsed since the last frame.
     */
    @Override
    public void tick(float frameTime) {
        //scarecrow is a static entity
    }

}
