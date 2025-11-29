package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Fenetre extends ObjetDuJeu{
    Image fenetreNormal = new Image("fenetre.png");
    Image fenetreBriseeVert = new Image("fenetre-brisee-vert.png");
    Image fenetreBriseeRouge = new Image("fenetre-brisee-rouge.png");

    public Fenetre(){

    }


    Point2D positionFenetre;
    @Override
    public void draw(GraphicsContext context, Camera camera) {

        var coordoEcran = camera.coordoEcran(positionFenetre);

        context.drawImage( fenetreNormal, coordoEcran.getX(), coordoEcran.getY());

    }
}
