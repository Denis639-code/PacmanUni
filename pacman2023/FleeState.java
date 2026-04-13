/**
* Controls the behaviour of ghosts when they're fleeing from pacman.
*/
public class FleeState implements GhostState {

    /**
    * Flips the x location of the ghost over the x location of Pacman.
    */
    public double getGoalX(double ghostX, double ghostY, double pacX, double pacY) {
        return ghostX + (ghostX-pacX);
    }

    /**
    * Flips the y location of the ghost over the y location of Pacman.
    */
    public double getGoalY(double ghostX, double ghostY, double pacX, double pacY) {
        return ghostY + (ghostY-pacY);
    }

    /**
    * Kills the ghost and informs the target about the death.
    */
    public void handleCollision(Target pacman, Ghost ghost) {
        ghost.die();
        pacman.ghostDied();
    }
}
