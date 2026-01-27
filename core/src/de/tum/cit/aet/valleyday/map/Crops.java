package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

/**
 * Represents a crop that can be planted and grown in the game.
 * Crops progress through different growth stages (SEED → SPROUT → MATURE →
 * ROTTEN) over time.
 * The player have to harvest crops before they rot.
 */
   public class Crops extends GameObject {

    /**
     * The current growth state of the crop as an ENUM(SEED, SPROUT, MATURE, or
     * ROTTEN).
     */
    private CropStates cropState;

    /**
     *  Flag indicating if wildlife or environmental factors have flagged this crop for removal.
    */
    private boolean destroyCrop = false;

    /** 
     * Multiplier for growth logic. Defaults to 1.0f. 
     * increased by 2x when it is raining
    */
    private float cropGrowthSpeed;

    /*
     * Total time elapsed since the game started. We use this for calculating
     * the time required in each cropgrowth phase and changing the harvest behavior
     * and texture.
     * Reset upon entering a new state (except for the final ROTTEN state)
     * Also reset when a watering can is picked up
     */
    protected float elapsedTime;

    private int harvestScore;

    /**
     * Constructor for a crop.
     * Creates a new crop at the specified position, starting in the SEED state.
     * All crops begin as a SEED.
     * All crops have a base harvest value (harvestScore) 
     * eg: 1 for default crop and 2 for pumpkin.
     * @param world The Box2D world to add the crop to.
     * @param x     The X position of the crop in tile coordinates.
     * @param y     The Y position of the crop in tile coordinates.
     */
    public Crops(World world, float x, float y) {
        super(world, x, y);
        this.cropState = CropStates.SEED;
        harvestScore = 1;
    }

    /**
     * Creates a Box2D body for the crop.
     * The body is a static sensor that detects collisions without blocking
     * movement.
     * This allows the player to walk over crops and interact with them.
     * 
     * @param world  The Box2D world to add the body to.
     * @param startX The initial X position in tile coordinates.
     * @param startY The initial Y position in tile coordinates.
     * @return The created physics body.
     */
    @Override
    protected Body createHitbox(World world, float startX, float startY) {

        // Create a body definition (blueprint for the physics body)
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.StaticBody;

        bodyDef.position.set(startX, startY);

        Body body = world.createBody(bodyDef);

        PolygonShape polygon = new PolygonShape();

        polygon.setAsBox(0.5f, 0.5f);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = polygon;
        fixtureDef.isSensor = true;

        body.createFixture(fixtureDef);
        polygon.dispose();

        return body;

    }

    /**
     * Each state of the crop has a different visual appearance.
     * Seed -> Sprout -> Mature -> Rotten
     * 
     * @return The texture region for the current crop state.
     */
    @Override
    public TextureRegion getCurrentAppearance() {

        switch (this.cropState) {
            case SEED:
                return Textures.CROPS_SEED;
            case SPROUT:
                return Textures.CROPS_SPROUT;
            case MATURE:
                return Textures.CROPS_MATURE;
            case ROTTEN:
                return Textures.CROPS_ROTTEN;

            default:
                return null;

        }
    }

    /**
     * Updates the crop's growth state based on elapsed time and 
     * cropGrowthSpeed affected by Weather (eg: rain)
     * Growth stages and timings:
     * - SEED → SPROUT: 10 seconds
     * - SPROUT → MATURE: 10 seconds 
     * - MATURE → ROTTEN: 60 seconds 
     * 
     * @param frameTime The time in seconds since the last frame.
     */
    @Override
    public void tick(float frameTime) {
        if(this.cropGrowthSpeed == 1){
        this.elapsedTime += frameTime;
        }
        else{
            //no effect of rain on crop rotting time.
            if (this.cropState != CropStates.ROTTEN) {
                //crops grow faster when rain is active (cropGrowthSpeed increased from 1 to 2 because of rain)
                this.elapsedTime += frameTime * cropGrowthSpeed;
            }
            else {
                //Crops rot faster when there's a drought 
                if (this.cropGrowthSpeed < 1) {
                    //crops rot faster when there's a drought (cropGrowthSpeed decreased from 1 to 0.5 because of drought)
                    this.elapsedTime += frameTime / cropGrowthSpeed;
                }
            }
        }


        if (this.elapsedTime >= 10 && this.getCropState() == CropStates.SEED) {
            this.setCropState(CropStates.SPROUT);
            this.elapsedTime = 0;
        } else if (this.elapsedTime >= 10 && this.getCropState() == CropStates.SPROUT) {
            this.setCropState(CropStates.MATURE);
            this.elapsedTime = 0;
        } else if (this.elapsedTime >= 60 && this.getCropState() == CropStates.MATURE) {
            this.setCropState(CropStates.ROTTEN);
        }
    }

    public float getElapsedTime() {
        return elapsedTime;
    }

    public void setElapsedTime(float elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public boolean isDestroyCrop() {
        return destroyCrop;
    }

    public void setDestroyCrop(boolean destroyCrop) {
        this.destroyCrop = destroyCrop;
    }

        public CropStates getCropState() {
        return cropState;
    }

    public void setCropState(CropStates cropState) {
        this.cropState = cropState;
    }

    public float getCropGrowthSpeed() {
        return cropGrowthSpeed;
    }

    public void setCropGrowthSpeed(float cropGrowthSpeed) {
        this.cropGrowthSpeed = cropGrowthSpeed;
    }
     public int getHarvestScore() {
        return harvestScore;
    }

    public void setHarvestScore(int harvestScore) {
        this.harvestScore = harvestScore;
    }

}
