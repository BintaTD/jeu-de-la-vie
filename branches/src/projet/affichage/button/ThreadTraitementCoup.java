package projet.affichage.button;

import projet.game.Jeu;
import projet.affichage.canvas.CanvasAffichable;

public class ThreadTraitementCoup extends Thread{

    private Jeu jeu;
    private CanvasAffichable canvas;
    private Boolean etat;

    /**
     * Class qui lance des coups du jeu en boucle et regénére son affichage en utilisant un thread
     * 
     * @param jeu un jeu de la vie 
     * @param canvas l'affichage du jeu 
     */
    public ThreadTraitementCoup(Jeu jeu, CanvasAffichable canvas){
        this.jeu= jeu;
        this.canvas = canvas;
        this.etat = false;
        this.setDaemon(true);
    }

    /**
     * fonction qui change l'etat de l'attribut état
     * si true => false 
     * si false => true
     */
    public void setEtat(){
        this.etat = !this.etat;
    }    

    /**
     * fonction d'exécution du thread qui fait des coups en boucle tant que sont état est true
     */
    @Override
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
