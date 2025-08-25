package com.jeduardsystems.lineascurvas;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class CurvasFractalesApplication extends Application {

    @Override
    public void start(Stage stage) {
        int width = 800;
        int height = 600;

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.WHITESMOKE);
        gc.fillRect(0, 0, width, height);
        gc.setStroke(Color.DARKBLUE);
        gc.setLineWidth(2);

        drawKochCurve(gc, 50, 300, 750, 300, 5);

        Group root = new Group(canvas);
        Scene scene = new Scene(root, width, height);

        stage.setTitle("Curvas Fractales");
        stage.setScene(scene);
        stage.show();
    }

    private void drawKochCurve(GraphicsContext gc, double x1, double y1, double x5, double y5, int depth) {
        if (depth == 0) {
            gc.strokeLine(x1, y1, x5, y5);
            return;
        }

        double deltaX = x5 - x1;
        double deltaY = y5 - y1;

        double x2 = x1 + deltaX / 3;
        double y2 = y1 + deltaY / 3;

        double x3 = (0.5 * (x1 + x5)) + Math.sqrt(3) * (y1 - y5) / 6;
        double y3 = (0.5 * (y1 + y5)) + Math.sqrt(3) * (x5 - x1) / 6;

        double x4 = x1 + 2 * deltaX / 3;
        double y4 = y1 + 2 * deltaY / 3;

        drawKochCurve(gc, x1, y1, x2, y2, depth - 1);
        drawKochCurve(gc, x2, y2, x3, y3, depth - 1);
        drawKochCurve(gc, x3, y3, x4, y4, depth - 1);
        drawKochCurve(gc, x4, y4, x5, y5, depth - 1);
    }
    public static void main(String[] args) {
        launch();
    }
    }
