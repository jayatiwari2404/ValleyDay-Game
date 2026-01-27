package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import de.tum.cit.aet.valleyday.ValleyDayGame;
import de.tum.cit.aet.valleyday.audio.MusicTrack;
import de.tum.cit.aet.valleyday.map.Player;

/**
 * GameLostScreen is displayed when the player fails a level.
 * It provides contextual feedback based on the cause of failure (Wildlife, Boss entity, or Time).
 * UI ARCHITECTURE:
 * - Uses Scene2D Stage for event handling.
 * - Uses Table for responsive layout management.
 * - Handles audio transitions between game-over loops and background music.
*/
public class GameLostScreen implements Screen {

    /** The stage where all UI actors (labels, buttons) are hosted. */
    private final Stage stage;

    public GameLostScreen(ValleyDayGame game) {
        // Setup camera and viewport for consistent UI scaling
        var camera = new OrthographicCamera();
        camera.zoom = 1.5f; // Set camera zoom for a closer view

        Viewport viewport = new ScreenViewport(camera); // Create a viewport with the camera
        stage = new Stage(viewport, game.getSpriteBatch()); // Create a stage for UI elements

        Table table = new Table(); // Create a table for layout
        table.setFillParent(true); // Make the table fill the stage
        stage.addActor(table); // Add the table to the stage

        // Retrieve player state to determine the Losing Message
        Player player = game.getMap().getPlayer();

        /**
         * Displays a specific message depending on how the player lost.
         */
        if (player.isWildlifeTouchesPlayer()) {
            // Add a label as a title
            table.add(new Label("Oops! The chickens aren't so friendly!", game.getSkin(), "title")).padBottom(80).row();
        } else if (player.isDemogorganTouchesPlayer()) {
            table.add(new Label("Beware of the Upside Down", game.getSkin(), "title")).padBottom(80).row();
            MusicTrack.STRANGERTHINGS.play();
        } else if (player.isRanOutOfTime()) {
            table.add(new Label("Oops, You gotta be faster!", game.getSkin(), "title")).padBottom(80).row();
        } else {
            // Fallback in case neither flag is set
            table.add(new Label("Game Over!", game.getSkin(), "title")).padBottom(80).row();
        }

        /**
         * RETRY FUNCTIONALITY: bonus:
         * Allows players to restart the current level if they are in a multiday game session.
         */
        if (game.getLevels() > 0) {
            TextButton retry = new TextButton("Retry", game.getSkin());
            table.add(retry).width(300).row();
            retry.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    game.multidayGame(game.getLevels());
                    MusicTrack.STRANGERTHINGS.stop();
                    MusicTrack.BACKGROUND2.play();
                }
            });
        }

        /**
         * NAVIGATION:
         * Provides a button to exit the session and return to the main menu.
        */
        // Create and add a button to go to the game screen
        TextButton goToMenuButton = new TextButton("Go to Menu", game.getSkin());
        table.add(goToMenuButton).width(300).row();
        goToMenuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.goToMenu();// Change to the game screen when button is pressed
                MusicTrack.STRANGERTHINGS.stop();
                MusicTrack.BACKGROUND2.play();
            }
        });
        //Transition from gameplay music to game-over sound effects
        MusicTrack.BACKGROUND2.stop();
        MusicTrack.GAMEOVER.play();

    }

    /**
     * The render method is called every frame to render the menu screen.
     * It clears the screen and draws the stage.
     * 
     * @param deltaTime The time in seconds since the last render.
     */
    @Override
    public void render(float deltaTime) {
        float frameTime = Math.min(deltaTime, 0.250f); // Cap frame time to 250ms to prevent spiral of death
                                                       // ScreenUtils.clear(Color.BLACK);
        ScreenUtils.clear(Color.BLACK);
        stage.act(frameTime); // Update the stage
        stage.draw(); // Draw the stage
    }

    /**
     * Resize the stage when the screen is resized.
     * 
     * @param width  The new width of the screen.
     * @param height The new height of the screen.
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true); // Update the stage viewport on resize
    }

    /**
     * Cleans up resources when the screen is no longer needed.
    */
    @Override
    public void dispose() {
        // Dispose of the stage when screen is disposed
        stage.dispose();
    }

    /**
     * Ensures input is routed to the stage when this screen becomes active.
    */
    @Override
    public void show() {
        // Set the input processor so the stage can receive input events
        Gdx.input.setInputProcessor(stage);
    }


    
    /*  
     * The following methods are part of the Screen interface but are not used in
     * this screen. 
    */
    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

}
