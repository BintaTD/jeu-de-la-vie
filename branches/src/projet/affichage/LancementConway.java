package projet.affichage;

import java.awt.*;

import projet.game.*;
import projet.rules.*;
import projet.affichage.canvas.*;
import projet.affichage.frame.*;

/**
 * Class qui définie une frame qui gére le lancement de l'interface graphique d'un jeu de la vie.
 */
public class LancementConway {
    
    /**
     * Constructeur de LancementConway.
     * Une version du jeu est requise pour savoir si le jeu est sous forme de grille ou sous forme d'arbre.
     * 
     * @param jeu un jeu de la vie
     * @param version une version du jeu
     * @requires version == 1 ou version == 2
     */
    public LancementConway(Jeu jeu, int version, boolean visibiliteLigne){
        // Création du canvas avec tests de la version
        // version = 1 => avec une grille 
        // version = 2 => avec un arbre
        CanvasAffichable canvas = null;
        if(version == 1){
            canvas = new CanvasConway(jeu, visibiliteLigne);
        }
        else{
            System.out.println("Numéro de version inconu, impossible de faire l'affichage. Version reçue : " + String.valueOf(version));
            System.exit(1);
        }

        // Création de la Frame
        new FrameConway(canvas);

        // Création de la Frame de commande 
        new FrameCommande(jeu);

    }

    public static void main(String[] args){
        Conway jeu = new Conway(new Regles(), 0, 8, 8);
        jeu.naissance(0, 0);
        jeu.naissance(5, 5);
        jeu.naissance(5, 6);
        jeu.naissance(5, 4);
        
        new LancementConway(jeu, 1, false);
    }

}
