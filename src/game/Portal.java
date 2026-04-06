package game;

import city.cs.engine.*;

public class Portal extends StaticBody {

    private Sensor portalSensor;

    public Portal(World world) {
        super(world);

        // Make the portal's hitbox (e.g., 1 wide, 2 tall)
        Shape shape = new BoxShape(1f, 2f);
        this.addImage(new BodyImage("data/assets/lvl2_portal.gif", 3.0f));

        // Attach the ghostly sensor to this body
        portalSensor = new Sensor(this, shape);

        // Optional: Attach your portal image here so it looks cool!
        // addImage(new BodyImage("data/assets/portal.png", 4f));
    }

    // We need a way to grab the sensor later to attach our listener
    public Sensor getSensor() {
        return portalSensor;
    }
}