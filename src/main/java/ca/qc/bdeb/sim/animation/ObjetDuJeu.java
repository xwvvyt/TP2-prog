package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

public abstract class ObjetDuJeu {
    protected Point2D position = Point2D.ZERO;
    protected Point2D velocite = Point2D.ZERO;
    protected Point2D acceleration = Point2D.ZERO;
    protected Point2D taille =  Point2D.ZERO;

    public abstract void draw(GraphicsContext context, Camera camera);

    protected void updatePhysique(double deltaTemps) {

        velocite = velocite.add(acceleration.multiply(deltaTemps));
        position = position.add(velocite.multiply(deltaTemps));
    }

    public void update(double deltaTemps) {
        updatePhysique(deltaTemps);
    }

    public double getHaut() {
        return position.getY();
    }
    public double getBas() {
        return position.getY() + taille.getY();
    }
    public double getGauche() {
        return position.getX();
    }
    public double getDroite() {
        return position.getX() + taille.getX();
    }
    public Point2D getCentre() {
        return position.add(taille.multiply(1/2.0));
    }


}
