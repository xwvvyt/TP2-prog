package ca.qc.bdeb.sim.animation;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;

import java.util.Random;

public class Journaux extends ObjetDuJeu{
    Random r = new Random();
    private Personnage personnage;
    private boolean toucherX= Input.isKeyPressed(KeyCode.X);
    private boolean toucherZ= Input.isKeyPressed(KeyCode.Z);
    private boolean toucherSHift = Input.isKeyPressed(KeyCode.SHIFT);
    private   int gravité= 1500;
    private int qtmouv;
    private Point2D position =personnage.getCentre() ;
    private Point2D vitesse;
    private double masse= r.nextDouble(1,2);




public Journaux(Personnage personnage){
    this.position= position;
    this.vitesse= vitesse;

}

    @Override
    public void update(double deltaTemps) {


        if (toucherX = true) {


        } else {

        }
    if(toucherZ=true){

    }
    else{

    }
    vitesse= vitesse.add(0, gravité*deltaTemps);





    }

    public boolean isToucherX() {
        return toucherX;
    }

    public boolean isToucherY() {
        return toucherZ;
    }

    @Override
    public void draw(GraphicsContext context, Camera camera) {

        Canvas c= new Canvas();
        GraphicsContext j = c.getGraphicsContext2D();
        j.fillRect(60,60,90,60);


    }

}
