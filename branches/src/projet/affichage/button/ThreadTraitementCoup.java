package projet.affichage.button;

import projet.game.Jeu;


/**
 * Class qui lance des coups du jeu en boucle et regénére son affichage en utilisant un thread.
 */
public class ThreadTraitementCoup extends Thread{

    private Jeu jeu;
    private Boolean etat;

    /**
     * Constructeur de ThreadTraitementCoup.
     * Défini le parametre Daemon de la thread à true.
     * 
     * @param jeu un jeu de la vie 
     * @param canvas l'affichage du jeu 
     */
    public ThreadTraitementCoup(Jeu jeu){
        this.jeu= jeu;
        this.etat = false;
        this.setDaemon(true);
    }

    /**
     * Fonction qui change l'etat de l'attribut état.
     * Si true => false, 
     * si false => true.
     */
    public void setEtat(){
        this.etat = !this.etat;
    }    

    /**
     * Fonction d'exécution du thread qui fait des coups en boucle tant que sont état est true.
     */
    @Override
    public void run(){
        while (this.etat == true){
            System.out.println("coup");
            this.jeu.coup();
            
            try{
                this.sleep(300);
            }
            catch(InterruptedException e){
                System.out.println("erreur de time");
            }   
        }
    }


}
