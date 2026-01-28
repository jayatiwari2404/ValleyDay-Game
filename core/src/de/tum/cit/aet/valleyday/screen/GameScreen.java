package de.tum.cit.aet.valleyday.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;

import de.tum.cit.aet.valleyday.ValleyDayGame;
import de.tum.cit.aet.valleyday.map.Collectibles;
import de.tum.cit.aet.valleyday.map.Crops;
import de.tum.cit.aet.valleyday.map.Debris;
import de.tum.cit.aet.valleyday.map.Demogorgan;
import de.tum.cit.aet.valleyday.map.Fence;
import de.tum.cit.aet.valleyday.map.Fog;
import de.tum.cit.aet.valleyday.map.GameMap;
import de.tum.cit.aet.valleyday.map.Grass;
import de.tum.cit.aet.valleyday.map.Player;
import de.tum.cit.aet.valleyday.map.Rain;
import de.tum.cit.aet.valleyday.map.WildlifeVisitors;
import de.tum.cit.aet.valleyday.texture.Drawable;



/**
 * The GameScreen class is responsible for rendering the gameplay screen.
 * It manages the OrthographicCamera, coordinate transformations, and the 
 * ordered rendering of all GameObjects from the GameMap.
 */
public class GameScreen implements Screen {

    
    /**
     * The size of a grid cell in pixels.
     * This allows us to think of coordinates in terms of square grid tiles
     * (e.g. x=1, y=1 is the bottom left corner of the map)
     * rather than absolute pixel coordinates.
     */
    public static final int TILE_SIZE_PX = 16;
    
    /**
     * The scale of the game.
     * This is used to make everything in the game look bigger or smaller.
     */
    public static final int SCALE = 4;

    private final ValleyDayGame game;
    private final SpriteBatch spriteBatch;
    private final GameMap map;
    private final Hud hud;
    private final OrthographicCamera mapCamera;
    private final Rain rain;

    /**
     * Constructor for GameScreen. Sets up the camera and font.
     *
     * @param game The main game class, used to access global resources and methods.
     */
    public GameScreen(ValleyDayGame game) {
        this.game = game;
        this.spriteBatch = game.getSpriteBatch();
        this.map = game.getMap();

        // HUD handles UI overlays (Quota, Time, Score) independently of map movement.
        this.hud = new Hud(spriteBatch, game.getSkin().getFont("font"), game.getMap());

        // Create and configure the camera for the game view
        this.mapCamera = new OrthographicCamera();
        this.mapCamera.setToOrtho(false);

        //Initialize the rain weather system
        this.rain = new Rain();    
    }
    
    /**
     * The render method is called every frame to render the game.
     * @param deltaTime The time in seconds since the last render.
     */
    @Override
    public void render(float deltaTime) {
        // Check for escape key press to go back to the menu
        //Pause when escape is pressed
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.goToMenu();
        }
        
        // Clear the previous frame from the screen, or else the picture smears
        ScreenUtils.clear(Color.BLACK);
        
        // Cap frame time to 250ms to prevent spiral of death
        float frameTime = Math.min(deltaTime, 0.250f);
        
        /*
         * Logic updates
        */
        // Update the map state
        map.tick(frameTime);
        //update the state of the rain
        rain.tick(frameTime);

        
        // Update the camera
        updateCamera();
        
        // Render the map on the screen
        renderMap();
        
        // Render the HUD on the screen
        hud.render();
    }
    
    /**
     * Updates the camera to match the current state of the game.
     * Currently, this just centers the camera at the origin.
     */
    private void updateCamera() {
        mapCamera.setToOrtho(false/*, Gdx.graphics.getWidth(), Gdx.graphics.getHeight()*/);
        
        float playerX = map.getPlayer().getX() * TILE_SIZE_PX * SCALE;
        float playerY = map.getPlayer().getY() * TILE_SIZE_PX * SCALE;

        float hMarginX = Gdx.graphics.getWidth() * 0.1f;
        float vMarginY = Gdx.graphics.getHeight() * 0.1f;

        //if player moves to the left margin
        if (playerX < mapCamera.position.x - ((Gdx.graphics.getWidth() / 2) - hMarginX)) {
            mapCamera.position.x = playerX + (Gdx.graphics.getWidth() / 2 - hMarginX);
        }
        //if player move to the right margin
        if (playerX > mapCamera.position.x + ((Gdx.graphics.getWidth() / 2) - hMarginX)) {
            mapCamera.position.x = playerX - ((Gdx.graphics.getWidth() / 2) - hMarginX);
        }
        //if player move to the upper margin
        if (playerY > mapCamera.position.y + ((Gdx.graphics.getHeight() / 2) - vMarginY)) {
            mapCamera.position.y = playerY - ((Gdx.graphics.getHeight() / 2) - vMarginY);
        }
        //if player move to the lower margin
        if (playerY < mapCamera.position.y - ((Gdx.graphics.getHeight() / 2) - vMarginY)) {
            mapCamera.position.y = playerY + ((Gdx.graphics.getHeight() / 2) - vMarginY);
        }       



        //mapCamera.position.x = 3.5f * TILE_SIZE_PX * SCALE;
        //mapCamera.position.y = 3.5f * TILE_SIZE_PX * SCALE;
        mapCamera.update(); // This is necessary to apply the changes
    }

    
    /**
     * Renders all game entities in layers.
     * Rendering order is crucial: Lower layers (Grass) must be drawn before 
     * higher layers (Player, Fog) to ensure correct depth.
    */
    private void renderMap() {
        // This configures the spriteBatch to use the camera's perspective when rendering
        spriteBatch.setProjectionMatrix(mapCamera.combined);
        // Start drawing
        spriteBatch.begin();
        

        //Render Grass
        for (Grass grass: map.getGrass()) {
            draw(spriteBatch, grass);
        }

        /** 
         * Render Obstacles
        */
        for(Debris debris: map.getDebris()){
            draw(spriteBatch, debris);
        }
        for (Fence fence: map.getFences()){
            draw(spriteBatch, fence);
        }

        /** 
         * Render Exit
         * null check : because exit will only exits after we clear the debris on it 
        */
        if(map.getExit() != null){
            draw (spriteBatch, map.getExit());
        }

        //Render Collectibles 
        for(Collectibles collectible : map.getCollectibles()){
            draw(spriteBatch, collectible);
        }

        //Render Crops
        for (Crops crop: map.getCrops()) {
            draw(spriteBatch, crop);
        }

        //Render Wildlife
        for (WildlifeVisitors wildlifeVisitor: map.getWildlife()){
            draw(spriteBatch, wildlifeVisitor);
        }

        /**
         * Render Boss entity
         * null check: because boss will only render when the spawn criteria is met:
         * 
        */ 
        if(map.getDemogorgan() != null){
            draw(spriteBatch, map.getDemogorgan());
        }

        /**
         * Render Hut hiding the Boss entity
         * null check: because hut spawning is based on chance, and not guaranteed
         */
        if(map.getHut() != null){
        draw(spriteBatch, map.getHut());
        }

        /**
         * Render Player
         */
        draw (spriteBatch, map.getPlayer());
        
        /**
         * Render ScareCrow
         * null check: becasue ScareCrow spawning is also based on chance, and not guaranteed.
         */
        if(map.getScareCrow() != null) {
            draw(spriteBatch, map.getScareCrow());
        }

        //Render the fog at the end so nothing is visible to the player
        for (Fog fog: map.getFogOfWar()) {
            draw(spriteBatch, fog);
        }
        

        /**
         * Render the rain on the screen 
         * Toggles randomly for a period of 10 seconds per occurance
         * Random occurance logic in the GameMap tick method (approx ln 500)
        */
        if(map.isRaining() == true){
            this.rain.setRaining(true);
        }
        else{
            this.rain.setRaining(false);
        }
        float screenLeft = (mapCamera.position.x - Gdx.graphics.getWidth()/2);
        float screenBottom =  (mapCamera.position.y - Gdx.graphics.getHeight()/2);
        rain.draw(spriteBatch, screenLeft, screenBottom);
        
        
        // Finish drawing, i.e. send the drawn items to the graphics card
        spriteBatch.end();
    }
    
    /**
     * Draws this object on the screen.
     * The texture will be scaled by the game scale and the tile size.
     * This should only be called between spriteBatch.begin() and spriteBatch.end(), e.g. in the renderMap() method.
     * @param spriteBatch The SpriteBatch to draw with.
     */
    private static void draw(SpriteBatch spriteBatch, Drawable drawable) {
        TextureRegion texture = drawable.getCurrentAppearance();
        // Drawable coordinates are in tiles, so we need to scale them to pixels
        float x = drawable.getX() * TILE_SIZE_PX * SCALE;
        float y = drawable.getY() * TILE_SIZE_PX * SCALE;
        // Additionally scale everything by the game scale
        float widthPlayer = texture.getRegionWidth() * SCALE;
        float heightPlayer = texture.getRegionHeight() * SCALE;
        //texture.getRegionWidth() and texture.getRegionHeight() changed to 16 to force everything to render at standard 16x16 tile size.
        float width = 16 * SCALE;
        float height = 16 * SCALE;
        if(drawable instanceof Player) {
            spriteBatch.draw(texture, x, y, widthPlayer, heightPlayer);
        }
        else if(drawable instanceof Demogorgan){
            spriteBatch.draw(texture, x, y, width*2, height*3); 
        }
        else if (drawable instanceof Fog) {
            // multiply by 1.5 to ensure there's no spaces/gaps between fog
            spriteBatch.draw(texture, x, y, width*1.5f, height*1.5f);
        }
        else{
        spriteBatch.draw(texture, x, y, width, height);
    }
}
    
    /**
     * Called when the window is resized.
     * This is where the camera is updated to match the new window size.
     * @param width The new window width.
     * @param height The new window height.
     */
    @Override
    public void resize(int width, int height) {
        mapCamera.setToOrtho(false, width, height);
        hud.resize(width, height);
    }

    // Unused methods from the Screen interface
    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void show() {

    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
    }

    

}