package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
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

public class GameWonScreen implements Screen {
    private final Stage stage;

    public GameWonScreen(ValleyDayGame game) {
        var camera = new OrthographicCamera();
        camera.zoom = 1.5f; // Set camera zoom for a closer view

        Viewport viewport = new ScreenViewport(camera); // Create a viewport with the camera
        stage = new Stage(viewport, game.getSpriteBatch()); // Create a stage for UI elements

        Table table = new Table(); // Create a table for layout
        table.setFillParent(true); // Make the table fill the stage
        stage.addActor(table); // Add the table to the stage

        Player player = game.getMap().getPlayer();

        // Add a label as a title
        table.add(new Label("Look at you! you've won the game", game.getSkin(), "title")).padBottom(80).row();

        // Get the TextureRegion from the player class
        TextureRegion badge = player.badgesSystem();

        // wrap the texture in an image so the stage can draw it as otherwise it is not
        // possible
        Image badgeImage = new Image(badge);

        // Add to table, you can set a specific size here (e.g., 128x128 pixels)
        table.add(badgeImage).size(150, 150).padBottom(80).row();

        table.add(new Label("Total Score: " + player.scoringSystem(), game.getSkin(), "title")).padBottom(80).row();

        MusicTrack.ENDERMAN.play();
        MusicTrack.BACKGROUND2.stop();

        if (game.getLevels() > 0 && game.getLevels() < game.getGameLevels().length) {
            TextButton nextLevel = new TextButton(((game.getLevels() < game.getGameLevels().length - 1) ? "Next Level" : "Final level"), game.getSkin());
            table.add(nextLevel).width(300).row();
            nextLevel.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    game.setLevels(game.getLevels() + 1);
                    game.multidayGame(game.getLevels());
                    MusicTrack.ENDERMAN.stop();
                    MusicTrack.BACKGROUND2.play();
                    
                }
            });

        }

        // Create and add a button to go to the game screen
        TextButton goToMenuButton = new TextButton("Go to Menu", game.getSkin());
        table.add(goToMenuButton).width(300).row();
        goToMenuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.goToMenu();// Change to the game screen when button is pressed
                MusicTrack.ENDERMAN.stop();
                MusicTrack.BACKGROUND2.play();
            }
        });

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

    @Override
    public void dispose() {
        // Dispose of the stage when screen is disposed
        stage.dispose();
    }

    @Override
    public void show() {
        // Set the input processor so the stage can receive input events
        Gdx.input.setInputProcessor(stage);
    }

    // The following methods are part of the Screen interface but are not used in
    // this screen.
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
