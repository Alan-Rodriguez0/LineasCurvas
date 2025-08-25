package com.jeduardsystems.lineascurvas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.stage.Stage;

public class CurvasBezierApplication extends Application {

    @Override
    public void start(Stage stage) {
        Pane root = new Pane();

        Path path = new Path();
        path.setStroke(Color.DARKRED);
        path.setStrokeWidth(2);
        path.setFill(null);

        path.getElements().add(new MoveTo(100, 300));

        path.getElements().add(new CubicCurveTo(150, 100, 250, 500, 300, 300));
        path.getElements().add(new CubicCurveTo(350, 100, 450, 500, 500, 300));
        path.getElements().add(new CubicCurveTo(550, 100, 650, 500, 700, 300));

        root.getChildren().add(path);

        Scene scene = new Scene(root, 800, 600);

        stage.setScene(scene);
        stage.setTitle("Curvas Bezier");
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
    }
