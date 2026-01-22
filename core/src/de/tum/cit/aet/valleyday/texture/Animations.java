package de.tum.cit.aet.valleyday.texture;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Contains all animation constants used in the game.
 * It is good practice to keep all textures and animations in constants to avoid
 * loading them multiple times.
 * These can be referenced anywhere they are needed.
 */
public class Animations {

        /**
         * The animation for the character walking down.
         */
        public static final Animation<TextureRegion> CHARACTER_WALK_DOWN = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 1),
                        SpriteSheet.CHARACTER.at(1, 2),
                        SpriteSheet.CHARACTER.at(1, 3),
                        SpriteSheet.CHARACTER.at(1, 4));

        public static final Animation<TextureRegion> CHARACTER_WALK_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 1),
                        SpriteSheet.CHARACTER.at(3, 2),
                        SpriteSheet.CHARACTER.at(3, 3),
                        SpriteSheet.CHARACTER.at(3, 4));

        public static final Animation<TextureRegion> CHARACTER_WALK_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 1),
                        SpriteSheet.CHARACTER.at(2, 2),
                        SpriteSheet.CHARACTER.at(2, 3),
                        SpriteSheet.CHARACTER.at(2, 4));

        public static final Animation<TextureRegion> CHARACTER_WALK_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 1),
                        SpriteSheet.CHARACTER.at(4, 2),
                        SpriteSheet.CHARACTER.at(4, 3),
                        SpriteSheet.CHARACTER.at(4, 4));

        /**
         * The animation for the character Shooing the wildlife visitor.
         */

        public static final Animation<TextureRegion> CHARACTER_SHOO_DOWN = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 6),
                        SpriteSheet.CHARACTER.at(1, 7),
                        SpriteSheet.CHARACTER.at(1, 8));

        public static final Animation<TextureRegion> CHARACTER_SHOO_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 6),
                        SpriteSheet.CHARACTER.at(2, 7),
                        SpriteSheet.CHARACTER.at(2, 8));

        public static final Animation<TextureRegion> CHARACTER_SHOO_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 6),
                        SpriteSheet.CHARACTER.at(3, 7),
                        SpriteSheet.CHARACTER.at(3, 8));

        public static final Animation<TextureRegion> CHARACTER_SHOO_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 6),
                        SpriteSheet.CHARACTER.at(4, 7),
                        SpriteSheet.CHARACTER.at(4, 8));

        /**
         * The animation for the character Shooing the wildlife visitor while running.
         */
        public static final Animation<TextureRegion> CHARACTER_SHOO_DOWN_MOVING = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(1, 10),
                        SpriteSheet.CHARACTER.at(1, 11),
                        SpriteSheet.CHARACTER.at(1, 12),
                        SpriteSheet.CHARACTER.at(1, 13));

        public static final Animation<TextureRegion> CHARACTER_SHOO_RIGHT_MOVING = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(2, 10),
                        SpriteSheet.CHARACTER.at(2, 11),
                        SpriteSheet.CHARACTER.at(2, 12),
                        SpriteSheet.CHARACTER.at(2, 13));

        public static final Animation<TextureRegion> CHARACTER_SHOO_UP_MOVING = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(3, 10),
                        SpriteSheet.CHARACTER.at(3, 11),
                        SpriteSheet.CHARACTER.at(3, 12),
                        SpriteSheet.CHARACTER.at(3, 13));

        public static final Animation<TextureRegion> CHARACTER_SHOO_LEFT_MOVING = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(4, 10),
                        SpriteSheet.CHARACTER.at(4, 11),
                        SpriteSheet.CHARACTER.at(4, 12),
                        SpriteSheet.CHARACTER.at(4, 13));

        /**
         * The animation for the character using a shovel/digging.
         */
        public static final Animation<TextureRegion> CHARACTER_SHOVEL_DOWN = new Animation<>(.1f,
                        SpriteSheet.CHARACTER.at(5, 1.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(5, 3.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(5, 5.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(5, 7.5f, 1, 1));

        public static final Animation<TextureRegion> CHARACTER_SHOVEL_UP = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(6, 1.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(6, 3.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(6, 5.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(6, 7.5f, 1, 1));

        public static final Animation<TextureRegion> CHARACTER_SHOVEL_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(7, 1.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(7, 3.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(7, 5.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(7, 7.5f, 1, 1));

        public static final Animation<TextureRegion> CHARACTER_SHOVEL_LEFT = new Animation<>(0.1f,
                        SpriteSheet.CHARACTER.at(8, 1.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(8, 3.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(8, 5.5f, 1, 1),
                        SpriteSheet.CHARACTER.at(8, 7.5f, 1, 1));

        public static final Animation<TextureRegion> CHICKEN_WALKING_RIGHT = new Animation<>(0.1f,
                        SpriteSheet.FARM_THINGS.at(1, 1),
                        SpriteSheet.FARM_THINGS.at(1, 2),
                        SpriteSheet.FARM_THINGS.at(1, 3));

        public static final Animation<TextureRegion> CHICKEN_DESTROY_CROP = new Animation<>(0.1f,
                        SpriteSheet.FARM_THINGS.at(2, 1),
                        SpriteSheet.FARM_THINGS.at(2, 2));

        public static final Animation<TextureRegion> DEMOGORGAN1_WALK_RIGHT = new Animation<>(0.3f,
                        SpriteSheet.DEMOGORGAN1.at(1.35f, 2.25f, 5, 4),
                        SpriteSheet.DEMOGORGAN1.at(5.5f, 2.25f, 5, 4));

                        //rain
        public static final Animation<TextureRegion> Rain = new Animation<>(0.1f, 
                SpriteSheet.RAIN.at(1, 1, 8, 6.5f),
                SpriteSheet.RAIN.at(1, 9, 8, 6.5f),
                SpriteSheet.RAIN.at(1, 17, 8, 6.5f),
                SpriteSheet.RAIN.at(1, 25, 8, 6.5f));
}

