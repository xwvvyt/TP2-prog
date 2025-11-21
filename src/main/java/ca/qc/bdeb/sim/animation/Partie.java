package ca.qc.bdeb.sim.animation;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Partie {
    private Personnage personnage;
    private Camera camera;
    private Image background;

    Partie() {
        personnage = new Personnage();
        camera = new Camera(personnage);
        background = new Image("bidenj.jpg");
    }

    public void update(double deltaTemps) {
        personnage.update(deltaTemps);
        camera.update(deltaTemps);
    }

    public void draw(GraphicsContext context, Camera camera) {
        double bgX = -camera.getPositionCamera().getX() * 2; // 0.5 = parallax speed
        double bgY = -camera.getPositionCamera().getY() * 2;

        double bgWidth = background.getWidth();
        double bgHeight = background.getHeight();

        int tilesX = (int) Math.ceil(MainJavaFX.WIDTH / bgWidth) + 2;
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