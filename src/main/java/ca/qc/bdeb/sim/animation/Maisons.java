package ca.qc.bdeb.sim.animation;

public class Maisons {

    protected int adresse;
    protected int position;
    protected int xDroit;
    protected int[] adresses;
    protected int[] positions;
    protected int ymin;
    protected int ymax;

    public Maisons() {
        adresse = (int)(Math.random() * (961 - 99) + 951);//génère l'adresse de la première maison, à laquelle on rajoutera toujours +2 pour les autres.
        position = 1300; // la premiere maison est toujours a x = 1300
        adresses = new int[12]; //15600 (derniere maison ) / 1300 (espacement entre maisons) donne le nombre de maisons par niveau
        positions = new int[12]; //12 maisons occupent chacunes une position
        ymin = 20 * (int)MainJavaFX.HEIGHT / 100; //ymin et ymax : le minimum et maximum des positions possible pour les boites au lettres, en référence à la hauteur de l'écran
        ymax = 70 * (int)MainJavaFX.HEIGHT / 100;
    }

    public void genererMaisons() {
        //placement de la maison initale pour servir de référence
        adresses[0] = adresse;
        positions[0] = position;

        for (int i = 0; i <12; i++){
            adresse = adresses[0] + 2;

        }

    }
}
