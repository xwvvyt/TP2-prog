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
        this.taille = new Point2D(52, 31);
        this.rayon = 52 / 2; //la moitié de la largeur de l'image "journal"

        image = new Image("journal.png");
    }

    @Override
    public void update(double deltaTemps) {
        updatePhysique(deltaTemps);

        //pour limiter la vitsse à 1500px/s
        double max = 1500;
        velocite = velocite.multiply(max / velocite.magnitude());
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {
        var coordo = camera.coordoEcran(position);
        context.drawImage(image, coordo.getX(), coordo.getY());
    }

    // méthode pour vérifier si un journal est collision avec une boite ou une fenetre, référence: collision entre 2 balles dans animation 3
    public boolean estEnCollision(Point2D posRect, double largeur, double hauteur) {
        Point2D centreJournal = position;

        // trouver le point le plus proche du rectangle (boîte/fenêtre), on ne peut pas utiliser le rayon car un rectangle n'a pas de rayon
        double pointProcheX = Math.max(posRect.getX(), Math.min(centreJournal.getX(), posRect.getX() + largeur));
        double pointProcheY = Math.max(posRect.getY(), Math.min(centreJournal.getY(), posRect.getY() + hauteur));

        Point2D pointProche = new Point2D(pointProcheX, pointProcheY);

        // calculer distance avec dotProduct (comme collision entre balles)
        Point2D difference = centreJournal.subtract(pointProche);
        double distanceCarree = difference.dotProduct(difference);

        return distanceCarree < (rayon * rayon); // il y collision si la distance est plus petite que rayon

    }

    public void appliquerChampElectrique(Point2D champElectrique, double masse) {
        // la force électrique est égale au champ * charge du journal
        double qJournal = 900; // charge du journal
        Point2D forceElectrique = champElectrique.multiply(qJournal);

        // accélération = force / masse
        Point2D accelElectrique = forceElectrique.multiply(1.0 / masse);

        // accélération totale = gravité + électrique
        acceleration = new Point2D(0, 1500).add(accelElectrique);
    }
}


