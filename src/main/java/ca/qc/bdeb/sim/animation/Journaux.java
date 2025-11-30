package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Journaux extends ObjetDuJeu {

    private Image image;
    private double rayon; // pour les collisions

    public Journaux(Point2D positionDepart, Point2D vitesseDepart, double masse) {
        this.position = positionDepart;
        this.velocite = vitesseDepart;
        this.acceleration = new Point2D(0, 1500);

        this.rayon = 52/2; //la moitié de la largeur de l'image "journal"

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

    // méthode pour vérifier si un journal est collision avec une boite ou une fenetre, référence: collision entre 2 balles dans animation 3
    public boolean estEnCollision(Point2D posRect, double largeur, double hauteur) {
        Point2D centreJournal = position;

        // trouver le point le plus proche du rectangle
        double pointProcheX = Math.max(posRect.getX(), Math.min(centreJournal.getX(), posRect.getX() + largeur));
        double pointProcheY = Math.max(posRect.getY(), Math.min(centreJournal.getY(), posRect.getY() + hauteur));

        Point2D pointProche = new Point2D(pointProcheX, pointProcheY);

        // calculer distance avec dotProduct (comme collision entre balles)
        Point2D difference = centreJournal.subtract(pointProche);
        double distanceCarree = difference.dotProduct(difference);

        return distanceCarree < (rayon * rayon);         // il y collision si la distance est plus petite que rayon

    }

}


