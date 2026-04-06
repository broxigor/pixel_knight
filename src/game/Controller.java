package game;

import city.cs.engine.AttachedImage;
import city.cs.engine.BodyImage;
import city.cs.engine.Walker;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Controller extends KeyAdapter {
    private final Walker body;
    private final BodyImage imageLeft;
    private final BodyImage imageRight;
    private final float walkingSpeed = 4f;
    private final float sprintSpeed = 8f;
    private final Character character;
    private final Runnable onTogglePause;
    private final Runnable onDeathMenu;
    private boolean facingLeft;
    private boolean isSprinting;
    private boolean movingLeft;
    private boolean movingRight;
    private AttachedImage currentImage;

    public Controller(Walker body, Character character, Runnable onTogglePause, Runnable onDeathMenu) {
        this.body = body;
        this.character = character;
        this.onTogglePause = onTogglePause;
        this.onDeathMenu = onDeathMenu;

        imageLeft = new BodyImage("data/characters/theknight-left.png", 4.0f);
        imageRight = new BodyImage("data/characters/theknight-right.png", 4.0f);

        this.facingLeft = true;
        setFacing();
    }

    private float currentSpeed() {
        return isSprinting ? sprintSpeed : walkingSpeed;
    }

    private void updateWalking() {
        float speed = currentSpeed();

        if (movingLeft && !movingRight) {
            facingLeft = true;
            setFacing();
            body.startWalking(-speed);
        } else if (movingRight && !movingLeft) {
            facingLeft = false;
            setFacing();
            body.startWalking(speed);
        } else {
            body.stopWalking();
        }
    }

    private void setFacing() {
        if (currentImage != null) {
            currentImage.reset();
        }
        if (facingLeft) {
            currentImage = body.addImage(imageLeft);
        } else {
            currentImage = body.addImage(imageRight);
        }
    }

    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (character != null && character.isDead()) {
            if (onDeathMenu != null) {
                onDeathMenu.run();
            }
            return;
        }

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isSprinting = true;
                updateWalking();
                break;
            case KeyEvent.VK_A:
                movingLeft = true;
                updateWalking();
                break;
            case KeyEvent.VK_D:
                movingRight = true;
                updateWalking();
                break;
            case KeyEvent.VK_W:
            case KeyEvent.VK_SPACE:
                body.jump(11.5f);
                break;
            default:
                break;
        }
    }

    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isSprinting = false;
                updateWalking();
                break;
            case KeyEvent.VK_A:
                movingLeft = false;
                setFacing();
                updateWalking();
                break;
            case KeyEvent.VK_D:
                movingRight = false;
                setFacing();
                updateWalking();
                break;
            default:
                break;
        }
    }
}