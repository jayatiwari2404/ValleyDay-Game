package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.screen.GameScreen;
import de.tum.cit.aet.valleyday.texture.Animations;

/**
 * The Rain class manages the atmospheric weather overlay.
 * It provides a visual feedback mechanism for the 'Raining' state triggered in GameMap.
 * IMPLEMENTATION:
 * To cover the entire viewport efficiently, this class uses a nested 'Tiling Loop'. 
 * Instead of one giant texture, it tiles a smaller animated rain block across the 
 * screen width and height, maintaining high performance and visual consistency.
*/
public class Rain {

    /** 
     * Cumulative time used to determine the current frame of the rain animation.
    */
    private float elapsedTime;
    /** 
     * Current toggle state provided by the GameMap logic. 
    */
    private boolean raining;

    /**
     * Initializes the Rain system in a dormant state.
    */
    public Rain() {
        this.elapsedTime = 0;
        this.raining = false;
    }

    /**
     * Updates the animation timer for the rain animation frames.
     * @param frameTime The delta time in seconds since the last frame.
    */
    public void tick(float frameTime) {
        //time is continuously accumulated to ensure smooth animation
        this.elapsedTime += frameTime;
    }

    /**
     * Renders the rain overlay across the visible game screen.
     * This method calculates the required number of tiles dynamically 
     * based on the current window dimensions and the GameScreen.SCALE factor.
     * @param spriteBatch  The active SpriteBatch used for drawing.
     * @param screenLeft   The left-most world-coordinate of the current camera view.
     * @param screenBottom The bottom-most world-coordinate of the current camera view.
    */
    // og draw in the GameScreen class. this one only for rain.
    public void draw(SpriteBatch spriteBatch, float screenLeft, float screenBottom) {
        // Only execute the rendering loop if the weather state is active
        if (raining == true) {

            // Get the current frame from your Animation declared in Animations.java
            TextureRegion currentTexture = Animations.Rain.getKeyFrame(elapsedTime, true);

            // how large is one tile on the screen. need to do this because using the og
            // size would make the rain extremely small
            // again look at draw method in gamescreen
            /**
             * Dimension scaling
             * We multiply the raw texture pixels by GameScreen.SCALE to ensure
             * the rain looks appropriate relative to the game world tiles
             */
            float widthRainBlock = currentTexture.getRegionWidth() * GameScreen.SCALE;
            float heightRainBlock = currentTexture.getRegionHeight() * GameScreen.SCALE;

            /** 
             * Tiling loop
             * draw multiple blocks to fill the gameScreen with rain
             * Two-dimensional loop that fills the entire viewport width and height.
             * It offsets the drawing by screenLeft/screenBottom to ensure the rain
             * follows the camera as the player moves.
             */
            for (float x = 0; x < Gdx.graphics.getWidth(); x += widthRainBlock) {
                for (float y = 0; y < Gdx.graphics.getHeight(); y += heightRainBlock) {
                    // Render a single rain tile at the calculated offset
                    spriteBatch.draw(currentTexture, screenLeft + x, screenBottom + y, widthRainBlock, heightRainBlock);
                }
            }
        }

    }

    // --GETTERS AND SETTERS -- 

    public void setRaining(boolean raining) {
        this.raining = raining;
    }

    public boolean isRaining() {
        return raining;
    }

}