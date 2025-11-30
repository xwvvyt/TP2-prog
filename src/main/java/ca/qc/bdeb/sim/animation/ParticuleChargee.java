package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.Random;

public class ParticuleChargee extends ObjetDuJeu {
    Random r = new Random();

    Point2D positionParticules;
    double teinte; // random entre 0 et 360
    Color couleur;


    public ParticuleChargee() {

        double largeurNiveau = 15600;
        double hauteurNiveau = MainJavaFX.HEIGHT;

        positionParticules = new Point2D(r.nextDouble() * largeurNiveau, r.nextDouble() * hauteurNiveau);
        teinte = r.nextInt(360);
        couleur = Color.hsb(teinte, 1, 1);
    }


    public ParticuleChargee(Point2D pos) {
        positionParticules = pos;
        teinte = r.nextInt(360);
        couleur = Color.hsb(teinte, 1, 1);
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {
        var coordoEcran = camera.coordoEcran(positionParticules);
        context.setFill(couleur);
        context.fillOval(coordoEcran.getX() - 10, coordoEcran.getY() - 10, 20, 20);
    }

    public Point2D champElectrique(Point2D point) {
        Point2D vecteurDirection = point.subtract(positionParticules).normalize();
        double distance = point.distance(positionParticules);
        if (distance < 1) distance = 1;  // éviter division par zéro
        double k = 90;
        double q = 900;
        double E = k * q / (distance * distance);
        return vecteurDirection.multiply(E);
    }

}
