package ca.qc.bdeb.sim.animation;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Random;

public class Partie {

    Random r = new Random();
    private Personnage personnage;
    private Camera camera;
    private Image background;
    ArrayList <Journaux> journalList;
    private double masse;
    protected int nbrjournal;
    private Maison maison;
    Maison[] toutMaison;
    ArrayList <Maison> maisons;
    Journaux journaux;
    Partie() {
        personnage = new Personnage();
        camera = new Camera(personnage);
        journalList=new ArrayList<>();
        background = new Image("bidenj.jpg");
//      journaux= new Journaux(personnage);
        this.masse = 1.0+ r.nextDouble(0,1);
        nbrjournal= 12;
        toutMaison= new Maison[12];

    }

    public void update(double deltaTemps) {

        personnage.update(deltaTemps);
        camera.update(deltaTemps);

        if (nbrjournal > 0) {

            Journaux nouv = personnage.lancerJournaux(masse, deltaTemps);

            if (nouv != null) {
                journalList.add(nouv);
                nbrjournal--;
            }

            if (Input.isKeyPressed(KeyCode.Q)) {
                nbrjournal += 10;
            }
        }


        for (Journaux j : journalList) {
            j.update(deltaTemps);
        }
    }


    public void draw(GraphicsContext context, Camera camera) {

        double bgX = -camera.getPositionCamera().getX() * 1.5;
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


        for(Journaux j : journalList ){
            j.draw(context, camera);

        }
        personnage.draw(context, camera);
    }

    public Camera getCamera() {
        return camera;
    }
}