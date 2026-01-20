package de.tum.cit.aet.valleyday.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

public enum SoundEffects  {

    DEBRIS("debris.mp3", 0.4f),
    ROCK("rock.mp3",0.3f),
    HARVEST("harvest.mp3", 0.5f),
    PLANT("plant.mp3", 0.5f),
    COLLECTIBLES("collectibles.mp3", 0.3f),
    SHOOO("shooo.mp3", 0.4f);

    private final Sound sound;
    private final float volume;


    SoundEffects(String fileName, float volume){
        this.sound = Gdx.audio.newSound(Gdx.files.internal("audio/" + fileName));
        this.volume = volume;
        
    }

    public void play(){
        long id = this.sound.play();
        this.sound.setVolume(id, volume);
    }


}
