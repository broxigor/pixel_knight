package game;

import city.cs.engine.*;

/**
 * Base projectile class. Concrete projectile types should subclass this
 * and supply their own shape and image.
 */
public abstract class Projectile extends DynamicBody {

    protected Projectile(World world, Shape shape, String imagePath, float imageHeight) {
        super(world, shape);
        this.addImage(new BodyImage(imagePath, imageHeight));
        this.setGravityScale(0);
    }
}