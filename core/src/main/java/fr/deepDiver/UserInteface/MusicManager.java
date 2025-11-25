package fr.deepDiver.UserInteface;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import fr.deepDiver.Diver;
import fr.deepDiver.Main;

public class MusicManager {

    private Music menuMusic;
    private Music surfaceMusic;
    private Music deepMusic;
    private Music goMusic;
    private Music coinGetSound;
    private Music arrowShootSound;
    private Music arrowStrikeSound;
    private Music takeHitSound;
    private Music enemyDeath;
    private Music stunnedSound;
    private static Music coinSpendSound;
    private static Music moveSound;
    private static Music sprintSound;
    private static Music refillSound;
    private static Music suffocateSound;
    private static Music noEnergySound;
    private static Music achievments;
    private Main main;
    private float surfaceVolumeCurrent = 0f;
    private float deepVolumeCurrent = 0f;
    private final double fadeSpeed = 0.002f;

    private Diver diver;
    private boolean muted = false;

    public MusicManager(Main main, Diver diver) {
        this.diver = diver;
        this.main = main;

        //Liaisons de nos fichiers de musique aux variables
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("Music/DeepDiver.mp3"));
        surfaceMusic = Gdx.audio.newMusic(Gdx.files.internal("Music/Surface.mp3"));
        deepMusic = Gdx.audio.newMusic(Gdx.files.internal("Music/Deepest.mp3"));
        goMusic = Gdx.audio.newMusic(Gdx.files.internal("Music/GameOver.mp3"));
        coinGetSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/coinGet.mp3"));
        arrowShootSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/arrowShoot.mp3"));
        arrowStrikeSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/arrowStrike.mp3"));
        enemyDeath = Gdx.audio.newMusic(Gdx.files.internal("Sounds/enemyDeath.mp3"));
        takeHitSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/takeHit.mp3"));
        stunnedSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/stunned.mp3"));
        coinSpendSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/coinSpend.mp3"));
        moveSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/move.mp3"));
        sprintSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/sprint.mp3"));
        refillSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/refill.mp3"));
        suffocateSound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/suffocate.mp3"));
        noEnergySound = Gdx.audio.newMusic(Gdx.files.internal("Sounds/noEnergy.mp3"));
        achievments = Gdx.audio.newMusic(Gdx.files.internal("Sounds/achievments.wav"));
    }


    public void update() {

        //Si jeu est demute
if (!muted){
    // SI c'est en pleine game
    if (main.getState() == Main.GameState.PLAYING){
        menuMusic.setVolume(0f);
        menuMusic.stop();
        goMusic.stop();
        surfaceMusic.play();
        deepMusic.play();
        surfaceMusic.setVolume(0.5f);
        deepMusic.setVolume(0f);
        //sounds
        coinGetSound.setVolume(0.5f);
        arrowShootSound.setVolume(0.75f);
        arrowStrikeSound.setVolume(0.5f);
        enemyDeath.setVolume(0.25f);
        takeHitSound.setVolume(0.5f);
        stunnedSound.setVolume(0.5f);
        coinSpendSound.setVolume(0.5f);
        moveSound.setVolume(0.25f);
        sprintSound.setVolume(0.5f);
        refillSound.setVolume(0.5f);
        suffocateSound.setVolume(0.25f);
        suffocateSound.setLooping(true);
        noEnergySound.setVolume(0.25f);

    }
    //SI dans menu
    else if (main.getState() == Main.GameState.MENU){
        surfaceMusic.stop();
        goMusic.stop();
        surfaceMusic.setVolume(0f);
        deepMusic.setVolume(0f);
        menuMusic.play();
        menuMusic.setVolume(0.5f);
        menuMusic.setLooping(true);

    }

    //SI Game Over
    else if (main.getState() == Main.GameState.GAME_OVER){
        menuMusic.stop();
        surfaceMusic.stop();
        deepMusic.stop();
        goMusic.play();
        goMusic.setLooping(true);
        goMusic.setVolume(0.5f);
    }
    //SI Intro
    else if (main.getState() == Main.GameState.INTRO){
        menuMusic.stop();
        surfaceMusic.stop();
        deepMusic.stop();

    }

}
//SI jeu est mute
else{
    menuMusic.stop();
    surfaceMusic.stop();
    deepMusic.stop();
    goMusic.stop();
}

        float y = diver.getPosY();

        float maxDepth = -2000f;
        float minDepth = 0f;

        float t = Math.min(1f, Math.max(0f, (minDepth - y) / (minDepth - maxDepth)));

        float surfaceVolumeTarget = 1f - t;
        float deepVolumeTarget = t;

        surfaceVolumeCurrent += (surfaceVolumeTarget - surfaceVolumeCurrent) * fadeSpeed;
        deepVolumeCurrent += (deepVolumeTarget - deepVolumeCurrent) * fadeSpeed;
        surfaceMusic.setVolume(surfaceVolumeCurrent);
        deepMusic.setVolume(deepVolumeCurrent);
    }


    public void setMuted(boolean muted) {
        this.muted = muted;


        System.out.println(muted);
    }

    public Music getCoinGetSound() {
        return coinGetSound;
    }

    public Music getArrowShootSound() {
        return arrowShootSound;
    }

    public Music getArrowStrikeSound() {
        return arrowStrikeSound;
    }

    public Music getEnemyDeath() {
        return enemyDeath;
    }

    public Music getTakeHitSound() {
        return takeHitSound;
    }

    public Music getStunnedSound() {
        return stunnedSound;
    }

    public Music getAchievments() {
        return achievments;
    }

    public static Music getCoinSpendSound() {
        return coinSpendSound;
    }

    public static Music getMoveSound() {
        return moveSound;
    }

    public static Music getSprintSound() {
        return sprintSound;
    }

    public static Music getRefillSound() {
        return refillSound;
    }

    public static Music getSuffocateSound() {
        return suffocateSound;
    }

    public static Music getNoEnergySound() {
        return noEnergySound;
    }

    public void dispose() {
        menuMusic.dispose();
        surfaceMusic.dispose();
        deepMusic.dispose();
        goMusic.dispose();
    }
}
