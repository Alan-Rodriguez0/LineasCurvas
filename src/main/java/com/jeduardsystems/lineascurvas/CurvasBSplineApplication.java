package com.jeduardsystems.lineascurvas;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;

public class CurvasBSplineApplication extends Application {

    @Override
    public void start(Stage stage) {
        // Puntos de control
        double[][] controlPoints = {
                {150, 350},
                {250, 150},
                {350, 250},
                {450, 150}
        };
        Group root = new Group();
        for (double[] p : controlPoints) {
            Circle c = new Circle(p[0], p[1], 5, Color.BLACK);
            root.getChildren().add(c);
        }
        for (int i = 0; i < controlPoints.length - 1; i++) {
            Line l = new Line(
                    controlPoints[i][0], controlPoints[i][1],
                    controlPoints[i + 1][0], controlPoints[i + 1][1]
            );
            l.setStroke(Color.GRAY);
            l.getStrokeDashArray().addAll(5d, 5d);
            root.getChildren().add(l);
        }
        Polyline splineCurve = new Polyline();
        splineCurve.setStroke(Color.BLUE);
        splineCurve.setStrokeWidth(2);

        double step = 0.01;
        for (double t = 0; t <= 1; t += step) {
            double[] p = calculateBSplinePoint(controlPoints, t);
            splineCurve.getPoints().addAll(p[0], p[1]);
        }

        root.getChildren().add(splineCurve);

        Scene scene = new Scene(root, 600, 400, Color.WHITESMOKE);
        stage.setTitle("Curvas B-Spline");
        stage.setScene(scene);
        stage.show();
    }

    private double[] calculateBSplinePoint(double[][] cp, double t) {
        double x = 0, y = 0;
        double[] B = new double[4];

        B[0] = (Math.pow(1 - t, 3)) / 6.0;
        B[1] = (3 * Math.pow(t, 3) - 6 * Math.pow(t, 2) + 4) / 6.0;
        B[2] = (-3 * Math.pow(t, 3) + 3 * Math.pow(t, 2) + 3 * t + 1) / 6.0;
        B[3] = Math.pow(t, 3) / 6.0;

        for (int i = 0; i < 4; i++) {
            x += B[i] * cp[i][0];
            y += B[i] * cp[i][1];
        }

        return new double[]{x, y};
    }
    public static void main(String[] args) {
        launch();
    }
}
