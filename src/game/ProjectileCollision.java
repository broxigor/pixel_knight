package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class ProjectileCollision implements CollisionListener {

    private Projectile projectile;

    public ProjectileCollision(Projectile projectile) {
        this.projectile = projectile;
    }

    @Override
    public void collide(CollisionEvent e) {
        // Check if the thing the projectile hit is the Character
        if (e.getOtherBody() instanceof Character) {
            Character player = (Character) e.getOtherBody();

            // Deal damage (Ensure this matches the method in your Character class!)
            player.minusHealth(1);

            Vec2 playerPos = player.getPosition();
            Vec2 projectilePos = projectile.getPosition();

            float knockbackX = playerPos.x < projectilePos.x ? -4f : 4f;
            player.setLinearVelocity(new Vec2(knockbackX, 3f));

            // Optional: Play your damage sound here if it isn't already inside minusHealth()
            // player.playDamageSound();
        }

        projectile.destroy();
    }
}