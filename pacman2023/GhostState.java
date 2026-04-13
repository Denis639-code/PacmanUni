/**
* Interface defining what a ghost
* can expect it's states to take care of.
*/
public interface GhostState {
    /**
    * Returns the x-coordinate of a goal location.
    */
    public double getGoalX(double ghostX, double ghostY, double pacX, double pacY);

    /**
    * Returns the y-coordinate of a goal location.
    */
    public double getGoalY(double ghostX, double ghostY, double pacX, double pacY);

    /**
    * Handles collision with pacman.
    */
    public void handleCollision(Target pacman, Ghost ghost);
}
