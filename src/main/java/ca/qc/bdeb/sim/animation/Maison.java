package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.Random;

public class Maison extends ObjetDuJeu{
    Random r= new Random();


    private Point2D position;
    private int adresse;



    public Maison(){
        adresse= r.nextInt(100,950);
        this.position= position;


    }
    public void update(double deltaTemps) {
        updatePhysique(deltaTemps);
    }
    @Override
    public void draw(GraphicsContext context, Camera camera) {


    }
}
