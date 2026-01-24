package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Animations;
import de.tum.cit.aet.valleyday.texture.Textures;

public class Pumbaa extends WildlifeVisitors {

    public Pumbaa(World world, float X, float Y){
        super(world, X, Y);
    }
    @Override
    public TextureRegion getCurrentAppearance() {
    
        return Textures.PUMBAA;

    }
}