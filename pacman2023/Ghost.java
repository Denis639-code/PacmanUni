import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
* An entity that roams the maze, either hunting or fleeing from pacman.
*/
public class Ghost extends Entity implements Subscriber {
    protected static int ghostCounter = 0;

    private Target pacman;
    private GhostState state;
    private int ghostID;

    private Pathfinder pathfinder;
    private List<int[]> currentPath;
    private int currentPathIndex;
    private long lastPathfindingTime;
    private final long pathfindingInterval = 1000; // milliseconds

    /**
    * Constuctor for Ghost.
    */
    public Ghost(MazeProxy maze, GraphicsContext gc, Pacman pacman) {
        super(maze, gc);
        int tileSize = this.maze.getTileSize();

        this.ghostID = this.ghostCounter;
        this.pacman = pacman;
        this.state = new PauseState();

        this.setSprite(3, 64 + 16*this.ghostID, 4);
        this.setSpawn(this.maze.getGhostSpawnX() + this.ghostID * tileSize, this.maze.getGhostSpawnY());

        this.pathfinder = new AStarPathfinding(maze);
        this.currentPath = null;
        this.currentPathIndex = 0;
        this.lastPathfindingTime = 0;


        this.reset();
        this.ghostCounter = this.ghostCounter + 1;
    }

    /**
    * Moves the ghost forward by calling super.moveForward().
    * Afterwards it uses the current state and pathfinder to
    * calculate a route for the ghost.
    * Lastly, it checks for collision with pacman, letting
    * it's state handle potential collisions.
    */
    @Override
    public void moveForward(double t) {
        long currentTime = System.currentTimeMillis();
        if (currentPath == null || currentPathIndex >= currentPath.size() || currentTime - lastPathfindingTime > pathfindingInterval) {
            double goalX = this.state.getGoalX(this.x, this.y, this.pacman.getX(), this.pacman.getY());
            double goalY = this.state.getGoalY(this.x, this.y, this.pacman.getX(), this.pacman.getY());

            currentPath = pathfinder.findPath(this.x, this.y, goalX, goalY);
            currentPathIndex = 0;
            lastPathfindingTime = currentTime;
        }

        if (currentPath != null && currentPathIndex < currentPath.size()) {
            int[] nextTile = currentPath.get(currentPathIndex);
            double targetX = nextTile[0] * maze.getTileSize()+3.35;
            double targetY = nextTile[1] * maze.getTileSize()+2.77;

            if (Math.abs(this.x - targetX) < 0.5 && Math.abs(this.y - targetY) < 4) {
                currentPathIndex++;
            }
            this.direction = getDirectionToTarget(targetX, targetY);
        } else {
            this.direction = Direction.NONE;
        }

        super.moveForward(t);

        if (this.collidesWith(pacman.getX(), pacman.getY(), pacman.getSize())) {
            this.state.handleCollision(pacman, this);
        }
    }

    /**
    * Converts a target location to a direction for the ghost.
    */
    private Direction getDirectionToTarget(double targetX, double targetY) {
        double dx = targetX - this.x;
        double dy = targetY - this.y;
        if (Math.abs(dx) > Math.abs(dy)) {
            return dx > 0 ? Direction.RIGHT : Direction.LEFT;
        } else {
            return dy > 0 ? Direction.DOWN : Direction.UP;
        }
    }

    /**
    * Changes the state of the ghost.
    */
    protected void changeState(GhostState state) {
        this.state = state;
        currentPath = null;
    }

    /**
    * Reacts to notifications from Pacman.
    */
    public void notify(GameEvent gameEvent) {
        switch (gameEvent) {
            case PowerState:
                this.toFleeState();
                break;
            case NormalState:
                this.toHuntState();
                break;
            case Death:
                this.reset();
                this.pause();
                break;
            case Pause:
                this.pause();
                break;
            case Start:
                this.toHuntState();
                break;
            case GameOver:
                this.reset();
                this.pause();
                break;
        }
    }

    private void toHuntState() {
        this.setSprite(3, 64 + 16*this.ghostID, 4);
        this.changeState(new HuntState());
    }

    private void toFleeState() {
        this.setSprite(131, 64, 4);
        this.changeState(new FleeState());
    }

    private void pause() {
        this.changeState(new PauseState());
    }
}
