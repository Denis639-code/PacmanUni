/**
* A subscriber listens to a notifer and reacts to game events.
*/
public interface Subscriber {

    /**
    * Reacts to notifications from a notifier.
    */
    public void notify(GameEvent gameEvent);
}

