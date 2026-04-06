package game;

import city.cs.engine.*;

public class Projectile extends DynamicBody {

    // Make it a small circle (radius of 0.5)
    private static final Shape shape = new CircleShape(0.5f);

    // Optional: If you have an image for it, uncomment these lines
    // private static final BodyImage image = new BodyImage("data/assets/fireball.png", 1f);

    public Projectile(World world) {
        super(world, shape);
        this.addImage(new BodyImage("data/assets/shiruken.png", 2.0f));
        this.setGravityScale(0);
    }
}