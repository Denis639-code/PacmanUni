import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


/**
* Entry point for the application.
* Responsible for initializing all objects,
* and running an animation loop.
*/
public class Game extends Application {
    private Pacman pacman;
    private Ghost[] ghosts;
    private HUD hud;
    private Scoreboard scoreboard;
    private MazeProxy maze;

    private GraphicsContext gc;
    private AnimationTimer gameLoop;
    private int width = 560;
    private int height = 660;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("PACMAN 18");

        Group root = new Group();

        final Canvas canvas = new Canvas(width,height);
        root.getChildren().add(canvas);

        this.gc = canvas.getGraphicsContext2D();
        gc.setLineWidth(2);
        Font theFont = Font.font("Times New Roman", FontWeight.BOLD, 24);
        gc.setFont(theFont);

        Scene s = new Scene(root, width, height, Color.BLACK);
        s.setOnKeyPressed(new EventHandler<KeyEvent>() {
            public void handle(KeyEvent keyEvent) {
                pacman.handleInput(keyEvent.getCode());
            }
        }
        );

        stage.setScene(s);
        stage.show();

        this.maze = new MazeProxy(gc, width, height);

        this.pacman = new Pacman(this.maze, this.gc);

        this.ghosts = new Ghost[4];
        this.ghosts[0] = new Ghost(this.maze, this.gc, this.pacman);
        this.ghosts[1] = new Ghost(this.maze, this.gc, this.pacman);
        this.ghosts[2] = new Ghost(this.maze, this.gc, this.pacman);
        this.ghosts[3] = new Ghost(this.maze, this.gc, this.pacman);

        this.hud = new HUD(this.gc, this.pacman, this.width, this.height);
        this.scoreboard = new Scoreboard(this.gc, this.pacman, this.width, this.height);

        this.pacman.addSubscriber(this.maze);
        this.pacman.addSubscriber(this.scoreboard);
        for (Ghost ghost : ghosts) {
            this.pacman.addSubscriber(ghost);
        }
 
        this.gameLoop = new AnimationTimer() {
            private long prevNanoTime = System.nanoTime();

            public void handle(long currentNanoTime) {
                if (currentNanoTime-prevNanoTime > 1000000000L/60) {
                    double t = (currentNanoTime - prevNanoTime) / 1000000000.0;
                    prevNanoTime = currentNanoTime;

                    pacman.moveForward(t);
                    for (Ghost ghost : ghosts) {
                        ghost.moveForward(t);
                    }

                    maze.draw();
                    for (Ghost ghost : ghosts) {
                        ghost.draw(currentNanoTime);
                    }
                    pacman.draw(currentNanoTime);
                    hud.draw();

                    scoreboard.draw();

                }
            }
        };

        gameLoop.start();
    }
}
