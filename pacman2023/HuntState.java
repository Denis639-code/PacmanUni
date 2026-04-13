/**
* Controls the behaviour of ghosts when they're hunting pacman.
*/
public class HuntState implements GhostState {

    /**
    * Returns the X location of pacman.
    */
    public double getGoalX(double ghostX, double ghostY, double pacX, double pacY) {
        return pacX;
    }

    /**
    * Returns the y location of pacman.
    */
    public double getGoalY(double ghostX, double ghostY, double pacX, double pacY) {
        return pacY;
    }

    /**
    * Kills pacman.
    */
    public void handleCollision(Target pacman, Ghost ghost) {
        pacman.die();
    }
}
