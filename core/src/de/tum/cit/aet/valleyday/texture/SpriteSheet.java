package de.tum.cit.aet.valleyday.texture;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Enumerates all spritesheets used in the game and provides helper methods for grabbing texture regions from them.
 * It is assumed that every spritesheet has some standard grid size which can be used for easier coordinate specification.
 * See the assets/texture folder for the actual texture files (plus some more samples which are not enumerated here).
 * Feel free to add your own spritesheets and use them in the game!
 *
 * @see Texture a whole image
 * @see TextureRegion a part of an image
 */
public enum SpriteSheet {
    
    /** The character spritesheet, which has a grid size of 16x32. */
    CHARACTER("character.png", 16, 32),
    /** The basic tiles spritesheet, which has a grid size of 16x16. */
    BASIC_TILES("basictiles.png", 16, 16),

    /**The spritesheet, for objects */
    OBJECTS("objects.png", 16, 16),

    /** Gate sprites */
    FANCE_GATE("Fance_Gate.png", 16, 16), 

    /* Animal and farming sprites (chickens) */
    FARM_THINGS("farmthings.png", 16, 16),

    /*SpriteSheet for basics which consist of shovel and watering can */
    BASICS("basics.png", 16, 16),

    /* */
    OUTSIDE("outside.png", 16, 16),

    /*Spritesheet for all the crops */
    CROPS("crops.png", 32, 32),

    /*Spritesheet for all exit locked and unlocked */
    DOOR("Door.png", 16, 16),

    DEMOGORGAN1("Demogorgan1.png", 20, 40),

    DEMOGORGAN2("Demogorgan2.png", 16, 32),
    BADGES("badges.png", 16, 19),
    RAIN("rain.png", 16, 16),
    FOG("fognb.png", 16, 16),
    SCARECROW("scarecrow.png", 16, 16);


    
    private final Texture spritesheet;
    private final int width;
    private final int height;
    
    /**
     * Constructor for each variant of this enum.
     * Every SpriteSheet has a corresponding file, width, and height.
     * @param filename the filename of the spritesheet
     * @param width the width of a single grid cell
     * @param height the height of a single grid cell
     */
    SpriteSheet(String filename, int width, int height) {
        this.spritesheet = new Texture(Gdx.files.internal("texture/" + filename));
        this.width = width;
        this.height = height;
    }

    
    
    /**
     * Returns the TextureRegion at the specified row and column (1-based coordinates)
     * according to the grid specified by {@code this.width} and {@code this.height}.
     * This method assumes the size of the texture to be a single grid cell.
     * Keep in mind that since spritesheet textures typically start in the top-left corner,
     * the row index starts at 1 at the top and the column index starts at 1 on the left.
     *
     * @param row the row of the texture to fetch, starting from 1 at the TOP of the spritesheet
     * @param column the column of the texture to fetch, starting from 1 on the LEFT of the spritesheet
     * @return the texture
     */
    public TextureRegion at(int row, int column) {
        return new TextureRegion(
                spritesheet,
                (column - 1) * this.width,
                (row - 1) * this.height,
                this.width,
                this.height
        );
    }

    public TextureRegion at(float row, float column, float widthInCells, float heightInCells) {
    return new TextureRegion(
            spritesheet,
            /*(column - 1) * this.width,
            (row - 1) * this.height,
            this.width * widthInCells,
            this.height * heightInCells*/
            //changed to allow non int proportions of a png to be taken as TextureRegion (eg: watering can)
            Math.round((column - 1) * this.width),
            Math.round((row - 1) * this.height),
            Math.round(this.width * widthInCells),
            Math.round(this.height * heightInCells)
    );
}
    
}
