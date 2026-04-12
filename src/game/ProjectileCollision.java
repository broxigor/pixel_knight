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
        if (e.getOtherBody() instanceof Character) {
            Character player = (Character) e.getOtherBody();

            player.minusHealth(1);

            Vec2 playerPos = player.getPosition();
            Vec2 projectilePos = projectile.getPosition();

            float knockbackX = playerPos.x < projectilePos.x ? -4f : 4f;
            player.setLinearVelocity(new Vec2(knockbackX, 3f));
        }

        projectile.destroy();
    }
}