package ca.qc.bdeb.sim.animation;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.Random;

public class Partie {

    Random r = new Random();
    private Personnage personnage;
    private Camera camera;
    private Image background;
    Journaux journaux;
    private double masse;
    Partie() {
        personnage = new Personnage();
        camera = new Camera(personnage);
        background = new Image("bidenj.jpg");
//      journaux= new Journaux(personnage);
        this.masse = 1.0+ r.nextDouble();

    }

    public void update(double deltaTemps) {
        personnage.update(deltaTemps);
        camera.update(deltaTemps);
        journaux= personnage.lancerJournaux(masse);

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

        personnage.draw(context, camera);
    }

    public Camera getCamera() {
        return camera;
    }
}