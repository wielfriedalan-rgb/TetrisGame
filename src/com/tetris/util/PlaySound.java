package com.tetris.util;

import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.Clip;

import javax.sound.sampled.AudioSystem;

public class PlaySound {

    public static void playSound(String fileName){
        try{
            InputStream in = new BufferedInputStream(PlaySound.class.getResourceAsStream("/sounds/" +fileName));
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(in);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
