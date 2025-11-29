package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.Random;

public class BoiteAuxLettres extends ObjetDuJeu{

    Random random= new Random();
    private Image normale;
    private Image vert;
    private Image rouge;
    private Point2D position;

    public BoiteAuxLettres(){

        normale= new Image("boite-aux-lettres.png");
        vert = new Image("boite-aux-lettres-vert.png");
        rouge = new Image("boite-aux-lettres-rouge.png");
        position= new Point2D(random.nextInt(10,250),random.nextInt());

    }




    @Override
    public void draw(GraphicsContext context, Camera camera) {


    }
}
