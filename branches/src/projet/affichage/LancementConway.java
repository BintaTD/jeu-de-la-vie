package projet.affichage;

import java.awt.*;
import java.io.IOException;

import projet.game.*;

public class LancementConway {
    
    public LancementConway(Conway jeu, int version){
        // Création du canvas avec tests de la version
        // version = 1 => avec une grille 
        // version = 2 => avec un arbre
        Canvas canvas = null;
        if(version == 1){
            canvas = new CanvasConway(jeu);
        }
        else{
            System.out.println("Numéro de version inconu, impossible de faire l'affichage. Version reçue : " + String.valueOf(version));
            System.exit(1);
        }

        // Création de la Frame
        new FrameConway(canvas);

    }

}
