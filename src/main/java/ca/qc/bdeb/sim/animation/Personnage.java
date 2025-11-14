package ca.qc.bdeb.sim.animation;

import com.sun.tools.javac.Main;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Personnage extends ObjetDuJeu {
    // position = coin en haut à gauche du flocon
    protected Point2D position = Point2D.ZERO;
    protected Point2D taille = new Point2D(120, 60);

    // Physique
    protected Point2D velocite = Point2D.ZERO;
    protected Point2D acceleration = new Point2D(0, 600);

    protected boolean toucheLeSol;

    public Personnage() {
        position = new Point2D(
                MainJavaFX.WIDTH / 2.0 - taille.getX() / 2.0,
                MainJavaFX.HEIGHT - taille.getY());
        toucheLeSol = true;
    }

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

//        if (jump) {
//            acceleration = new Point2D(acceleration.getX(), 1000);
//        } else if (Math.abs(velocite.getX()) > 0.5) {
//            int signe = velocite.getX() > 0 ? -1 : +1;
//            acceleration = new Point2D(acceleration.getX(), signe * 500);
//        } else {
//            velocite = new Point2D(acceleration.getX(), 0);
//            acceleration = new Point2D(acceleration.getX(), 0);
//        }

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

    public void draw(GraphicsContext context, Camera camera) {
        // Corps
        context.setFill(Color.web("#3de5c1ff"));

        var coordoEcran = camera.coordoEcran(position);

//        context.fillRect(position.getX(), position.getY(), taille.getX(), taille.getY());

        context.fillRect(
                coordoEcran.getX(), coordoEcran.getY(),
                taille.getX(), taille.getY());

        // Yeux
        double hauteurYeux = taille.getY() / 6.0;
        context.setFill(Color.BLACK);
        context.fillOval(
                position.getX() + taille.getX() * 0.25 - hauteurYeux / 2.0,
                position.getY() + taille.getY() * 0.2,
                hauteurYeux, hauteurYeux);
        context.fillOval(
                position.getX() + taille.getX() * 0.75 - hauteurYeux / 2.0,
                position.getY() + taille.getY() * 0.2,
                hauteurYeux, hauteurYeux);

        // Bouche
        context.strokeLine(
                position.getX() + taille.getX() * 0.2,
                position.getY() + taille.getY() * 0.7,
                position.getX() + taille.getX() * 0.8,
                position.getY() + taille.getY() * 0.8);
    }
}