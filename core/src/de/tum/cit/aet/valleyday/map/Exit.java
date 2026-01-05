package de.tum.cit.aet.valleyday.map;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.texture.Textures;

public class Exit extends GameObject {

    private boolean unlocked = false;

    public Exit(World world, float x, float y){
        super(world, x, y);
    }

    @Override
    protected  Body createHitbox(World world, float startX, float startY){
        BodyDef bodyDef = new BodyDef();

        bodyDef.type = BodyDef.BodyType.StaticBody;

        bodyDef.position.set(startX, startY);

        Body body = world.createBody(bodyDef);

        PolygonShape polygonShape = new PolygonShape();

        polygonShape.setAsBox(0.5f, 0.5f);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.isSensor = true;
        fixtureDef.shape = polygonShape;

        body.createFixture(fixtureDef);

        polygonShape.dispose();

        body.setUserData(this);

        return body;
    }

    @Override

    public void tick(float frameTime){};

    @Override
    
    public TextureRegion getCurrentAppearance(){
        if (!this.isUnlocked()) {
            return Textures.EXIT_LOCKED;
        }
        else {
            return Textures.EXIT_UNLOCKED;
        }

    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    };

    

}
