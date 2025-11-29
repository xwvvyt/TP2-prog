package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.Random;

public class Maison extends ObjetDuJeu {
    Random r = new Random();
    private static final Image IMG = new Image("porte.png");
    private Point2D positionMaison;
    private Point2D positionBoiteAuLettre;


    private int adresse;
    ArrayList<Fenetre> FenetreMaison= new ArrayList<>();


    public Maison(Point2D positionMaison,int adresse,boolean abbonne) {

        this.adresse = adresse;
        this.positionMaison = positionMaison;
        this.positionBoiteAuLettre= positionMaison.add(40,0);

    }



    public void update(double deltaTemps) {
       //
    }
    @Override
    public void draw(GraphicsContext context, Camera camera) {
        var coordoEcran = camera.coordoEcran(positionMaison);

        context.drawImage(IMG, coordoEcran.getX(), coordoEcran.getY());

    }
}
