package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

import java.util.ArrayList;
import java.util.Random;

public class Partie {

    Random r = new Random();
    private Personnage personnage;
    private Camera camera;
    private Image background;
    ArrayList<Journaux> journalList;
    private double masse;
    protected int nbrjournal;

    ArrayList<Maison> maisons;
    ArrayList<ParticuleChargee> particules;

    private int niveau = 2;   // ← AJOUTÉ

    int adresse = 100;
    Journaux journaux;

    Partie() {
        personnage = new Personnage();
        camera = new Camera(personnage);
        journalList = new ArrayList<>();
        background = new Image("bidenj.jpg");

        this.masse = 1.0 + r.nextDouble(0, 1);
        nbrjournal = 12;
        maisons = new ArrayList<>(12);

        int x = 0, y = 0;

        for (int i = 0; i < 12; i++) {
            x = 1300 * (i + 1);
            y = 400;
            boolean abonne = r.nextInt(2) == 0;
            Maison m = new Maison(new Point2D(x, y), adresse, abonne);
            maisons.add(m);
            adresse += 2;
        }


        initParticules();
    }



    private void initParticules() {
        int N = Math.min((niveau - 1) * 30, 400);
        particules = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            double x = r.nextDouble() * 15600;
            double y = r.nextDouble() * MainJavaFX.HEIGHT;
            ParticuleChargee p = new ParticuleChargee(new Point2D(x, y));
            particules.add(p);
        }

    }

    public void update(double deltaTemps) {

        personnage.update(deltaTemps);
        camera.update(deltaTemps);

        if (nbrjournal > 0) {

            double masseALancer = 1.0 + r.nextDouble();
            Journaux nbrJournaux = personnage.lancerJournaux(masseALancer, deltaTemps);

            if (nbrJournaux != null) {
                journalList.add(nbrJournaux);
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

        for (Journaux j : journalList) {
            j.draw(context, camera);
        }

        personnage.draw(context, camera);

        for (Maison m : maisons) {
            m.draw(context, camera);
        }
        // DESSINER LES PARTICULES
        for (ParticuleChargee p : particules) {
            p.draw(context, camera);
        }
    }

    public Camera getCamera() {
        return camera;
    }
}
