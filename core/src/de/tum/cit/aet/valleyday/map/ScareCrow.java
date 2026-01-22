package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class ScareCrow extends Obstacle {
   
    public ScareCrow(World world, float x, float y) {
        super(world, x, y);
    }
    


    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.SCARECROW;
    }

    @Override
    public void tick(float frameTime) {
        
    }

}
