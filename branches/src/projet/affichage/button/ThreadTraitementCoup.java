package projet.affichage.button;

import projet.game.Jeu;
import projet.affichage.canvas.CanvasAffichable;

public class ThreadTraitementCoup extends Thread{

    private Jeu jeu;
    private CanvasAffichable canvas;

    public ThreadTraitementCoup(Jeu jeu, CanvasAffichable canvas){
        this.jeu= jeu;
        this.canvas = canvas;
    }
    
}
