package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;

public class Maisons {
    protected int adresse;
    protected List<Integer> adresses;
    protected List<Point2D> positionsMaisons; // position de chaque maison
    protected List<Point2D> positionsBoitesAuxLettres; // position de chaque boîte aux lettres
    protected int ymin; //ymin et ymax : le minimum et maximum des positions possible pour les boites au lettres, en référence à la hauteur de l'écran
    protected int ymax;
    protected int position;

    public Maisons() {
        adresse = (int)(Math.random() * (961 - 99) + 99); // Fixed range
        position = 1300; // première maison est toujours à x = 1300
        adresses = new ArrayList<>();
        positionsMaisons = new ArrayList<>();
        positionsBoitesAuxLettres = new ArrayList<>();

        ymin = 20 * (int)MainJavaFX.HEIGHT / 100;
        ymax = 70 * (int)MainJavaFX.HEIGHT / 100;
    }

    public void genererMaisons() {
        int xDroit = 0;

        for (int i = 0; i < 12; i++) {

            adresses.add(adresse); //rajoute d'abord l'adresse intitiale au arraylist, rajoute ensuite chaque adresse suivante
            positionsMaisons.add(new Point2D(position, MainJavaFX.HEIGHT - 100));
            System.out.println("maison " + i + " déssiné à x=" + position);

            //context.drawImage(new Image("porte.png"),
                    //position,0);

            xDroit = position + 143;
            int xBoite = xDroit + 200;
            int yBoite = (int)(Math.random() * (ymax - ymin) + ymin); // y aléatoire entre ymin et ymax
            positionsBoitesAuxLettres.add(new Point2D(xBoite, yBoite));
            //context.drawImage(new Image("boite-aux-lettres.png"),
                   // position,0);

            adresse += 2;
            position += 1300; // espacement entre maisons
        }
    }

    public List<Point2D> getPositionsMaisons() {
        return positionsMaisons;
    }

    public List<Point2D> getPositionsBoitesAuxLettres() {
        return positionsBoitesAuxLettres;
    }

    public List<Integer> getAdresses() {
        return adresses;
    }
}