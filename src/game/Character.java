package game;

import city.cs.engine.BodyImage;
import city.cs.engine.BoxShape;
import city.cs.engine.Walker;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class Character extends Walker {

    private Menu myMenu;
    private int health = 3;
    private final int maxHealth = 3;

    public Character(World world, Menu gameMenu) {
        super(world, new BoxShape(1, 2));
        this.addImage(new BodyImage("data/characters/theknight-left.png", 4));
        this.myMenu = gameMenu;
    }

    private static SoundClip damageSound;
    private static SoundClip deathSound;

    static {
        try {
            damageSound = new SoundClip("data/audio/damage_sound_effect.wav");
            deathSound = new SoundClip("data/audio/death_sound.wav");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }


    public void playDamageSound() {
        if (this.getHealth() > 0) {
            damageSound.play();
        }
    }

    public void minusHealth(int damageAmount) {
        health -= damageAmount;
        myMenu.getDamageSound().play();
        if (health <= 0) {
            myMenu.getDeathSound().play();
            if (Game.currentGame != null) {
                Game.currentGame.stopGameMusic();
            }
            die();
            Game.onPlayerDeath();
        }
    }

    //function to increase health
    public void plusHealth() {
        if (health < maxHealth) {
            health++;
        }
    }

    private boolean deathSoundPlayed = false;
    private boolean deathMenuTriggered = false;

    public void die() {
        setLinearVelocity(new Vec2(0, 0));
        stopWalking();
        // hide character visuals here
    }

    // function to determine if the character is dead
    public boolean isDead() {
        if (health <= 0) {
            if (!deathSoundPlayed) {
                deathSound.play();
                deathSoundPlayed = true;
                if (Game.currentGame != null) {
                    Game.currentGame.stopGameMusic();
                }
            }
            return true;
        }

        if (this.getPosition().y < -20) {
            if (!deathSoundPlayed) {
                deathSound.play();
                deathSoundPlayed = true;
                if (Game.currentGame != null) {
                    Game.currentGame.stopGameMusic();
                }
            }
            if (!deathMenuTriggered) {
                deathMenuTriggered = true;
                Game.onPlayerDeath();
            }
            return true;
        }

        return false;
    }

    // Add this near the top with your health variable
    private int coinCount = 0;

    // Add these methods anywhere in the Character class
    public void addCoin() {
        coinCount++;
    }

    public int getCoinCount() {
        return coinCount;
    }

    public void resetCoins() {
        coinCount = 0;
    }
}