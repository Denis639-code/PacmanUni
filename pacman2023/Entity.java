import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
* Superclass intended for writing movable and drawable objects.
*/
public abstract class Entity {
    protected static final Image spritesheet = new Image("/Sprites/Sprites.png");

    protected double x;
    protected double y;
    protected int size;

    protected double speed;
    protected Direction direction = Direction.NONE;

    protected MazeProxy maze;

    private double spawnX;
    private double spawnY;

    private int spriteX;
    private int spriteY;
    private int spriteWidth = 16;
    private int spriteHeight = 16;

    private GraphicsContext gc;
    private int cycleLength;

    private boolean spriteDirectional = false;
    private int spriteDirection = 0;
    private boolean spriteOscillate = false;
    private boolean baseSprite = false;
    private int baseSpriteX;
    private int baseSpriteY;
    private int baseSpriteNum;



    /**
    * Constructor for Entity.
    */
    public Entity(MazeProxy maze, GraphicsContext gc) {
        this.maze = maze;
        this.gc = gc;

        int tileSize = maze.getTileSize();

        this.size = (int)(tileSize*0.8);
        this.speed = 5*tileSize;
    }

    /**
    * Sets the spawnpoint for the entity.
    */
    protected void setSpawn(int x, int y) {
        this.spawnX = x;
        this.spawnY = y;
    }

    /**
    * Sets the Sprite point for the entity.
    */
    protected void setSprite(int x, int y, int cycleLength) {
        this.spriteX = x;
        this.spriteY = y;
        this.cycleLength = cycleLength;
    }

    /**
    * Sets the sprite dimensions for the entity.
    */
    protected void setSpriteSize(int width, int height) {
        this.spriteWidth = width;
        this.spriteHeight = height;
    }

    /**
    * sets a basesprite for the entity.
    * A basesprite is used, if a frame is used no matter the
    * direction of the sprite.
    */
    protected void setBaseSprite(int baseSpriteX, int baseSpriteY, int baseSpriteNum) {
        this.baseSprite = true;
        this.baseSpriteX = baseSpriteX;
        this.baseSpriteY = baseSpriteY;
        this.baseSpriteNum = baseSpriteNum;
    }

    /**
    * Sets whether the sprite should change depending on the directoin of movement.
    */
    protected void setSpriteDirectional(boolean value) {
        this.spriteDirectional = value;
    }

    /**
    * Sets whether the sprite animation should oscillate.
    * For a cycle of 3 frames, not oscillating would go 0 1 2 0 1 2 ...
    * But an oscillating cycle would go 0 1 2 1 0 1 2 1 0 ...
    */
    protected void setSpriteOscillate(boolean value) {
        this.spriteOscillate = value;
    }

    /**
    * Returns the x-coordinate of the entity.
    */
    public double getX() {
        return this.x;
    }

    /**
    * Returns the y-coordinate of the entity.
    */
    public double getY() {
        return this.y;
    }


    /**
    * returns the size of the entity.
    */
    public int getSize() {
        return this.size;
    }

    /**
    * returns true if this entity overlaps with the other entity. otherwise false.
    */
    public boolean collidesWith(Entity entity) {
        return Math.abs(this.x - entity.x) < (this.size + entity.size)/2 && Math.abs(this.y - entity.y) < (this.size + entity.size)/2;
    }

    /**
    * returns true if this entity overlaps with the other object. otherwise false.
    */
    public boolean collidesWith(double objectX, double objectY, int objectSize) {
        return Math.abs(this.x - objectX) < (this.size + objectSize)/2 && Math.abs(this.y - objectY) < (this.size + objectSize)/2;
    }

    /**
    * Draws the entity on the screen.
    */
    public void draw(long t) {
        if (spriteOscillate) {
            this.drawOscillate(t);
        } else {
            int i = (int)(4*t/(1000000000L))%3;
            this.drawSprite(i);
        }
        // this.gc.drawImage(this.spritesheet, this.spriteX + 16*i, this.spriteY, this.spriteWidth, this.spriteHeight, this.x, this.y, this.size, this.size);
    }

    /**
    * Draws the desired sprite frame on the screen.
    */
    private void drawSprite(int spriteNum) {
        if (spriteDirectional) {
            switch (this.direction) {
                case UP:
                    this.spriteDirection = 2;
                    break;
                case DOWN:
                    this.spriteDirection = 3;
                    break;
                case RIGHT:
                    this.spriteDirection = 0;
                    break;
                case LEFT:
                    this.spriteDirection = 1;
                    break;
            }
        }

        if (baseSprite && spriteNum == baseSpriteNum) {
            this.gc.drawImage(this.spritesheet, this.baseSpriteX, this.baseSpriteY, this.spriteWidth, this.spriteHeight, this.x, this.y, this.size, this.size);
        } else {
            this.gc.drawImage(this.spritesheet, this.spriteX + this.spriteWidth*spriteNum, this.spriteY + this.spriteHeight*this.spriteDirection, this.spriteWidth, this.spriteHeight, this.x, this.y, this.size, this.size);
        }
    }

    /**
    * This function draws the entity in an oscillating fashion.
    */
    private void drawOscillate(long t) {
        int i = (int)(4*t/(1000000000L))%(2*this.cycleLength-2);

        if (i >= this.cycleLength){
            i = this.cycleLength - (i%this.cycleLength) - 2;
        }
        drawSprite(i);
    }

    /**
    * Moves the entity forward in the entity's direction.
    */
    public void moveForward(double time) {
        double deltaX = 0;
        double deltaY = 0;
        double testX = this.size/2;
        double testY = this.size/2;

        switch (direction) {
            case NONE:
                break;
            case UP:
                deltaY = -speed;
                testY = testY - this.size/2;
                break;
            case DOWN:
                deltaY = speed;
                testY = testY + this.size/2;
                break;
            case LEFT:
                deltaX = -speed;
                testX = testX - this.size/2;
                break;
            case RIGHT:
                deltaX = speed;
                testX = testX + this.size/2;
                break;
        }

        double newX = x + deltaX * time;
        double newY = y + deltaY * time;

        testX = testX + newX;
        testY = testY + newY;


        if (canMove(testX, testY)) {
            x = newX;
            y = newY;

        }
        else {
            this.stop();
        }
    }

    /**
    * returns true if the entity can move in it's forward direction.
    */
    protected boolean canMove(double newX, double newY) {
        return !(this.maze.isWall(newX, newY));
    }

    /**
    * resets the position of the entity to it's spawn location.
    */
    public void reset() {
        this.x = spawnX;
        this.y = spawnY;
    }

    /**
    * sets the current direction of the entity to NONE.
    */
    public void stop() {
        this.direction = Direction.NONE;
    }


    /**
    * Returns the direction of the entity.
    */
    public Direction getDirection() {
        return this.direction;
    }

    /**
    * Returns the current position of the entity.
    */
    public double[] getPosition() {
        return new double[]{x, y};
    }

    /**
    * Handles all actions associated with the death of an entity.
    */
    public void die() {
        this.reset();
    }
}
