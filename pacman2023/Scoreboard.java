import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.Arrays;


/**
* The scoreboard holds a list of highscores.
* It is responsible for drawing itself
* and recording highscores.
*/
public class Scoreboard implements Subscriber {
    private GraphicsContext gc;
    private ScoreHolder scoreHolder;
    private int[] highScores;
    private int width;
    private int height;
    private int posX;
    private int posY;
    private boolean visible;

    /**
    * Constructor for scoreboard.
    */
    public Scoreboard(GraphicsContext gc, ScoreHolder scoreHolder, int screenWidth, int screenHeight) {
        this.gc = gc;
        this.scoreHolder = scoreHolder;
        this.width = screenWidth/2;
        this.height = screenHeight/2;
        this.posX = screenWidth/4;
        this.posY = screenHeight/8;
        this.highScores = new int[10];
        this.visible = false;
    }

    /**
    * Adds a score to the highscore list.
    * It makes sure to keep only the
    * highest scores in the list.
    */
    public void addScore(int score) {
        int i = 0;
        while (i<10 && highScores[i] != 0) {
            i++;
        }
        if (i<10) {
            highScores[i] = score;
        } else if (highScores[9] < score) {
            highScores[9] = score;
        }
        Arrays.sort(highScores);
        
    }

    /**
    * Draws the scoreboard on the screen,
    * only if it is supposed to be drawed.
    */
    public void draw() {
        if (this.visible) {
            this.gc.setFill(Color.BLACK);
            this.gc.setStroke(Color.WHITE);
            this.gc.fillRect(posX, posY, width, height);
            this.gc.strokeRect(posX, posY, width, height);
            
            gc.setFill(Color.WHITE);
            gc.fillText("Highscores", posX+20, posY+25);

            for (int i=0; i<10; i++) {
                gc.fillText((i+1) + ". " + highScores[9-i], posX+20, posY+50+25*i);
            }
        }
    }

    /**
    * Reacts to notifications from Pacman.
    */
    public void notify(GameEvent gameEvent) {
        switch (gameEvent) {
            case Start:
                this.visible = false;
                break;
            case Pause:
                this.visible = false;
                break;
            case GameOver:
                this.visible = true;
                this.addScore(scoreHolder.getScore());
                break;
        }
    }
}
