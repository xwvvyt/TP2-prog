package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class Personnage extends ObjetDuJeu {

    protected Point2D taille = new Point2D(120, 60);
    protected Point2D acceleration = new Point2D(0, 600);

    protected boolean toucheLeSol;

    // --- COOLDOWN ---
    private double tempsDepuisDernierTir = 0;
    private static final double DELAI_LANCER = 0.5;
    private int argent = 0;
    private int adresseActuelle = 0;// 0.5 sec entre tirs

    public Personnage() {
        position = new Point2D(
                0,
                MainJavaFX.HEIGHT - taille.getY()
        );
        velocite = Point2D.ZERO;
        toucheLeSol = true;
    }

    // --- TIR ---
    public Journaux lancerJournaux(double masse, double deltaTemps) {

        // On augmente le compteur de temps
        tempsDepuisDernierTir += deltaTemps;

        // Si aucun bouton de tir → ne rien faire
        boolean toucherX = Input.isKeyPressed(KeyCode.X);
        boolean toucherZ = Input.isKeyPressed(KeyCode.Z);
        boolean toucherShift = Input.isKeyPressed(KeyCode.SHIFT);

        if (!toucherX && !toucherZ)
            return null;

        // cooldown non terminé ?
        if (tempsDepuisDernierTir < DELAI_LANCER)
            return null;

        // reset cooldown
        tempsDepuisDernierTir = 0;

        // Force du lancé
        Point2D quantiteMouv;

        if (toucherZ)
            quantiteMouv = new Point2D(900, -900);
        else
            quantiteMouv = new Point2D(150, -1100);

        if (toucherShift)
            quantiteMouv = quantiteMouv.multiply(1.5);

        // vitesse du journal
        Point2D vitesseJ = velocite.add(quantiteMouv.multiply(1.0 / masse));

        // Position = centre du personnage
        Point2D positionJ = getCentre();

        return new Journaux(positionJ, vitesseJ, masse);
    }

    @Override
    public void update(double deltaTemps) {

        // --- DEBUT UPDATE ---
        boolean gauche = Input.isKeyPressed(KeyCode.LEFT);
        boolean droite = Input.isKeyPressed(KeyCode.RIGHT);

        velocite = new Point2D(
                Math.clamp(velocite.getX(), -300, +300),
                velocite.getY()
        );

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

        boolean jump = Input.isKeyPressed(KeyCode.SPACE) || Input.isKeyPressed(KeyCode.UP);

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
        // Mettre l'adresse actuelle selon la position du personnage



    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {
        var coordoEcran = camera.coordoEcran(position);

        context.drawImage(
                new Image("camelot1.png"),
                coordoEcran.getX(),
                coordoEcran.getY()
        );
    }
    public int getArgent() {
        return argent;
    }

    public int getAdresseActuelle() {
        return adresseActuelle;
    }

}
