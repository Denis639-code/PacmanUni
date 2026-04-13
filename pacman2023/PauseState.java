/**
* Controls the behaviour of ghosts when they're paused.
*/
public class PauseState implements GhostState {
    /**
    * Returns the x location of the ghost. This is to keep the ghost from moving.
    */
    public double getGoalX(double ghostX, double ghostY, double pacX, double pacY) {
        return ghostX;
    }

    /**
    * Returns the y location of the ghost. This is to keep the ghost from moving.
    */
    public double getGoalY(double ghostX, double ghostY, double pacX, double pacY) {
        return ghostY;
    }

    /**
    * Nothing happens. A potientiel collision will be handled by the successor state.
    */
    public void handleCollision(Target pacman, Ghost ghost) {
        return;
    }
}
