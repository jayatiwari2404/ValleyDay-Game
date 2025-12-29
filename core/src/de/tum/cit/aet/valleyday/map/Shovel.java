package de.tum.cit.aet.valleyday.map;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.World;
import de.tum.cit.aet.valleyday.texture.Textures;

/*
 * Represents a shovel collectible item in the game.
 * The shovel is a tool that can be picked up by the player and used for digging or tilling soil.
 * It may be hidden inside debris and revealed when the debris is removed.
 */
public class Shovel extends Collectibles{

     /**
     * Constructor for a shovel collectible.
     * Creates a shovel item at the specified position.
     * 
     * @param world The Box2D world to add the shovel to.
     * @param x The X position of the shovel in tile coordinates.
     * @param y The Y position of the shovel in tile coordinates.
     */
    public Shovel(World world, float x, float y){
        super (world, x, y);  
      }

    @Override
    public TextureRegion getCurrentAppearance(){
        return Textures.SHOVEL;
    }

    //implement effects of Shovel
    @Override
    public void tick(float frameTime){}



}
