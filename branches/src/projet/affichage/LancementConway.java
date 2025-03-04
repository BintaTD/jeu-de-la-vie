package projet.affichage;

import java.awt.*;

import projet.game.*;
import projet.rules.*;
import projet.affichage.canvas.*;
import projet.affichage.frame.*;

public class LancementConway {
    
    /**
     * Class qui gére le lancement de l'interface graphique d'un jeu de la vie 
     * une version du jeu est requise pour savoir si le jeu est sous forme de grille ou sous forme d'arbre
     * 
     * @param jeu un jeu de la vie
     * @param version une version du jeu
     */
    public LancementConway(Jeu jeu, int version){
        // Création du canvas avec tests de la version
        // version = 1 => avec une grille 
        // version = 2 => avec un arbre
        CanvasAffichable canvas = null;
        if(version == 1){
            canvas = new CanvasConway(jeu);
        }
        else{
            System.out.println("Numéro de version inconu, impossible de faire l'affichage. Version reçue : " + String.valueOf(version));
            System.exit(1);
        }

        // Création de la Frame
        new FrameConway(canvas);

        // Création de la Frame de commande 
        new FrameCommande(jeu, canvas);

    }

    public static void main(String[] args){
        Conway jeu = new Conway(new Regles(), 2, 50, 50);
        jeu.remplirGrille();
        jeu.viderGrille();
        jeu.getGrille()[0][0].setEtat();
        jeu.getGrille()[5][5].setEtat();
        jeu.getGrille()[5][6].setEtat();
        jeu.getGrille()[5][4].setEtat();
        
        new LancementConway(jeu, 1);
    }

}
