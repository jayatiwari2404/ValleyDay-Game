package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Pumbaa represents a specific type of WildlifeVisitor in the game.
 * Unlike the hostile Boss entity, Pumbaa is a neutral environmental entity
 * that roams the farm and interacts with mature crops, same as chickens.
 * Implementation Details:
 * Inherits a dynamic circular hitbox from WildlifeVisitors/MoveableObject.
 * Uses the roaming AI logic defined in the WildlifeVisitors superclass.
 * Currently uses a static texture, with potential for future animations.
*/
public class Pumbaa extends WildlifeVisitors {

    /**
     * Constructs a Pumbaa instance at the specified world coordinates.
     * @param world The Box2D physics world for movement simulation.
     * @param X     The initial horizontal grid position.
     * @param Y     The initial vertical grid position.
    */
    public Pumbaa(World world, float X, float Y){
        // Calls the super constructor to initialize physics and AI behavior
        super(world, X, Y);
    }


    /**
     * Retrieves the visual asset for Pumbaa based on his current state.
     * @return The TextureRegion for the Pumbaa character.
     */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.PUMBAA;
    }

    /**
     * Updates Pumbaa's internal logic every frame.
     * ran in gameMap tick method as wildlifeVisitor.
     * @param frameTime Delta time since the last update.
     */
    @Override
    public void tick(float frameTime) {
        // AI movement and collision logic are primarily handled in the superclass
        super.tick(frameTime);
    }
}