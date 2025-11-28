package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Personnage extends ObjetDuJeu {
    // position = coin en haut à gauche du personnage
    protected Point2D taille = new Point2D(120, 60);
    // Physique
    protected Point2D acceleration = new Point2D(0, 600);

    protected boolean toucheLeSol;
    private double dernierLancer=0;
    private static final double DL =0;

    public Personnage() {
        position = new Point2D(
                0,
                MainJavaFX.HEIGHT - taille.getY());
        velocite = Point2D.ZERO;
        toucheLeSol = true;
    }

    public Journaux lancerJournaux(double masse){

        boolean toucherX = Input.isKeyPressed(KeyCode.X);
        boolean toucherZ = Input.isKeyPressed(KeyCode.Z);
        boolean toucherShift = Input.isKeyPressed(KeyCode.SHIFT);

        // Si aucune touche de tir → ne rien lancer
        if (!toucherX && !toucherZ)
            return null;

        Point2D quantiteMouv;

        if (toucherZ)
            quantiteMouv = new Point2D(900, -900);
        else    // ici on sait que toucherX == true
            quantiteMouv = new Point2D(150, -1100);

        if (toucherShift)
            quantiteMouv = quantiteMouv.multiply(1.5);

        // vitesse du journal
        Point2D vitesseJ = velocite.add(quantiteMouv.multiply(1.0 / masse));

        // position de départ = centre du personnage
        Point2D positionJ = getCentre();

        return new Journaux(positionJ, vitesseJ, masse);
    }


    @Override
    public void update(double deltaTemps) {
        boolean gauche = Input.isKeyPressed(KeyCode.LEFT);
        boolean droite = Input.isKeyPressed(KeyCode.RIGHT);

        velocite = new Point2D(
                Math.clamp(velocite.getX(), -300, +300),
                velocite.getY()
        );

        // Mouvement horizontal
        if (gauche) {
            acceleration = new Point2D(-1000, acceleration.getY());
        } else if (droite) {
            acceleration = new Point2D(+1000, acceleration.getY());
        } else if (Math.abs(velocite.getX()) > 0.5) {
            int signe = velocite.getX() > 0 ? -1 : +1;
            acceleration = new Point2D(signe * 500, acceleration.getY());
        } else {
            velocite = new Point2D(0, velocite.getY());
            acceleration = new Point2D(0, acceleration.getY());
        }

        // Sauter avec Espace ou Flèche vers le haut
        boolean jump = Input.isKeyPressed(KeyCode.SPACE)
                || Input.isKeyPressed(KeyCode.UP);

        // Sauter = donner une vitesse vers le haut
        if (toucheLeSol && jump) {
            velocite = new Point2D(velocite.getX(), -300);
            toucheLeSol = false;
        }

        velocite = velocite.add(acceleration.multiply(deltaTemps));
        position = position.add(velocite.multiply(deltaTemps));

        if (position.getY() + taille.getY() >= MainJavaFX.HEIGHT) {
            toucheLeSol = true;
            velocite = new Point2D(velocite.getX(), 0);
        }

        position = new Point2D(
                Math.clamp(position.getX(), 0, MainJavaFX.WIDTH - taille.getX()),
                Math.clamp(position.getY(), 0, MainJavaFX.HEIGHT - taille.getY())
        );
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {
        //context.setFill(Color.web("#3de5c1ff"));

        var coordoEcran = camera.coordoEcran(position);

        context.drawImage(new Image("camelot1.png"),
                coordoEcran.getX(),coordoEcran.getY());

    }



}