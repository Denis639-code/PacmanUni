import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


/**
* Draws relevant game information to the screen for the player to see.
*/
public class HUD {
    private GraphicsContext gc;    
    private ScoreHolder scoreHolder;
    private int scorePosX;
    private int scorePosY;
    private int lifePosX;
    private int lifePosY;
    private int circleSize;


    /**
    * Constructor for HUD.
    */
    public HUD(GraphicsContext gc, ScoreHolder scoreHolder, int width, int height) {
        this.gc = gc;
        this.scoreHolder = scoreHolder;
        this.scorePosX = (int)(width*0.04);
        this.scorePosY = (int)(height*0.04);
        this.lifePosX = (int)(width*0.04);
        this.lifePosY = (int)(height*0.95);
        this.circleSize = (int)(height*0.04);
    }
    

    /**
    * Draws the HUD to the screen.
    */
    public void draw() {
        gc.setFill(Color.WHITE);
        gc.fillText("score " + this.scoreHolder.getScore(), scorePosX, scorePosY);

        gc.setFill(Color.YELLOW);
        for (int i = 0; i < scoreHolder.getLife(); i++) {
            this.gc.fillOval(lifePosX + circleSize*1.2*i, lifePosY, circleSize, circleSize);
        }
    }
}
