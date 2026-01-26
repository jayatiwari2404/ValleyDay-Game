package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Tomato extends Crops{

    private float elapsedTime;


    public Tomato(World world, float X, float Y){
        super(world, X, Y);
        this.setHarvestScore(3);
    }

    @Override

    public TextureRegion getCurrentAppearance() {

        switch (this.getCropState()) {
            case SEED:
                return Textures.TOMATO_SEED;
            case SPROUT:
                return Textures.TOMATO_SPROUTS;
            case MATURE:
                return Textures.TOMATO_MATURE;
            case ROTTEN:
                return Textures.TOMATO_ROTTEN;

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


        if (this.elapsedTime >= 25 && this.getCropState() == CropStates.SEED) {
            this.setCropState(CropStates.SPROUT);
            this.elapsedTime = 0;
        } else if (this.elapsedTime >= 25 && this.getCropState() == CropStates.SPROUT) {
            this.setCropState(CropStates.MATURE);
            this.elapsedTime = 0;
        } else if (this.elapsedTime >= 60 && this.getCropState() == CropStates.MATURE) {
            this.setCropState(CropStates.ROTTEN);
        }
    }

}
