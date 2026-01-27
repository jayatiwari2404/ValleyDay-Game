package de.tum.cit.aet.valleyday;

import java.io.IOException;
import java.util.Map;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import de.tum.cit.aet.valleyday.audio.MusicTrack;
import de.tum.cit.aet.valleyday.map.Coordinate;
import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.map.MapLoader;
import de.tum.cit.aet.valleyday.screen.GameLostScreen;
import de.tum.cit.aet.valleyday.screen.GameScreen;
import de.tum.cit.aet.valleyday.screen.GameWonScreen;
import de.tum.cit.aet.valleyday.screen.MenuScreen;
import games.spooky.gdx.nativefilechooser.NativeFileChooser;
import games.spooky.gdx.nativefilechooser.NativeFileChooserCallback;
import games.spooky.gdx.nativefilechooser.NativeFileChooserConfiguration;

/**
 * The ValleyDayGame class represents the core of the Valley Day game.
 * It manages the screens and global resources like SpriteBatch and Skin.
 */
public class ValleyDayGame extends Game {

    /**
     * Sprite Batch for rendering game elements.
     * This eats a lot of memory, so we only want one of these.
     */
    private SpriteBatch spriteBatch;

    /** The game's UI skin This is used to style the game's UI elements. */
    private Skin skin;

    /**
     * The file chooser for loading map files from the user's computer.
     * This will give you access to a {@link com.badlogic.gdx.files.FileHandle}
     * object,
     * which you can use to read the contents of the map file as a String, and then
     * parse it into a {@link GameMap}.
     */
    private final NativeFileChooser fileChooser;

    /**
     * The map. This is where all the game objects are stored.
     * This is owned by {@link ValleyDayGame} and not by {@link GameScreen}
     * because the map should not be destroyed if we temporarily switch to another
     * screen.
     */
    private GameMap map;


    //Custome continueAfterLoDING FLAG -flag for multiday progression system
    private boolean continueAfterLoading = false;


    //attribute to track the game in multiday  game
    private int levels;

    //list which consist of the multiday Game levels
    //private List<FileHandle> gameLevels;

    //arrays for multiday game levels
    private FileHandle[] gameLevels = {
        new FileHandle("maps/map-1.properties"),
        new FileHandle("maps/map-6.properties"),
        new FileHandle("maps/map-7.properties"),
    };

    /**
     * Constructor for ValleyDayGame.
     *
     * @param fileChooser The file chooser for the game, typically used in desktop
     *                    environment.
     */
    public ValleyDayGame(NativeFileChooser fileChooser) {
        this.fileChooser = fileChooser;
    }

    /**
     * Called when the game is created. Initializes the SpriteBatch and Skin.
     * During the class constructor, libGDX is not fully initialized yet.
     * Therefore this method serves as a second constructor for the game,
     * and we can use libGDX resources here.
     */
    @Override
    public void create() {
        this.spriteBatch = new SpriteBatch(); // Create SpriteBatch for rendering
        this.skin = new Skin(Gdx.files.internal("skin/craftacular/craftacular-ui.json")); // Load UI skin
        this.map = new GameMap(this, new java.util.HashMap<>()); // Create a new game map (you should change this to
                                                                 // load the map from a file
        // instead)
        MusicTrack.BACKGROUND2.play(); // Play some background music
        goToMenu(); // Navigate to the menu screen
    }

    /**
     * Switches to the menu screen.
     */
    public void goToMenu() {
        this.setScreen(new MenuScreen(this)); // Set the current screen to MenuScreen
    }

    /**
     * Switches to the game screen.
     */
    public void goToGame() {
        this.setScreen(new GameScreen(this)); // Set the current screen to GameScreen
    }

    //Switches to GameLost screen
    public void goToGameLostScreen(){
        this.setScreen(new GameLostScreen(this));
    }

    //Switches to GameWon screen
    public void goToGameWonScreen(){
        this.setScreen(new GameWonScreen(this));
    }

    /** Returns the skin for UI elements. */
    public Skin getSkin() {
        return skin;
    }

    /** Returns the main SpriteBatch for rendering. */
    public SpriteBatch getSpriteBatch() {
        return spriteBatch;
    }

    /** Returns the current map, if there is one. */
    public GameMap getMap() {
        return map;
    }

        public boolean isContinueAfterLoading() {
        return continueAfterLoading;
    }

    public void setContinueAfterLoading(boolean continueAfterLoading) {
        this.continueAfterLoading = continueAfterLoading;
    }


    /**
     * Switches to the given screen and disposes of the previous screen.
     * 
     * @param screen the new screen
     */
    @Override
    public void setScreen(Screen screen) {
        Screen previousScreen = super.screen;
        super.setScreen(screen);
        if (previousScreen != null) {
            previousScreen.dispose();
        }
    }

    /** Cleans up resources when the game is disposed. */
    @Override
    public void dispose() {
        getScreen().hide(); // Hide the current screen
        getScreen().dispose(); // Dispose the current screen
        spriteBatch.dispose(); // Dispose the spriteBatch
        skin.dispose(); // Dispose the skin
    }

    // workplaceworkplaceworkplaceworkplaceworkplaceworkplaceworkplaceworkplaceworkplaceworkplace

    /**
     * Opens a native file chooser dialog to allow the user to select a map file.
     * This method configures the file picker to start in the user's external
     * On success: Parses the file via {@link MapLoader}, initializes a new
     * {@link GameMap}, and transitions to the game screen.</li>
     *  On cancellation: Logs the event without changing the current state
     * On error: Logs the exception details to the application error log
     */

    public void loadMapFromChooser() {

        // Here we are creating a configuration object for the filepicker settings
        NativeFileChooserConfiguration settings = new NativeFileChooserConfiguration();

        // Instructions for the users when the file picker opens
        settings.title = "Select a Map file to load";

        // Setting a starting directory
        settings.directory = Gdx.files.absolute(Gdx.files.getExternalStoragePath());

        // filter by the type of file(filetype)- text/plain is a filter any file that
        // contains only basic characters
        // without any special formatting. (eg : bold text or color)
        settings.mimeFilter = "Text/Plain";

        // set the starting directory for the file picker
        fileChooser.chooseFile(settings, new NativeFileChooserCallback() {

            // If file choosen successfully
            @Override
            public void onFileChosen(FileHandle file) {
                try {

                    // here we have initialised a map : parsedMap - initialised it with the return
                    // value of our custome maploader method
                    // from the MapLoader class
                    Map<Coordinate, Integer> parsedMap = MapLoader.mapLoader(file);

                    // here we have created a new GameMap with the data from parsedMap
                    map = new GameMap(ValleyDayGame.this, parsedMap);
                    goToGame();
                    continueAfterLoading = true;
                } catch (IOException e) {
                    Gdx.app.error("MapLoader", "failed to load maps : " + e.getMessage());
                }
            }

    

            // If the user cancels the filechoosing operation
            @Override
            public void onCancellation() {
                Gdx.app.log("filePicker", "Map file selection cancelled");
            }

            // If there is an error while choosing the file such as - INVALID FILE FORMAT
            @Override
            public void onError(Exception e) {
                Gdx.app.error("filePicker", "Error occured : " + e.getMessage());
            }
        });

    }
     /**
     * Loads and starts a specific level in the multiday game progression.
     * This method is used to advance through the predefined sequence of maps
     * as the player completes each day.
     * 
     * @param levels
     */

    public void multidayGame(int levels){
        try {

            Map<Coordinate, Integer> parsedMap = MapLoader.mapLoader(gameLevels[levels - 1]);
            map = new GameMap(ValleyDayGame.this, parsedMap);
            goToGame();
        } 
        
        catch (IOException e) {
            Gdx.app.error("MapLoader", "failed to load maps : " + e.getMessage());
        }

     

    }


    public void setLevels(int levels) {
        this.levels = levels;
    }

    public int getLevels() {
        return levels;
    }

     public FileHandle[] getGameLevels() {
        return gameLevels;
    }

    public void continueGame() {
        
    }
}
