package ca.qc.bdeb.sim.animation;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Partie {
    Random r = new Random();
    private Personnage personnage;
    private Camera camera;
    private Image background;
    private Image porte;
    private Image boiteAuxLettres;
    private Image fenetre;
    private Maisons maisons;
    private ArrayList<Journaux> journalList;
    private Journaux journaux;
    private double masse;
    private double masseALancer; //initialize ici la masse sera définie dans le constructeur
    private int nbrjournal; //j'ai changé de protected à private par consistence et car l'attribut et pas utilisé hors de la classe
    private double argent = 0;
    private Image boiteVerte, boiteRouge, fenetreBriseeVerte, fenetreBriseeRouge;
    private ArrayList<ParticuleChargee> particules;
    private int niveau = 1;
    private boolean enChargementNiveau = true;
    private double timerChargement = 0;

    Partie() {
        personnage = new Personnage();
        camera = new Camera(personnage);
        maisons = new Maisons();
        maisons.genererMaisons();
        journalList=new ArrayList<>();
        masseALancer = 1.0 + r.nextDouble(); //définir la masse dès le début de la partie
        nbrjournal= 12;//définir le nombre de journaux (12) dès le début de la partie
        initParticules();

        //images
        background = new Image("bidenj.jpg");
        porte = new Image("porte.png");
        boiteAuxLettres = new Image("boite-aux-lettres.png");
        fenetre = new Image("fenetre.png");
        boiteVerte= new Image("boite-aux-lettres-vert.png");
        boiteRouge= new Image("boite-aux-lettres-rouge.png");
        fenetreBriseeVerte= new Image("fenetre-brisee-vert.png");
        fenetreBriseeRouge= new Image("fenetre-brisee-rouge.png");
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
    private boolean qAppuye = false; //vérifie si q est appuyé, nécessaire sinon le nombre de journaux augment tant que tu n'a pas relaché q, mais nous voulons augmenter de 10 que une fois quand tu appuyes

    public void update(double deltaTemps) {
        personnage.update(deltaTemps);
        camera.update(deltaTemps);

        if (enChargementNiveau) {
            timerChargement += deltaTemps;

            if (timerChargement >= 3) {
                enChargementNiveau = false;
                timerChargement = 0;
                nbrjournal += 12;
            }
            return;
        }

        if (Input.isKeyPressed(KeyCode.Q)) {
            if (!qAppuye) {
                int nbrjournalAvant = nbrjournal; //déboggage
                nbrjournal += 10;
                System.out.println("Q appuyé! augmente le nb de journal de: " + (nbrjournal - nbrjournalAvant)); //déboggage
                qAppuye = true; //empeche le nombre de journaux d'augmenter encore plus pendant que q est appuyé
            }
        } else
            qAppuye = false; // q is lâché, tu peut maintenant réappuyer


        if (nbrjournal > 0) {

            //double masseALancer = 1.0 + r.nextDouble(); ceci génère une nouvelle masse à chaque lancer, donc j'efface

            Journaux nbrJournaux = personnage.lancerJournaux(masseALancer, deltaTemps);
//            System.out.println("nbrJournaux: " + nbrJournaux);
//            System.out.println("nbrnbrJournal: " + nbrjournal);

            if (nbrJournaux != null) {
                journalList.add(nbrJournaux);
                nbrjournal--;
            }
        }

        //supression des journaux
        ArrayList<Journaux> journauxASupprimer = new ArrayList<>();

        for (Journaux j : journalList) {
            j.update(deltaTemps);

            // verifier collision avec chaque boite aux lettres
            for (int i = 0; i < maisons.getPositionsBoitesAuxLettres().size(); i++) {
                Point2D posBoite = maisons.getPositionsBoitesAuxLettres().get(i);

                if (j.estEnCollision(posBoite, 81, 76)) {
                    // marquer le journal pour suppression
                    journauxASupprimer.add(j);

                    // - changer l'image de la boite

                    // - ajouter/enlever de l'argent
                    // - etc.

                    break;
                }
            }

            // verifier collision avec chaque fenetre
            for (int i = 0; i < maisons.getPositionsFenetres().size(); i++) {
                List<Point2D> fenetresMaison = maisons.getPositionsFenetres().get(i);

                for (Point2D posFenetre : fenetresMaison) {
                    if (j.estEnCollision(posFenetre, 159, 130)) {
                        // marquer le journal pour suppression
                        journauxASupprimer.add(j);

                        // - changer l'image de la fenetre
                        // - ajouter/enlever de l'argent
                        // - etc.

                        break;
                    }
                }
            }

        // supprimer tous les journaux marques
        for (Journaux x : journauxASupprimer) {
            journalList.remove(x);
        }
    }

        // On met à jour tous les journaux existants
        for (Journaux j : journalList) {
            j.update(deltaTemps);
        }
    }

    public void draw(GraphicsContext context, Camera camera) {

        if (enChargementNiveau) {
            context.setFill(Color.BLACK);
            context.fillRect(0, 0, MainJavaFX.WIDTH, MainJavaFX.HEIGHT);

            context.setFill(Color.LIMEGREEN);
            context.setFont(javafx.scene.text.Font.font(90));
            context.fillText("NIVEAU " + niveau,
                    MainJavaFX.WIDTH / 2 - 150,
                    MainJavaFX.HEIGHT / 2);

            return;
        }

        double bgX = -camera.getPositionCamera().getX();
        double bgY = -camera.getPositionCamera().getY();

        double bgWidth = background.getWidth();
        double bgHeight = background.getHeight();

        int tilesX = (int) Math.ceil(15600 / bgWidth) + 2; //le +2 est pour simplement éviter d'avoir des endroits pas recouverts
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

        for (int i = 0; i < 12; i++) {
            Point2D maisonPos = maisons.getPositionsMaisons().get(i); // va chercher la position de chaque maison
            context.drawImage(porte,
                    maisonPos.getX() - camera.getPositionCamera().getX(),
                    maisonPos.getY() - camera.getPositionCamera().getY());

            Point2D boitePos = maisons.getPositionsBoitesAuxLettres().get(i); // va chercher la position de chaque boite-aux-lettres
            context.drawImage(boiteAuxLettres,
                    boitePos.getX() - camera.getPositionCamera().getX(),
                    boitePos.getY() - camera.getPositionCamera().getY());

            List<Point2D> fenetresMaison = maisons.getPositionsFenetres().get(i);
            for (Point2D fenetrePos : fenetresMaison) {
                context.drawImage(fenetre,
                        fenetrePos.getX() - camera.getPositionCamera().getX(),
                        fenetrePos.getY() - camera.getPositionCamera().getY());
            }

            int adresse = maisons.getAdresses().get(i);
            boolean estAbonne = maisons.getAbonnes().get(adresse);

//            for (Point2D posFenetre : fenetresMaison) {
//                // choisir l'image selon si cassee et si abonne
//                Image imageFenetre = fenetre;
//                if (maisons.getFenetresCassees().get(posFenetre)) {
//                    imageFenetre = estAbonne ? fenetreBriseeRouge : fenetreBriseeVerte;
//                }




        for(Journaux j : journalList ){
            j.draw(context, camera);

        }

        personnage.draw(context, camera);

        for (ParticuleChargee p : particules) {
             p.draw(context, camera);
        }

        //--BARRE DE PROGRÈS
        context.setFill(Color.color(0, 0, 0, 0.1));
        context.fillRect(0, 0, MainJavaFX.WIDTH, 40);

        context.setFill(Color.GRAY);
        context.setFont(new Font(20));

        Image iconeJournal = new Image("icone-journal.png");
        Image iconeDollar = new Image("icone-dollar.png");
        Image iconeMaison = new Image("icone-maison.png");

        String compteurJournaux = "" + nbrjournal;
        String compteurArgent = "" + argent;

        StringBuilder topText = new StringBuilder(); //pour afficher toutes les adresses abonnées
        for (int a : maisons.getAdresses()) {
            if (maisons.getAbonnes().get(a)) { //vérifie si une maison et abonnée
                topText.append(a).append(" "); //si oui, la rajoute sur la liste des maisons en haut
            }
        }

        //rajoute tout les élements en haut
        context.drawImage(iconeJournal, 5, 5);
        context.fillText(compteurJournaux, 55, 26);

        context.drawImage(iconeDollar, 105, 5);
        context.fillText(compteurArgent, 155, 26);

        context.drawImage(iconeMaison, 205, 5);
        context.fillText(topText.toString(), 255, 26);

        }}

    public Camera getCamera() {
        return camera;
    }

}