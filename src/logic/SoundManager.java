package logic;

import javafx.scene.media.AudioClip;

public class SoundManager {

    private static final AudioClip walkSound = new AudioClip(ClassLoader.getSystemResource("sound/WalkingSound.mp3").toString());
    private static final AudioClip cookSound = new AudioClip(ClassLoader.getSystemResource("sound/CookingPot.mp3").toString());
    private static final AudioClip chillerSound = new AudioClip(ClassLoader.getSystemResource("sound/InteractingSound.wav").toString());
    private static final AudioClip serveSound = new AudioClip(ClassLoader.getSystemResource("sound/ServedSound.wav").toString());
    private static final AudioClip menuBgm = new AudioClip(ClassLoader.getSystemResource("sound/ThemeSong.mp3").toString());
    private static final AudioClip gameBgm = new AudioClip(ClassLoader.getSystemResource("sound/InGame.mp3").toString());

    public static boolean isGameBgmPlaying = false;
    public static boolean isMenuBgmPlaying = false;

    public static void playWalk() {
        walkSound.play();
    }

    public static void stopPlayWalk() {
        walkSound.stop();
    }

    public static void playCook() {
        cookSound.play();
    }

    public static void stopCook() {
        cookSound.stop();
    }

    public static void playChillerOpen() {
        chillerSound.play();
    }

    public static void playServe() {
        serveSound.play();
    }
    
    public static void stopServe() {
    	serveSound.stop();
    }
    public static void playMenuBGM() {
        if (!isMenuBgmPlaying) {
            menuBgm.setCycleCount(AudioClip.INDEFINITE);
            menuBgm.play();
            isMenuBgmPlaying = true;
        }
    }

    public static void stopMenuBGM() {
        if (isMenuBgmPlaying) {
            menuBgm.stop();
            isMenuBgmPlaying = false;
        }
    }

    public static void playGameBgm() {
        if (!isGameBgmPlaying) {
            gameBgm.setCycleCount(AudioClip.INDEFINITE);
            gameBgm.play();
            isGameBgmPlaying = true;
        }
    }

    public static void stopGameBGM() {
        if (isGameBgmPlaying) {
            gameBgm.stop();
            isGameBgmPlaying = false;
        }
    }
}
