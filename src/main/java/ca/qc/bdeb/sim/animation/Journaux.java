package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.Random;

public class Journaux extends ObjetDuJeu {

    Image image ;
    private Point2D vitesse;

    private final double gravite = 1500;

    public Journaux(Point2D positionDepart, Point2D vitesseDepart, double masse) {
        this.position = positionDepart;
        this.vitesse = vitesseDepart;

        image= new Image("journal.png");
    }

    @Override
    public void update(double deltaTemps) {


        vitesse = vitesse.add(0, gravite * deltaTemps);

        position = position.add(vitesse.multiply(deltaTemps));

        if (position.getY() >= MainJavaFX.HEIGHT - 20) {  // 20 = hauteur approximative du journal
            position = new Point2D(position.getX(), MainJavaFX.HEIGHT - 20);
            vitesse = Point2D.ZERO;  // s’arrête
        }
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {

        var posEcran = camera.coordoEcran(position);

        context.setFill(Color.BROWN);
        context.fillRect(posEcran.getX(), posEcran.getY(), 40, 20);
    }
}
