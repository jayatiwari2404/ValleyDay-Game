package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * The Hut represents a special environmental obstacle with reactive logic.
 * Unlike standard obstacles, the Hut monitors the player's proximity.
 * Event Trigger Logic:
 * Proximity Check: Detects if the player is within a specific world-unit radius.
 * Timer : If the player stays too close, an internal timer increases.
 * Threshold Event: Once the timer hits the threshold, the Hut is destroyed
 * and a high-threat Entity is spawned in its place (handled in GameMap).
 * Hiararchy:
 * extends obstacle class as it has the same hitbox, player cannot pass through, and it 
 * spawns randomly taking the place of a debris, a fellow obstacle.
 * 
 */
public class Hut extends Obstacle {

    /** 
     * Current time accumulated while the player is within the danger radius. 
     * 
    */
    private float timer = 0;

    /** 
     * Total time (in seconds) the player can stay near the hut before the event triggers.
     * 
    */
    private final float thresholdTime = 10;

    /** 
     * The circular detection radius (in world units) around the hut. 
     *
    */
    private final float radius = 5;

    /**
     * Constructs a Hut obstacle at the specified grid position.
     * Constructed in place of a debris tile randomly once per Game.
     * Random spawning of hut implementing in GameMap class.
     * @param world The Box2D physics world.
     * @param x     Horizontal grid coordinate.
     * @param y     Vertical grid coordinate.
    */
    public Hut(World world, float x, float y) {
        // Inherits static body creation from the Obstacle class
        super(world, x, y);
    }


    /**
     * Retrieves the texture for the Hut.
     * @return The TextureRegion associated with the Hut asset.
    */
    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.HUT;
    }


    /**
     * Mandatory override from GameObject. 
     * Specific event logic is called externally via playerWithinHutRadius method below.
     * @param frameTime Delta time since last frame.
    */
    @Override
    public void tick(float frameTime) {
        
    }


    /**
     * Monitors the distance between the Player and the Hut.
     * If the player is within the 'radius', the 'timer' increments toward the 'thresholdTime'.
     * @param map The GameMap reference to access the Player entity.
     * @param frameTime Time elapsed since the last update.
     */
    public void playerWithinHutRadius(GameMap map, float frameTime) {
        // Euclidean distance calculation between hut and player using the helper from GameObject
        if (getEDistance(map.getPlayer(), this) <= 5) {
            // Player is within the 'radius', increment the activation timer 'timer'
            timer += frameTime;
        }

    }


    // -- Getters and Setters --

    public float getTimer() {
        return timer;
    }

    public void setTimer(float timer) {
        this.timer = timer;
    }

    public float getThresholdTime() {
        return thresholdTime;
    }

    public float getRadius() {
        return radius;
    }
}
