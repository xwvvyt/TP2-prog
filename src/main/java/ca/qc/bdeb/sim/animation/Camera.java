package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;

public class Camera {
    private Point2D positionCamera;
    private Personnage personnage;

    public Camera(Personnage personnage) {
        this.personnage = personnage;
        this.positionCamera = Point2D.ZERO;
    }

    public Point2D coordoEcran(Point2D positionMonde) {
        return positionMonde.subtract(positionCamera);
    }

    public Point2D getPositionCamera() {
        return positionCamera;
    }

    public void setPositionCamera(Point2D positionCamera) {
        this.positionCamera = positionCamera;
    }

    public void update(double deltaTemps) {
        Point2D cameraTarget = personnage.getCentre().subtract(new Point2D((MainJavaFX.WIDTH * 20 / 100), MainJavaFX.HEIGHT - 144));

        //positionCamera = cameraTarget;
        double targetX = personnage.position.getX() - (MainJavaFX.WIDTH * 0.2);  // (MainJavaFX.WIDTH * 0.2) : la caméra suit le camelot à 20% de l'écran
        positionCamera = new Point2D(targetX, 0);}
}