package game;

import city.cs.engine.*;

public class PortalListener implements SensorListener {

    private Game game;

    // We pass the main Game into the constructor so we can trigger the level change
    public PortalListener(Game game) {
        this.game = game;
    }

    @Override
    public void beginContact(SensorEvent e) {
        // Did the Character just step into the portal?
        if (e.getContactBody() instanceof Character) {
            System.out.println("Portal entered! Loading next level...");
            game.loadNextLevel(); // Tell the game to advance!
        }
    }

    @Override
    public void endContact(SensorEvent e) {
        // We don't need to do anything when they walk OUT of the portal
    }
}