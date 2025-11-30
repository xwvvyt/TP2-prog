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

    private double tempsDepuisDernierTir = 0;
    private static final double DELAI_LANCER = 0.5;

    public Personnage() {
        position = new Point2D(
                0,
                MainJavaFX.HEIGHT - taille.getY());
        velocite = Point2D.ZERO;
        toucheLeSol = true;
    }

    @Override
    public void update(double deltaTemps) {
        boolean gauche = Input.isKeyPressed(KeyCode.LEFT);
        boolean droite = Input.isKeyPressed(KeyCode.RIGHT);


        // Mouvement horizontal
        if (gauche) {
            acceleration = new Point2D(-300, acceleration.getY());
        } else if (droite) {
            acceleration = new Point2D(300, acceleration.getY());
        } else if (Math.abs(velocite.getX()) - 400 > 0.5) { //met la vitesse/retourne la vitesse à 400px si aucune touche n'est appuyé
            int signe = velocite.getX() > 400 ? -1 : +1;
            acceleration = new Point2D(signe * 300, acceleration.getY()); //donne une accélération de 300 px vers la droite ou gauche dépendamment du signe
        } else {
            //velocite = new Point2D(400, velocite.getY());
            acceleration = new Point2D(400, acceleration.getY()); //donne une accélération constante de 400pixels vers l'avant
        }

        velocite = new Point2D(
                Math.clamp(velocite.getX(), 200, +600), //limite la vitesse vers la droite à 200 pour pas s'arrêter, et met un max de 600 pour ne pas aller trop vite
                velocite.getY()
        );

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
                Math.clamp(position.getX(), 0, 15600 + 1.5*MainJavaFX.WIDTH - taille.getX()),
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

}