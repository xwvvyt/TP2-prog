package ca.qc.bdeb.sim.animation;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Partie {
//    private Flocon[] flocons = new Flocon[1000];
    private Personnage personnage;
    private Camera camera;
    Partie() { // On crée les objets pour une partie
        personnage = new Personnage();
// Créer 1000 flocons au hasard
    }
    public void update(double deltaTemps) {
        personnage.update(deltaTemps);
//        for(var flocon : flocons)
//            flocon.update(deltaTemps);

// Tester les collisions
// Autres : vérifie si on a gagné/perdu, ...
    }
    public void draw(GraphicsContext context, Camera camera) {
// Dessiner les objets
        personnage.draw(context, camera);
    }
}
