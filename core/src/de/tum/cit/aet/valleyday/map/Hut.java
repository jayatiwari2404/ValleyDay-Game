package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Hut extends Obstacle {

    private float timer = 0;
    private final float thresholdTime = 10;
    private final float radius = 5;

    public Hut(World world, float x, float y) {
        super(world, x, y);
    }

    @Override
    public TextureRegion getCurrentAppearance() {
        return Textures.HUT;
    }

    @Override
    public void tick(float frameTime) {
        
    }

    public void playerWithinHutRadius(GameMap map, float frameTime) {

        if (getEDistance(map.getPlayer(), this) <= 5) {
            timer += frameTime;
        }

    }

    public float getTimer() {
        return timer;
    }

    public void setTimer(float timer) {
        this.timer = timer;
    }

    public float getThresholdTime() {
        return thresholdTime;
    }

    public float getRadius() {
        return radius;
    }
}
