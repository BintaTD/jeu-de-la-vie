package projet.affichage.button;

import projet.game.Jeu;
import projet.affichage.canvas.CanvasAffichable;

public class ThreadTraitementCoup extends Thread{

    private Jeu jeu;
    private CanvasAffichable canvas;
    private Boolean etat;

    public ThreadTraitementCoup(Jeu jeu, CanvasAffichable canvas){
        this.jeu= jeu;
        this.canvas = canvas;
        this.etat = false;
        this.setDaemon(true);
    }

    public void setEtat(){
        this.etat = !this.etat;
    }    

    public void run(){
        while (this.etat == true){
            System.out.println("coup");
            this.jeu.coup();
            this.canvas.repaint();
            
            try{
                this.sleep(300);
            }
            catch(InterruptedException e){
                System.out.println("erreur de time");
            }   
        }

    }


}
