import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
public class hello extends Application {
@Override
public void start(Stage primaryStage) {
Button vs_btn = new Button();
vs_btn.setText("Say 'Hello Vaishnavi'");
vs_btn.setOnAction(new EventHandler<ActionEvent>() {
@Override
public void handle(ActionEvent event) {
System.out.println("Hello Vaishnavi!");
}
});
StackPane vs_root = new StackPane();

vs_root.getChildren().add(vs_btn);
Scene vs_scene = new Scene(vs_root, 300, 250);
primaryStage.setTitle("Hello Vaishnavi!");
primaryStage.setScene(vs_scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}
}
