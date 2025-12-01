package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Maisons {
    protected int adresse;
    protected List<Integer> adresses;
    protected List<Point2D> positionsMaisons; // position de chaque maison
    protected List<Point2D> positionsBoitesAuxLettres; // position de chaque boîte aux lettres
    protected List<List<Point2D>> positionsFenetres;
    protected int ymin; //ymin et ymax : le minimum et maximum des positions possible pour les boites au lettres, en référence à la hauteur de l'écran
    protected int ymax;
    protected int position;
    protected HashMap<Integer, Boolean> abonnes; // stock chaque adresse et si elle est abonne
    protected HashMap<Point2D, Boolean> boitesTouchees; // stock chaque boite et si un journal l'a touché
    protected HashMap<Point2D, Boolean> fenetresCassees; // stock chaque fenetre et si elle est brisé

    public Maisons() {
        adresse = (int)(Math.random() * (961 - 99) + 99);
        position = 1300; // première maison est toujours à x = 1300
        adresses = new ArrayList<>();
        positionsMaisons = new ArrayList<>();
        positionsBoitesAuxLettres = new ArrayList<>();
        positionsFenetres = new ArrayList<>();
        abonnes = new HashMap<>();
        boitesTouchees = new HashMap<>();
        fenetresCassees = new HashMap<>();
        ymin = 20 * (int)MainJavaFX.HEIGHT / 100;
        ymax = 70 * (int)MainJavaFX.HEIGHT / 100;
    }

    public void genererMaisons() {
        int xDroit = 0;

        for (int i = 0; i < 12; i++) {

            adresses.add(adresse); //rajoute d'abord l'adresse intitiale au arraylist, rajoute ensuite chaque adresse suivante
            int intAbonne = (int)(Math.random() * (2 - 1 + 1)) + 1; //prend une valeur aléatoire de 1 ou 2
            boolean estAbonne;
            if (intAbonne == 1){ //si intAbonne=1, la maison est abonnée. si intAbonne=2, la maison n'est pas abonnée.
                estAbonne = true;
            } else {estAbonne = false;}
            abonnes.put(adresse, estAbonne);

            positionsMaisons.add(new Point2D(position, MainJavaFX.HEIGHT - 195)); //195 = taille d'une porte
            //System.out.println("maison " + i + " dessinee à x=" + position); //débog, effacer ligne avant de remettre

            xDroit = position + 143;
            int xBoite = xDroit + 200;
            int yBoite = (int)(Math.random() * (ymax - ymin) + ymin); // y aléatoire entre ymin et ymax
            positionsBoitesAuxLettres.add(new Point2D(xBoite, yBoite));
            boitesTouchees.put(new Point2D(xBoite, yBoite), false);

            // generer fenetres pour cette maison
            int nbrFenetres =(int)(Math.random() * 3); // donne 0, 1 ou 2
            List<Point2D> fenetresMaison = new ArrayList<>();

            for (int j = 0; j < nbrFenetres; j++) {
                int xFenetre = xDroit + 300 + (j * 300); // premiere à 300px, deuxieme à 600px
                int yFenetre = 50+130;// 50px du haut, 130px pour compenser pour la hauteur de l'image de la fenêtre
                Point2D posFenetre = new Point2D(xFenetre, yFenetre);
                fenetresMaison.add(posFenetre);
                fenetresCassees.put(posFenetre, false); // initialement une fenêtre n'est pas cassée
            }
            positionsFenetres.add(fenetresMaison);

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

    public List<List<Point2D>> getPositionsFenetres() {
        return positionsFenetres;
    }

    public HashMap<Integer, Boolean> getAbonnes() {
        return abonnes;
    }

    public HashMap<Point2D, Boolean> getBoitesTouchees() {
        return boitesTouchees;
    }

    public HashMap<Point2D, Boolean> getFenetresCassees() {
        return fenetresCassees;
    }
}