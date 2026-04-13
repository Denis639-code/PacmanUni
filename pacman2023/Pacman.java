import java.util.ArrayList;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

/**
* Pacman is the main character in this game.
* Pacman is responsible for handling player input,
* moving pacman around the screen,
* and detecting gameEvents, which
* it then reports to all interested classes
* via a subscriber/notifier pattern.
* Pacman also holds information about
* life count and score.
*/
public class Pacman extends Entity implements Target, ScoreHolder {
    private final int maxLife = 2;
    private Direction nextDirection;
    private int life = maxLife;
    private int score = 0;
    private boolean paused = true;
    private boolean forcePaused = false;
    private long startTime;
    private long duration;
    private long powerStateDuration = 10*1000000000L;
    private long deathPauseDuration =  3*1000000000L;
    private boolean specialState = false;
    private List<Subscriber> subscribers;

    /**
    * Constructor for pacman.
    */
    public Pacman(MazeProxy maze, GraphicsContext gc) {
        super(maze, gc);

        this.setSprite(3, 0, 3);
        this.setSpawn(this.maze.getPacSpawnX(), this.maze.getPacSpawnY());
        this.setBaseSprite(34, 0, 2);
        this.setSpriteDirectional(true);
        this.setSpriteOscillate(true);

        this.subscribers = new ArrayList<Subscriber>();

        this.reset();
    }

    /**
    * Handles input from the user.
    */
    public void handleInput(KeyCode keyCode) {
        switch (keyCode) {
            case UP:
                move(Direction.UP);
                break;
            case DOWN:
                move(Direction.DOWN);
                break;
            case LEFT:
                move(Direction.LEFT);
                break;
            case RIGHT:
                move(Direction.RIGHT);
                break;
            case P:
                this.stop();
                this.paused = true;
                notify(GameEvent.Pause);
                break;
        }
    }


    /**
    * Changes the direction of pacman to the specified direction,
    * except if pause is forced.
    */
    private void move(Direction direction) {
        if (!forcePaused) {
            this.direction = direction;
            if (this.paused) {
                this.paused = false;
                this.notify(GameEvent.Start);
            }
        }
    }

    /**
    * returns the life count of pacman.
    */
    public int getLife() {
        return this.life;
    }

    /**
    * returns the score of pacman.
    */
    public int getScore() {
        return this.score;
    }

    /**
    * Awards pacman points.
    * Should be called whenever pacman kills a ghost.
    */
    public void ghostDied() {
        this.score = this.score + 100;
    }

    /**
    * This function moves pacman forwards.
    * Afterwards it checks whether pacman is in a special state,
    * and whether that state should end.
    * Then it looks at the tile, below pacman,
    * and reacts appropriately to the tile.
    * Lastly, it checks whether pacman has won the game.
    */
    @Override
    public void moveForward(double time) {
        super.moveForward(time);

        if (this.specialState && System.nanoTime() >= this.startTime + this.duration) {
            this.forcePaused = false;
            this.specialState = false;
            if (!paused) {
                this.notify(GameEvent.NormalState);
            }
        }

        switch (this.maze.popTile(x,y)) {
            case SMALL_PILL:
                this.score = this.score + 10;
                break;
            case BIG_PILL:
                this.score = this.score + 50;
                this.activatePowerState();
                break;
        }
        if (this.maze.allPillsEaten()) {
            this.gameOver();
        }
    }

    /**
    * Activates the powerstate of Pacman.
    */
    private void activatePowerState() {
        this.startTime = System.nanoTime();
        this.duration = powerStateDuration;
        this.specialState = true;
        notify(GameEvent.PowerState);
    }

    /**
    * Forces the game to pause for the desired duration.
    */
    private void pause(long nanoSeconds) {
        this.startTime = System.nanoTime();
        this.duration = nanoSeconds;
        this.forcePaused = true;
        this.specialState = true;
        this.direction = Direction.NONE;
        notify(GameEvent.Pause);
    }
        

    /**
    * Adds a subscriber to pacman.
    */
    public void addSubscriber(Subscriber newSubcriber) {
        this.subscribers.add(newSubcriber);
    }

    /**
    * Removes a life from pacman,
    * and informs the subscribers,
    * that pacman has died.
    * If appropriate, it also calls gameOver().
    */
    @Override
    public void die() {
        super.die();
        this.life = this.life - 1;
        this.pause(deathPauseDuration);
        this.notify(GameEvent.Death);        
        if (life <= 0) {
            this.gameOver();
        }
    }

    /**
    * Notifies all subscribers about a given gameEvent.
    */
    private void notify(GameEvent gameEvent) {
        for (Subscriber sub : subscribers) {
            sub.notify(gameEvent);
        }
    }

    /**
    * Informs all subscribers
    * that the game is over,
    * and resets pacman.
    */
    private void gameOver() {
        this.notify(GameEvent.GameOver);
        this.reset();
        this.score = 0;
        this.life = this.maxLife;
        this.paused = true;
    }
}


   
   
