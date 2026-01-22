package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.screen.GameScreen;
import de.tum.cit.aet.valleyday.texture.Animations;

public class Rain {

    private float elapsedTime;
    private boolean raining;

    public Rain() {
        this.elapsedTime = 0;
        this.raining = false;
    }

    public void tick(float frameTime) {
        this.elapsedTime += frameTime;
    }

    // og draw in the GameScreen class. this one only for rain.
    public void draw(SpriteBatch spriteBatch, float screenLeft, float screenBottom) {
        if (raining == true) {
            // Get the current frame from your Animation declared in Animations.java
            TextureRegion currentTexture = Animations.Rain.getKeyFrame(elapsedTime, true);

            // how large is one tile on the screen. need to do this because using the og
            // size would make the rain extremely small
            // again look at draw method in gamescreen
            float widthRainBlock = currentTexture.getRegionWidth() * GameScreen.SCALE;
            float heightRainBlock = currentTexture.getRegionHeight() * GameScreen.SCALE;

            // Tiling loop
            // draw multiple blocks to fill the gameScreen with rain
            for (float x = 0; x < Gdx.graphics.getWidth(); x += widthRainBlock) {
                for (float y = 0; y < Gdx.graphics.getHeight(); y += heightRainBlock) {
                    spriteBatch.draw(currentTexture, screenLeft + x, screenBottom + y, widthRainBlock, heightRainBlock);
                }
            }
        }

    }

    public void setRaining(boolean raining) {
        this.raining = raining;
    }

    public boolean isRaining() {
        return raining;
    }

}