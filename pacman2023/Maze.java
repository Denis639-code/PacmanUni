import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/**
* Holds all information about the maze.
* Is responsible for drawing the maze
* and updating it, as the game plays.
*/
public class Maze {
    static final Image spritesheet = new Image("/Sprites/Sprites.png");
    
    private GraphicsContext gc;
    private int tileSize;
    private int pillsLeft;

    private Tile[][] mazeLevel = {
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.BIG_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.BIG_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.SMALL_PILL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.SMALL_PILL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR,Tile.FLOOR},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.FLOOR,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.BIG_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.BIG_PILL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.SMALL_PILL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL},
        {Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL,Tile.WALL}
    };

    /**
    * Constructor for maze.
    */
    public Maze(GraphicsContext gc, int width, int height) {
        this.gc = gc;

        double tileWidth = width / mazeLevel[0].length;
        double tileHeight = height / mazeLevel.length;
        if (tileWidth < tileHeight) {
            this.tileSize = (int)tileWidth;
        } else {
            this.tileSize = (int)tileHeight;
        }

        this.pillsLeft = 0;
        for (int y = 0; y < this.mazeLevel.length; y++) {
            for (int x = 0; x < this.mazeLevel[0].length; x++) {
                if (this.mazeLevel[y][x] != Tile.FLOOR && this.mazeLevel[y][x] != Tile.WALL) {
                    this.pillsLeft = this.pillsLeft + 1;
                }
            }
        }
    }

    /**
    * This function returns the tile at the specified screen location.
    * If the tile is neither wall nor floor, it turns the tile into floor.
    */
    public Tile popTile(double x, double y) {
        Tile tile = this.mazeLevel[posToGrid(y)][posToGrid(x)];

        if (tile != Tile.WALL && tile != Tile.FLOOR) {
            this.mazeLevel[posToGrid(y)][posToGrid(x)] = Tile.FLOOR;
            this.pillsLeft = this.pillsLeft - 1;
        }

        return tile;
    }

    /**
    * This function returns the tile size of the maze.
    */
    public int getTileSize(){
        return this.tileSize;
    }

    /**
    * This function returns true if the screen coordinate x, y contains a wall.
    */
    public boolean isWall(double x, double y) {
        return posToGrid(y) < 0 || posToGrid(y) >= this.mazeLevel.length
            || posToGrid(x) < 0 || posToGrid(x) >= this.mazeLevel[0].length
            || (this.mazeLevel[this.posToGrid(y)][this.posToGrid(x)] == Tile.WALL);
    }

    /**
    * This function takes a coordinate x, y in array space and returns true if it contains a wall.
    */
    public boolean isWallArray(int x, int y) {
        return y < 0 || y >= this.mazeLevel.length
            || x < 0 || x >= this.mazeLevel[0].length
            || this.mazeLevel[y][x] == Tile.WALL;
    }

    /**
    * This function converts a coordinate in the screen space to the array space.
    */
    private int posToGrid(double coordinate) {
        return (int)(coordinate / tileSize);
    }

    /**
    * This function draws the maze.
    */
    public void draw() {

        double smallPillSize = this.tileSize/3.8;
        double bigPillSize = this.tileSize/2.08;
        double mazeXLength = this.tileSize*mazeLevel[0].length;
        double mazeYLength = this.tileSize*(mazeLevel.length);
        this.gc.setFill(Color.BLACK);
        this.gc.fillRect(0, 0, mazeXLength ,mazeYLength);

        for (int y = 0; y < mazeLevel.length; y++) {
            for (int x = 0; x < mazeLevel[0].length; x++) {
                Tile cell = mazeLevel[y][x];
                switch (cell) {
                    case WALL:
                        this.gc.drawImage(this.spritesheet, 172, 24, 15, 15, x*this.tileSize, y*this.tileSize, this.tileSize, this.tileSize);
                        break;
                    case SMALL_PILL:
                        this.gc.setFill(Color.ORANGE);
                        this.gc.fillOval(x*this.tileSize + this.tileSize/2 - smallPillSize/2, y*this.tileSize + this.tileSize/2 - smallPillSize/2, smallPillSize, smallPillSize);
                        break;
                    case BIG_PILL:
                        this.gc.setFill(Color.ORANGE);
                        this.gc.fillOval(x*this.tileSize + this.tileSize/2 - bigPillSize/2, y*this.tileSize + this.tileSize/2 - bigPillSize/2, bigPillSize, bigPillSize);
                        break;
                }
            }
        }
    }

    /**
    * This function returns the x-coordinate in Array space of the closest floor tile
    * from the coordinates x, y given in screen space.
    */
    public int getClosestFloorTileX(double x, double y) {
        int resX = posToGrid(x);
        int resY = posToGrid(y);

        if (resX >= this.mazeLevel[0].length) {
            resX = this.mazeLevel[0].length - 1;
        }

        if (resY >= this.mazeLevel.length) {
            resY = this.mazeLevel.length - 1;
        } 

        int iterativeDepth = 1;
        while (isWallArray(resX, resY)) {
            for (int offsetY = -iterativeDepth; offsetY <= iterativeDepth; offsetY++) {
                for (int offsetX = -iterativeDepth; offsetX <= iterativeDepth; offsetX++) {
                    if (!isWallArray(resX + offsetX, resY + offsetY)) {
                        resX = resX + offsetX;
                        resY = resY + offsetY;
                    }
                }
            }
            iterativeDepth = iterativeDepth + 1;
        }

        return resX;
    }

    /**
    * This function returns the y-coordinate in Array space of the closest floor tile
    * from the coordinates x, y given in screen space.
    */
    public int getClosestFloorTileY(double x, double y) {
        int resX = posToGrid(x);
        int resY = posToGrid(y);

        if (resX >= this.mazeLevel[0].length) {
            resX = this.mazeLevel[0].length - 1;
        }

        if (resY >= this.mazeLevel.length) {
            resY = this.mazeLevel.length - 1;
        }

        int iterativeDepth = 1;
        while (isWallArray(resX, resY)) {
            for (int offsetY = -iterativeDepth; offsetY <= iterativeDepth; offsetY++) {
                for (int offsetX = -iterativeDepth; offsetX <= iterativeDepth; offsetX++) {
                    if (!isWallArray(resX + offsetX, resY + offsetY)) {
                        resX = resX + offsetX;
                        resY = resY + offsetY;
                    }
                }
            }
            iterativeDepth = iterativeDepth + 1;
        }

        return resY;
    }

    /**
    * returns true if there are no pills left in the maze.
    */
    public boolean allPillsEaten() {
        return (this.pillsLeft == 0);
    }
}
