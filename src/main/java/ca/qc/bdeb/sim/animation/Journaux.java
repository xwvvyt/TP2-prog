package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.Random;
public class Journaux extends ObjetDuJeu {

    private Image image;

    public Journaux(Point2D positionDepart, Point2D vitesseDepart, double masse) {
        this.position = positionDepart;


        this.velocite = vitesseDepart;
        this.acceleration = new Point2D(0, 1500);

        image = new Image("journal.png");
    }

    @Override
    public void update(double deltaTemps) {
        updatePhysique(deltaTemps);
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {
        var coordo = camera.coordoEcran(position);
        context.drawImage(image, coordo.getX(), coordo.getY());
    }
}
