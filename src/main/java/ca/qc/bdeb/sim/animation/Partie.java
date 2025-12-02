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
    private Camelot camelot;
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

    //premier niveau
    private int niveau = 1;
    private boolean finPartie = false;
    private double timerFin = 0;

    // Variables pour éviter répétition des touches
    private boolean dAppuye = false;
    private boolean kAppuye = false;
    private boolean lAppuye = false;
    private boolean fAppuye = false;
    private boolean iAppuye = false;
    private boolean afficherChampElectrique = false;
    private boolean modeDebog = false;
    private boolean enChargementNiveau = true;
    private double timerChargement = 0;

    Partie() {
        camelot = new Camelot();
        camera = new Camera(camelot);
        maisons = new Maisons();
        maisons.genererMaisons();
        journalList = new ArrayList<>();
        masseALancer = 1.0 + r.nextDouble(); //définir la masse dès le début de la partie
        //nbrjournal= 12;//définir le nombre de journaux (12) dès le début de la partie
        initParticules();

        //images
        background = new Image("brique.png");
        porte = new Image("porte.png");
        boiteAuxLettres = new Image("boite-aux-lettres.png");
        fenetre = new Image("fenetre.png");
        boiteVerte = new Image("boite-aux-lettres-vert.png");
        boiteRouge = new Image("boite-aux-lettres-rouge.png");
        fenetreBriseeVerte = new Image("fenetre-brisee-vert.png");
        fenetreBriseeRouge = new Image("fenetre-brisee-rouge.png");
    }

    private Point2D champElectrique(Point2D position) {
        Point2D champTotal = Point2D.ZERO;

        for (ParticuleChargee p : particules) {
            champTotal = champTotal.add(p.champElectrique(position));
        }

        return champTotal;
    }

    private void initParticules() {
        int N = Math.min((niveau - 1) * 30, 400);
        //si niveaux>1==> nos particules apparraissent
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

        if (Input.isKeyPressed(KeyCode.D)) {
            if (!dAppuye) {
                modeDebog = !modeDebog;
                dAppuye = true;
            }
        } else {
            dAppuye = false;
        }

        // mettre journaux à 0
        if (Input.isKeyPressed(KeyCode.K)) {
            if (!kAppuye) {
                nbrjournal = 0;
                kAppuye = true;
            }
        } else {
            kAppuye = false;
        }

        // niveau suivant
        if (Input.isKeyPressed(KeyCode.L)) {
            if (!lAppuye) {

                niveau++; //on augmente de niveaux à chaque fois que l'on appuie sur L
                enChargementNiveau = true;
                timerChargement = 0;
                maisons = new Maisons();
                maisons.genererMaisons();
                initParticules();
                masseALancer = 1.0 + r.nextDouble();
                camelot.position = new Point2D(0, MainJavaFX.HEIGHT - 144);
                camera.setPositionCamera(Point2D.ZERO);
                lAppuye = true;
            }
        } else {
            lAppuye = false;
        }

        if (Input.isKeyPressed(KeyCode.F)) {
            if (!fAppuye) {
                afficherChampElectrique = !afficherChampElectrique;
                fAppuye = true;
            }
        } else {
            fAppuye = false;
        }

        if (Input.isKeyPressed(KeyCode.I)) {
            if (!iAppuye) {
                //supprimer toutes les particules existantes
                particules.clear();

                //créer deux lignes de particules
                for (double x = 0; x < 15600; x += 50) {
                    particules.add(new ParticuleChargee(new Point2D(x, 10)));
                }

                for (double x = 0; x < 15600; x += 50) {
                    particules.add(new ParticuleChargee(new Point2D(x, MainJavaFX.HEIGHT - 10)));
                }

                iAppuye = true;
            }
        } else {
            iAppuye = false;
        }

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
                qAppuye = true; //empecher le nombre de journaux d'augmenter encore plus pendant que q est appuyé
            }
        } else
            qAppuye = false; // q est lâché, tu peux maintenant réappuyer


        if (nbrjournal > 0) {
            //double masseALancer = 1.0 + r.nextDouble(); ceci génère une nouvelle masse à chaque lancer, donc j'efface

            Journaux nbrJournaux = camelot.lancerJournaux(masseALancer, deltaTemps);

            if (nbrJournaux != null) {
                journalList.add(nbrJournaux);
                nbrjournal--;
            }
        }

        //supression des journaux
        ArrayList<Journaux> journauxASupprimer = new ArrayList<>();

        for (Journaux j : journalList) {
            // appliquer le champ électrique si niveau >= 2
            if (niveau >= 2) {
                Point2D champ = champElectrique(j.getCentre());
                j.appliquerChampElectrique(champ, masseALancer);
            }

            j.update(deltaTemps);

            // supprimer si hors écran et ne reviendra pas
            Point2D posEcran = camera.coordoEcran(j.position);
            boolean horsEcran = posEcran.getX() < -100 ||
                    posEcran.getX() > MainJavaFX.WIDTH + 100 ||
                    posEcran.getY() > MainJavaFX.HEIGHT + 100;

            if (horsEcran && j.velocite.getY() > 0) { // tombe et ne remontera pas
                journauxASupprimer.add(j);
                continue;
            }

            // vérifier collision avec chaque boîte aux lettres
            for (int i = 0; i < maisons.getPositionsBoitesAuxLettres().size(); i++) {
                Point2D posBoite = maisons.getPositionsBoitesAuxLettres().get(i);

                if (j.estEnCollision(posBoite, 81, 76)) {
                    journauxASupprimer.add(j);

                    // si la boîte n'a pas déjà été touchée
                    if (!maisons.getBoitesTouchees().get(posBoite)) {
                        maisons.getBoitesTouchees().put(posBoite, true);

                        // trouver l'adresse de cette maison
                        int adresse = maisons.getAdresses().get(i);
                        boolean estAbonne = maisons.getAbonnes().get(adresse);

                        if (estAbonne) {
                            argent += 1; // maison abonnée = +1$
                        }
                        // sinon 0$ (maison non abonnée)
                    }
                    break;
                }
            }

            // vérifier collision avec chaque fenêtre
            for (int i = 0; i < maisons.getPositionsFenetres().size(); i++) {
                List<Point2D> fenetresMaison = maisons.getPositionsFenetres().get(i);

                for (Point2D posFenetre : fenetresMaison) {
                    if (j.estEnCollision(posFenetre, 159, 130)) {
                        journauxASupprimer.add(j);

                        // si fenêtre pas déjà cassée
                        if (!maisons.getFenetresCassees().get(posFenetre)) {
                            maisons.getFenetresCassees().put(posFenetre, true);

                            // trouver l'adresse de cette maison
                            int adresse = maisons.getAdresses().get(i);
                            boolean estAbonne = maisons.getAbonnes().get(adresse);

                            if (estAbonne) {
                                argent -= 2; // Maison abonnée = -2$
                            } else {
                                argent += 2; // Maison non abonnée = +2$
                            }
                        }
                        break;
                    }
                }
            }
        }

        // supprimer tous les journaux marqués
        for (Journaux x : journauxASupprimer) {
            journalList.remove(x);
        }

        // vérifier fin de niveau
        if (camelot.position.getX() > 15600 + 1.5 * MainJavaFX.WIDTH) {
            niveau++;
            enChargementNiveau = true;
            timerChargement = 0;
            maisons = new Maisons();
            maisons.genererMaisons();
            initParticules();
            masseALancer = 1.0 + r.nextDouble(); // Nouvelle masse pour nouveau niveau
            camelot.position = new Point2D(0, MainJavaFX.HEIGHT - 144);
            camera.setPositionCamera(Point2D.ZERO);
        }

        // vérifier fin de partie
        if (nbrjournal == 0 && journalList.isEmpty()) {
            if (!finPartie) {
                finPartie = true;
                timerFin = 0;
            }
        }

        // si en fin de partie, attendre 3s puis redémarrer
        if (finPartie) {
            timerFin += deltaTemps;
            if (timerFin >= 3) {
                // Redémarrer le jeu
                finPartie = false;
                niveau = 1;
                argent = 0;
                enChargementNiveau = true;
                timerChargement = 0;
                maisons = new Maisons();
                maisons.genererMaisons();
                initParticules();
                masseALancer = 1.0 + r.nextDouble();
                journalList.clear();
                camelot.position = new Point2D(0, MainJavaFX.HEIGHT - 144);
                camera.setPositionCamera(Point2D.ZERO);
            }
            return;
        }
        camelot.update(deltaTemps);
        camera.update(deltaTemps);
    }



    public void draw(GraphicsContext context, Camera camera) {
        //écran de fin
        if (finPartie) {
            context.setFill(Color.BLACK);
            context.fillRect(0, 0, MainJavaFX.WIDTH, MainJavaFX.HEIGHT);

            context.setFill(Color.RED);
            context.setFont(javafx.scene.text.Font.font(60));
            context.fillText("RUPTURE DE STOCK", MainJavaFX.WIDTH / 2 - 250, MainJavaFX.HEIGHT / 2 - 30);

            context.setFill(Color.LIMEGREEN);
            context.setFont(javafx.scene.text.Font.font(40));
            context.fillText("Argent récolté: $" + argent, MainJavaFX.WIDTH / 2 - 150, MainJavaFX.HEIGHT / 2 + 30);
            return;
        }

        //écran de début/chargement niveau
        if (enChargementNiveau) {
            context.setFill(Color.BLACK);
            context.fillRect(0, 0, MainJavaFX.WIDTH, MainJavaFX.HEIGHT);

            context.setFill(Color.LIMEGREEN);
            context.setFont(javafx.scene.text.Font.font(90));
            context.fillText("NIVEAU " + niveau, MainJavaFX.WIDTH / 2 - 150, MainJavaFX.HEIGHT / 2);
            return;
        }

        //arrière-plan
        context.setFill(Color.DARKRED); //on met un fond solide car brique.png a un fond transparent
        context.fillRect(0, 0, MainJavaFX.WIDTH, MainJavaFX.HEIGHT);

        double bgX = -camera.getPositionCamera().getX();
        double bgY = -camera.getPositionCamera().getY();

        double bgWidth = background.getWidth();
        double bgHeight = background.getHeight();

        int tilesX = (int) Math.ceil(15600 / bgWidth) + 2; //le +2 est pour simplement éviter d'avoir des endroits pas recouverts
        int tilesY = (int) Math.ceil(MainJavaFX.HEIGHT / bgHeight) + 2;

        double startX = (bgX % bgWidth) - bgWidth;
        double startY = (bgY % bgHeight) - bgHeight;

        // boucle à travers toutes les tuiles nécessaires pour couvrir l'écran
        for (int x = 0; x < tilesX; x++) {
            // dessine chaque tuile de l'image de fond à sa position calculée
            for (int y = 0; y < tilesY; y++) {
                context.drawImage(background,
                        startX + x * bgWidth,
                        startY + y * bgHeight);
            }
        }

        for (int i = 0; i < 12; i++) {
            int adresse = maisons.getAdresses().get(i);
            boolean estAbonne = maisons.getAbonnes().get(adresse);

            // dessine les portes
            Point2D maisonPos = maisons.getPositionsMaisons().get(i); // va chercher la position de chaque maison
            context.drawImage(porte,
                    maisonPos.getX() - camera.getPositionCamera().getX(),
                    maisonPos.getY() - camera.getPositionCamera().getY());

            //dessine les adresses
            int adresseAfficher = maisons.getAdresses().get(i);
            context.setFill(Color.YELLOW);
            context.setFont(new Font(50));
            context.fillText(String.valueOf(adresseAfficher),
                    (maisonPos.getX() - camera.getPositionCamera().getX()) + 33, //33 et 70 sont des valeurs arbitraires, c'est simplement pour essayer d'avoir les numéros à une belle place
                    maisonPos.getY() - camera.getPositionCamera().getY() + 70);

            // dessine les boîtes aux lettres (vert si touché et abonnée, rouge si touchée et non abonnée)
            Point2D boitePos = maisons.getPositionsBoitesAuxLettres().get(i);
            Image imageBoite = boiteAuxLettres;
            if (maisons.getBoitesTouchees().get(boitePos)) {
                if (estAbonne) {
                    imageBoite = boiteVerte;
                } else {
                    imageBoite = boiteRouge;
                }
            }
            context.drawImage(imageBoite,
                    boitePos.getX() - camera.getPositionCamera().getX(),
                    boitePos.getY() - camera.getPositionCamera().getY());

            // dessine les fenêtres
            List<Point2D> fenetresMaison = maisons.getPositionsFenetres().get(i);
            for (Point2D fenetrePos : fenetresMaison) {
                Image imageFenetre = fenetre;
                if (maisons.getFenetresCassees().get(fenetrePos)) {
                    if (estAbonne) {
                        imageFenetre = fenetreBriseeRouge;
                    } else {
                        imageFenetre = fenetreBriseeVerte;
                    }
                }
                context.drawImage(imageFenetre,
                        fenetrePos.getX() - camera.getPositionCamera().getX(),
                        fenetrePos.getY() - camera.getPositionCamera().getY());
            }
        }

        for (Journaux j : journalList) {
            //on parcours le ArrayList pour afficher les journaux
            j.draw(context, camera);

        }

        //dessiner le camelot
        camelot.draw(context, camera);

        //dessiner les particules
        for (ParticuleChargee p : particules) {
            p.draw(context, camera);
        }

        //--BARRE DE PROGRÈS
        context.setFill(Color.color(0, 0, 0, 0.3));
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

        //rajoute tous les élements en haut
        context.drawImage(iconeJournal, 5, 5);
        context.fillText(compteurJournaux, 55, 26);

        context.drawImage(iconeDollar, 105, 5);
        context.fillText(compteurArgent, 155, 26);

        context.drawImage(iconeMaison, 205, 5);
        context.fillText(topText.toString(), 255, 26);

        //--deboggage
        if (afficherChampElectrique) {
            double LARGEUR_NIVEAU = 15600;

            for (double x = 0; x < LARGEUR_NIVEAU; x += 50) {
                for (double y = 0; y < MainJavaFX.HEIGHT; y += 50) {
                    Point2D positionMonde = new Point2D(x, y);
                    Point2D positionEcran = camera.coordoEcran(positionMonde);

                    if (positionEcran.getX() >= -50 && positionEcran.getX() <= MainJavaFX.WIDTH + 50 &&
                            positionEcran.getY() >= -50 && positionEcran.getY() <= MainJavaFX.HEIGHT + 50) {

                        Point2D force = champElectrique(positionMonde);
                        UtilitairesDessins.dessinerVecteurForce(
                                positionEcran,
                                force,
                                context
                        );
                    }
                }
            }
        }
        // rectangles jaunes du mode débog
        if (modeDebog) {
            context.setStroke(Color.YELLOW);
            context.setLineWidth(2);

            // ligne verticale à 20% de l'écran
            context.strokeLine(MainJavaFX.WIDTH * 0.2, 0,
                    MainJavaFX.WIDTH * 0.2, MainJavaFX.HEIGHT);

            // rectangles pour boîtes
            for (Point2D posBoite : maisons.getPositionsBoitesAuxLettres()) {
                var coordo = camera.coordoEcran(posBoite);
                context.strokeRect(coordo.getX(), coordo.getY(), 81, 76);
            }

            // rectangles pour fenêtres
            for (List<Point2D> fenetresMaison : maisons.getPositionsFenetres()) {
                for (Point2D posFenetre : fenetresMaison) {
                    var coordo = camera.coordoEcran(posFenetre);
                    context.strokeRect(coordo.getX(), coordo.getY(), 159, 130);
                }
            }

            // rectangles pour journaux
            for (Journaux j : journalList) {
                var coordo = camera.coordoEcran(j.position);
                context.strokeRect(coordo.getX(), coordo.getY(), 52, 31);
            }
        }
    }

    public Camera getCamera() {
        return camera;
    }

}