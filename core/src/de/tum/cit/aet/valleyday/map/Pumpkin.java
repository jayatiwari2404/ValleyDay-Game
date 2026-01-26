package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Pumpkin extends Crops {

    private float elapsedTime;

    //private final int harvestScore;

    public Pumpkin(World world, float X, float Y){
        super(world, X, Y);
        this.setHarvestScore(2);
    }

    @Override

    public TextureRegion getCurrentAppearance() {

        switch (this.getCropState()) {
            case SEED:
                return Textures.PUMPKIN_SEED;
            case SPROUT:
                return Textures.PUMPKIN_SPROUTS;
            case MATURE:
                return Textures.PUMPKIN_MATURE;
            case ROTTEN:
                return Textures.PUMPKIN_ROTTEN;

            default:
                return null;

        }
    }

    @Override
    public void tick(float frameTime) {
        if(this.getCropGrowthSpeed() == 1){
        this.elapsedTime += frameTime;
        }
        else{
            this.elapsedTime += frameTime *getCropGrowthSpeed();
        }


        if (this.elapsedTime >= 20 && this.getCropState() == CropStates.SEED) {
            this.setCropState(CropStates.SPROUT);
            this.elapsedTime = 0;
        } else if (this.elapsedTime >= 20 && this.getCropState() == CropStates.SPROUT) {
            this.setCropState(CropStates.MATURE);
            this.elapsedTime = 0;
        } else if (this.elapsedTime >= 60 && this.getCropState() == CropStates.MATURE) {
            this.setCropState(CropStates.ROTTEN);
        }
    }

}
