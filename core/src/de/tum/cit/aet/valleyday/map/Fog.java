package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

import de.tum.cit.aet.valleyday.texture.Drawable;
import de.tum.cit.aet.valleyday.texture.Textures;


public class Fog implements Drawable{
    private final int x;
    private final int y;  

    public Fog(int x, int y) {
        this.x = x;
        this.y = y;
    }

     @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.FOG;
    }
    
    @Override
    public float getX() {
        return x;
    }
    
    @Override
    public float getY() {
        return y;
    }


}
