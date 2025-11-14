package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;

public class Camera {
    protected Point2D position = Point2D.ZERO;
    protected Point2D velocite = Point2D.ZERO;
    protected Point2D acceleration = new Point2D(0, 600);

    public Camera(Point2D position, Point2D velocite, Point2D acceleration, Point2D positionCamera) {
        this.position = position;
        this.velocite = velocite;
        this.acceleration = acceleration;
        this.positionCamera = positionCamera;
    }

    private Point2D positionCamera;
    public Point2D coordoEcran(Point2D positionMonde) {
        return positionMonde.subtract(positionCamera);
    }
// ...
// Getters/Setters au besoin

    public Point2D getPositionCamera() {
        return positionCamera;
    }

    public void setPositionCamera(Point2D positionCamera) {
        this.positionCamera = positionCamera;
    }

    public void update(double deltaTemps) {
        positionCamera =
                positionCamera.add(velocite.multiply(deltaTemps));
    }
}