    package de.tum.cit.aet.valleyday.map;

    import com.badlogic.gdx.graphics.g2d.TextureRegion;
    import com.badlogic.gdx.math.Vector2;
    import com.badlogic.gdx.physics.box2d.World;

    import de.tum.cit.aet.valleyday.texture.Animations;

    /**
    * The Demogorgan is a high-threat WildlifeVisitor that actively pursues the player.
    * Unlike standard wildlife that wanders randomly, this entity uses target-tracking
    * logic to calculate a pursuit velocity toward the player's current coordinates.
    * Implementation:
    * Movement: Linear velocity set in the direction of player and away if within the range of a scarecrow
    * Logic: Direct pursuit (has constant knowledge about player's exact location).
    */
    public class Demogorgan extends WildlifeVisitors{

        /** 
         * The current world position of the player that this entity is tracking. 
        */
        private Vector2 targetPlayer = new Vector2(0,0);

        /** 
        * The movement speed multiplier used when chasing the player. 
        * faster than other wildlifevisitors
        */
        private float attackSpeed = 1.5f;

        /* 
        * Used to calculate the time for animations
        */
        private float elaspedTime = 0;


        /**
        * Constructs a new Demogorgan at the specified world coordinates.
        * @param world The Box2D world for physics simulation.
        * @param x Initial horizontal position.
        * @param y Initial vertical position.
        */
        public Demogorgan(World world, float x, float y){
            super(world, x, y);
        }


        /**
        * Determines the current animation frame for the Demogorgan using elapsedTime.
        * @return The TextureRegion for the looping walk animation.
        */
        @Override
        public TextureRegion getCurrentAppearance(){
            return Animations.DEMOGORGAN1_WALK_RIGHT.getKeyFrame(this.getElapsedTime(), true);

            //return Textures.DEMOGORGAN1;
        }

        
        /**
        * Updates the entity's AI logic every frame.
        * Calculates the required velocity components to move toward the targetPlayer.
        * @param frameTime The delta time since the last rendered frame.
        */
        @Override
        public void tick(float frameTime){
            // Update basic wildlife properties eg(animation timers)
            super.tick(frameTime);
            //this.elaspedTime += frameTime;

            /**
             * calculate Horizontal component of velocity
             * Determine if the targetPlayer is to the left or right and apply attackSpeed.
             */
            float velocityX = (this.getX() - targetPlayer.x < 0 ? 1 : -1)*attackSpeed;

            /**
             * calculate Vertical component of velocity
             * Determine if the targetPlayer is over or below and apply attackSpeed.
             */
            float velocityY = (this.getY() - targetPlayer.y < 0 ? 1 : -1)*attackSpeed;

            /**
             * Apply physics
             * Update the Box2D hitbox linear velocity to move the entity in the world.
             */
            if (this.getHitbox() != null) {
                this.hitbox.setLinearVelocity(velocityX, velocityY);
            }
        }

        /**
        * Updates the pursuit target with the player's current location continously.
        * This is called by the GameMap during its update loop in the tick method.
        * @param map The current GameMap context containing the player object.
        */
        public void attackPlayer(GameMap map){
            if (map != null && map.getPlayer() != null) {
                //Sync the target vector with the player's current coordinates
                this.targetPlayer.x = map.getPlayer().getX();
                this.targetPlayer.y = map.getPlayer().getY();   
            } 
        }

    }
