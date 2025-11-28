package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Partie {
    private Personnage personnage;
    private Camera camera;
    private Image background;
    private Image porte;
    private Image boiteAuxLettres;
    private Maisons maisons;

    Partie() {
        personnage = new Personnage();
        camera = new Camera(personnage);
        background = new Image("bidenj.jpg");
        porte = new Image("porte.png");
        boiteAuxLettres = new Image("boite-aux-lettres.png");
        maisons = new Maisons();
        maisons.genererMaisons();
    }

    public void update(double deltaTemps) {
        personnage.update(deltaTemps);
        camera.update(deltaTemps);
    }

    public void draw(GraphicsContext context, Camera camera) {
        double bgX = -camera.getPositionCamera().getX() * 1.5; // 2 = parallax speed
        double bgY = -camera.getPositionCamera().getY();

        double bgWidth = background.getWidth();
        double bgHeight = background.getHeight();

        int tilesX = (int) Math.ceil(15600 / bgWidth);
        int tilesY = (int) Math.ceil(MainJavaFX.HEIGHT / bgHeight) + 2;

        double startX = (bgX % bgWidth) - bgWidth;
        double startY = (bgY % bgHeight) - bgHeight;

        for (int x = 0; x < tilesX; x++) {
            for (int y = 0; y < tilesY; y++) {
                context.drawImage(background,
                        startX + x * bgWidth,
                        startY + y * bgHeight);
            }
        }

        for (int i = 0; i < 12; i++) {
            Point2D maisonPos = maisons.getPositionsMaisons().get(i); // va chercher la position de chaque maison
            context.drawImage(porte,
                    maisonPos.getX() - camera.getPositionCamera().getX(),
                    maisonPos.getY() - camera.getPositionCamera().getY());

            Point2D boitePos = maisons.getPositionsBoitesAuxLettres().get(i); // va chercher la position de chaque boite-aux-lettres
            context.drawImage(boiteAuxLettres,
                    boitePos.getX() - camera.getPositionCamera().getX(),
                    boitePos.getY() - camera.getPositionCamera().getY());
        }

        personnage.draw(context, camera);
    }

    public Camera getCamera() {
        return camera;
    }
}