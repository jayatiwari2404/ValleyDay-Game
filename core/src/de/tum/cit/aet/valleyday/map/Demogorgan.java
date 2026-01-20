    package de.tum.cit.aet.valleyday.map;

    import com.badlogic.gdx.graphics.g2d.TextureRegion;
    import com.badlogic.gdx.math.Vector2;
    import com.badlogic.gdx.physics.box2d.World;

    import de.tum.cit.aet.valleyday.texture.Animations;
    import de.tum.cit.aet.valleyday.texture.Textures;

    public class Demogorgan extends WildlifeVisitors{

        private Vector2 targetPlayer = new Vector2(0,0);
        private float attackSpeed = 1.5f;
        private float elaspedTime = 0;

        public Demogorgan(World world, float x, float y){
            super(world, x, y);
        }


        @Override
        public TextureRegion getCurrentAppearance(){
                return Animations.DEMOGORGAN1_WALK_RIGHT.getKeyFrame(this.getElapsedTime(), true);

            //return Textures.DEMOGORGAN1;
        }

        
        @Override
        public void tick(float frameTime){
            super.tick(frameTime);
        //this.elaspedTime += frameTime;
        float velocityX = (this.getX() - targetPlayer.x < 0 ? 1 : -1)*attackSpeed;
        float velocityY = (this.getY() - targetPlayer.y < 0 ? 1 : -1)*attackSpeed;

        this.hitbox.setLinearVelocity(velocityX, velocityY);
        }

        public void attackPlayer(GameMap map){
        this.targetPlayer.x = map.getPlayer().getX();
        this.targetPlayer.y = map.getPlayer().getY();    
    }

    }
