/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mp5s25fitch;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 *
 * @author ashle
 */
public class ClickTheCircle extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Pane p = new Pane();
        Scene s = new Scene(p, 200, 200);

        Circle c = new Circle(100, 300, 50);

        c.centerXProperty().bind(p.widthProperty().divide(2));
        c.centerYProperty().bind(p.heightProperty().divide(2));

        p.getChildren().add(c);
        c.setOnMousePressed(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                c.setFill(Color.BLACK);
            }
        });
        c.setOnMouseReleased(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                c.setFill(Color.WHITE);
                c.setStroke(Color.BLACK);
            }
        });

        primaryStage.setTitle("Click the circle!");
        primaryStage.setScene(s);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
