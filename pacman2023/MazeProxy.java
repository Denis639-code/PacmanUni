import javafx.scene.canvas.GraphicsContext;

/**
* This class is the communication point
* between everything and the maze.
* It is necessary, because we need to
* reset the maze and Java wouldn't
* let us do a deep copy of the mazeLevel
* array. 
*/
public class MazeProxy implements Subscriber {
    protected Maze maze;
    protected GraphicsContext gc;
    protected int width;
    protected int height;

    protected int pacSPawnX = 1;
    protected int pacSPawnY = 15;
    protected int ghostSPawnX = 12;
    protected int ghostSPawnY = 16;


    /**
    * Constructor for maze proxy.
    */
    public MazeProxy(GraphicsContext gc, int width, int height) {
        this.gc = gc;
        this.width = width;
        this.height = height;
        this.maze = new Maze(this.gc, this.width, this.height);
    }

    /**
    * This function returns the tile at the specified screen location.
    * If the tile is neither wall nor floor, it turns the tile into floor.
    */
    public Tile popTile(double x, double y) {
        return this.maze.popTile(x, y);
    }

    /**
    * Returns true if the maze has no pills left.
    */
    public boolean allPillsEaten() {
        return this.maze.allPillsEaten();
    }

    /**
    * Returns the width and height of a tile in pixel.
    */
    public int getTileSize(){
        return this.maze.getTileSize();
    }

    /**
    * This function returns the x-coordinate in Array space of the closest floor tile
    * from the coordinates x, y given in screen space.
    */
    public int getClosestFloorTileX(double x, double y) {
        return this.maze.getClosestFloorTileX(x, y);
    }

    /**
    * This function returns the y-coordinate in Array space of the closest floor tile
    * from the coordinates x, y given in screen space.
    */
    public int getClosestFloorTileY(double x, double y) {
        return this.maze.getClosestFloorTileY(x, y);
    }

    /**
    * returns true if the tile at the screen location (x,y) is a wall.
    */
    public boolean isWall(double x, double y) {
        return this.maze.isWall(x, y);
    }

    /**
    * This function draws the maze.
    */
    public void draw() {
        this.maze.draw();
    }

    /**
    * Reacts to notifications from Pacman.
    */
    public void notify(GameEvent gameEvent) {
        switch (gameEvent) {
            case GameOver:
                this.reset();
                break;
        }
    }

    /**
    * This function resets the maze.
    */
    public void reset() {
        this.maze = new Maze(this.gc, this.width, this.height);
        return;
    }

    /**
    * Returns the x-coordinate of where pacman should spawn in the maze.
    * given in screen space.
    */
    public int getPacSpawnX() {
        return pacSPawnX * this.getTileSize();
    }

    /**
    * Returns the y-coordinate of where pacman should spawn in the maze.
    * given in screen space.
    */
    public int getPacSpawnY() {
        return pacSPawnY * this.getTileSize();
    }

    /**
    * Returns the x-coordinate of where the first ghost should spawn in the maze.
    * given in screen space.
    */
    public int getGhostSpawnX() {
        return ghostSPawnX * this.getTileSize();
    }

    /**
    * Returns the y-coordinate of where the first ghost should spawn in the maze.
    * given in screen space.
    */
    public int getGhostSpawnY() {
        return ghostSPawnY * this.getTileSize();
    }

    /**
    * Returns the width of the maze.
    * in screen space.
    */
    public int getWidth() {
        return width;
    }

    /**
    * Returns the height of the maze.
    * in screen space.
    */
    public int getHeight() {
        return height;
    }
}
