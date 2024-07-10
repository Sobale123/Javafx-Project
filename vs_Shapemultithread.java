import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
* A program that shows randomly generated "art". When the user
* clicks a "Start" button, a new random artwork is generated every
* two seconds.
*
* This program demonstrates using a thread for a very simple
* animation. The thread uses Platform.runLater() to redraw
* the canvas on the JavaFX application thread.
*/
public class vs_Shapemultithread extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    
    private Canvas vs_canvas;
    private volatile boolean vs_running;
    private vs_Runner vs_runner;
    private Button vs_startButton;

    public void start(Stage stage) {
        vs_canvas = new Canvas(640,480);
        vs_redraw();
        vs_startButton = new Button("Start!");
        vs_startButton.setOnAction(e -> vs_doStartOrStop());
        HBox vs_bottom = new HBox(vs_startButton);
        vs_bottom.setStyle("-fx-padding: 6px; -fx-border-color: black; -fx-border-width: 3px 0 0 0");
        vs_bottom.setAlignment(Pos.CENTER);
        BorderPane vs_root = new BorderPane(vs_canvas);
        vs_root.setBottom(vs_bottom);
        Scene vs_scene = new Scene(vs_root);
        stage.setScene(vs_scene);
        stage.setTitle("Click Start to Make Random Art!");
        stage.setResizable(false);
        stage.setOnCloseRequest(e -> {
            vs_running = false;
            if (vs_runner != null) {
                vs_runner.interrupt();
            }
        });
        stage.show();
    }

    private void vs_doStartOrStop() {
        if (!vs_running) {
            vs_startButton.setText("Stop");
            vs_runner = new vs_Runner();
            vs_running = true;
            vs_runner.start();
        } else {
            vs_running = false;
            vs_startButton.setDisable(true);
            if (vs_runner != null) {
                vs_runner.interrupt();
                try {
                    vs_runner.join(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            vs_runner = null;
            vs_redraw();
            vs_startButton.setText("Start");
            vs_startButton.setDisable(false);
        }
    }

    private void vs_redraw() {
        GraphicsContext vs_g = vs_canvas.getGraphicsContext2D();
        double vs_width = vs_canvas.getWidth();
        double vs_height = vs_canvas.getHeight();
        if (!vs_running) {
            vs_g.setFill(Color.WHITE);
            vs_g.fillRect(0, 0, vs_width, vs_height);
            return;
        }
        Color vs_randomGray = Color.hsb(1, 0, Math.random());
        vs_g.setFill(vs_randomGray);
        vs_g.fillRect(0, 0, vs_width, vs_height);
        int vs_artType = (int)(3 * Math.random());
        switch (vs_artType) {
            case 0:
                vs_g.setLineWidth(2);
                for (int i = 0; i < 500; i++) {
                    int x1 = (int)(vs_width * Math.random());
                    int y1 = (int)(vs_height * Math.random());
                    int x2 = (int)(vs_width * Math.random());
                    int y2 = (int)(vs_height * Math.random());
                    Color randomHue = Color.hsb(360 * Math.random(), 1, 1);
                    vs_g.setStroke(randomHue);
                    vs_g.strokeLine(x1, y1, x2, y2);
                }
                break;

            case 1:
                for (int i = 0; i < 200; i++) {
                    int vs_centerX = (int)(vs_width * Math.random());
                    int vs_centerY = (int)(vs_height * Math.random());
                    Color vs_randomHue = Color.hsb(360 * Math.random(), 1, 1);
                    vs_g.setStroke(vs_randomHue);
                    vs_g.strokeOval(vs_centerX - 50, vs_centerY - 50, 100, 100);
                }
                break;
            default:
                vs_g.setStroke(Color.BLACK);
                vs_g.setLineWidth(4);
                for (int i = 0; i < 25; i++) {
                    int centerX = (int)(vs_width * Math.random());
                    int centerY = (int)(vs_height * Math.random());
                    int size = 30 + (int)(170 * Math.random());
                    Color randomColor = Color.color(Math.random(), Math.random(), Math.random());
                    vs_g.setFill(randomColor);
                    vs_g.fillRect(centerX - size / 2, centerY - size / 2, size, size);
                    vs_g.strokeRect(centerX - size / 2, centerY - size / 2, size, size);
                }
                break;
        }
    }

    private class vs_Runner extends Thread {
        public void run() {
            while (vs_running) {
                Platform.runLater(vs_Shapemultithread.this::vs_redraw);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
