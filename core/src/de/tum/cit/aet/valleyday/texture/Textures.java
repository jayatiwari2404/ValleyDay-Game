package de.tum.cit.aet.valleyday.texture;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Contains all texture constants used in the game.
 * It is good practice to keep all textures and animations in constants to avoid loading them multiple times.
 * These can be referenced anywhere they are needed.
 */
public class Textures {
    
    public static final TextureRegion FLOWERS = SpriteSheet.BASIC_TILES.at(2, 5);

    public static final TextureRegion CHEST = SpriteSheet.BASIC_TILES.at(5, 5);

    public static final TextureRegion FENCE = SpriteSheet.OBJECTS.at(1, 21, 2, 2);

    public static final TextureRegion Debris = SpriteSheet.OBJECTS.at(13, 13, 2, 2);

    public static final TextureRegion CHICKEN = SpriteSheet.FARM_THINGS.at(1, 1);

    public static final TextureRegion GRASS = SpriteSheet.BASIC_TILES.at(2, 4);

    public static final TextureRegion SHOVEL = SpriteSheet.BASICS.at(2.2f, 7, 1, 2.35f); 

    public static final TextureRegion FERTILIZER = SpriteSheet.FARM_THINGS.at(4, 4); 

    public static final TextureRegion WATERING_CAN = SpriteSheet.BASICS.at(2.2f, 12.8f, 1.1f, 1.3f); 

    public static final TextureRegion CROPS_SEED = SpriteSheet.CROPS.at(2.25f, 1, 1, 1);

    public static final TextureRegion CROPS_SPROUT = SpriteSheet.CROPS.at(6, 1);

    public static final TextureRegion CROPS_MATURE = SpriteSheet.CROPS.at(8, 1);

    public static final TextureRegion CROPS_ROTTEN= SpriteSheet.CROPS.at(10, 1);

    public static final TextureRegion EXIT_LOCKED = SpriteSheet.DOOR.at(2, 1);

    public static final TextureRegion EXIT_UNLOCKED = SpriteSheet.DOOR.at(1.5f, 3, 1, 1.5f);

    public static final TextureRegion PLAYER_STATIONARY_DOWN = SpriteSheet.CHARACTER.at(1, 1);

    public static final TextureRegion PLAYER_STATIONARY_RIGHT = SpriteSheet.CHARACTER.at(2, 1);

    public static final TextureRegion PLAYER_STATIONARY_UP = SpriteSheet.CHARACTER.at(3, 1);

    public static final TextureRegion PLAYER_STATIONARY_LEFT = SpriteSheet.CHARACTER.at(4, 1);

    public static final TextureRegion ROCK = SpriteSheet.OUTSIDE.at(1, 5);

    public static final TextureRegion HUT = SpriteSheet.FARM_THINGS.at(5, 5, 2, 2);

    public static final TextureRegion BADGES_GOLD = SpriteSheet.BADGES.at(10.5f, 2.5f, 7.5f,8.5f);

    public static final TextureRegion BADGES_SILVER = SpriteSheet.BADGES.at(10.5f, 13.5f, 7.5f,8.5f);

    public static final TextureRegion BADGES_BRONZE = SpriteSheet.BADGES.at(10.5f, 24.5f, 7.5f,8.5f);

    public static final TextureRegion FOG = SpriteSheet.FOG.at(1,1, 7f, 7f);

     public static final TextureRegion SCARECROW = SpriteSheet.SCARECROW.at(5, 7, 9.5f, 13.5f);

     public static final TextureRegion PUMBAA = SpriteSheet.CREATURES.at(18, 1);

     public static final TextureRegion PUMPKIN_SEED = SpriteSheet.CROPS.at(2, 28);

    public static final TextureRegion PUMPKIN_SPROUTS = SpriteSheet.CROPS.at(6, 28);

    public static final TextureRegion PUMPKIN_MATURE = SpriteSheet.CROPS.at(8, 28);

    public static final TextureRegion PUMPKIN_ROTTEN = SpriteSheet.CROPS.at(10, 28);

    public static final TextureRegion TOMATO_SEED = SpriteSheet.CROPS.at(12, 29);

    public static final TextureRegion TOMATO_SPROUTS = SpriteSheet.CROPS.at(15.75f, 29, 1, 1.25f);

    public static final TextureRegion TOMATO_MATURE = SpriteSheet.CROPS.at(17.75f, 29, 1, 1.25f);

    public static final TextureRegion TOMATO_ROTTEN = SpriteSheet.CROPS.at(19.75f, 29, 1, 1.25f);

    public static final TextureRegion DROUGHT_GRASS = SpriteSheet.BASIC_TILES.at(2, 3);

    public static final TextureRegion POTATOES_SEED = SpriteSheet.CROPS.at(2.25f, 4,1,1);

    public static final TextureRegion POTATOES_SPROUTS = SpriteSheet.CROPS.at(6, 4);

    public static final TextureRegion POTATOES_MATURE = SpriteSheet.CROPS.at(8,4);

    public static final TextureRegion POTATOES_ROTTEN = SpriteSheet.CROPS.at(10, 4);

    public static final TextureRegion CORN_SEED = SpriteSheet.CROPS.at(2, 31);

    public static final TextureRegion CORN_SPROUTS = SpriteSheet.CROPS.at(3.5f, 31, 1, 1.5f);

    public static final TextureRegion CORN_MATURE = SpriteSheet.CROPS.at(7, 31, 1, 2);

    public static final TextureRegion CORN_ROTTEN = SpriteSheet.CROPS.at(9, 31, 1, 2);

    public static final TextureRegion GOLDENCROP_SEED = SpriteSheet.CROPS.at(2, 22);

    public static final TextureRegion GOLDENCROP_SPROUTS = SpriteSheet.CROPS.at(6, 22);

    public static final TextureRegion GOLDENCROP_MATURE = SpriteSheet.CROPS.at(8, 22);

    public static final TextureRegion GOLDENCROP_ROTTEN = SpriteSheet.CROPS.at(10, 22);


    




}
