package projet.affichage.frame;

import javax.swing.JFrame;
import java.awt.*;

import projet.game.*;
import projet.affichage.canvas.*;
import projet.affichage.button.*;

public class FrameCommande extends JFrame {
    
    public FrameCommande(Jeu jeu, CanvasAffichable canvas){
        super("Commandes du jeu de la vie");

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(1, 2));

        // Ajout du bouton coup à la Frame
        cp.add(new ButtonCoupConway(jeu, canvas));

        // Ajout du bouton de lancement de la boucle 
        cp.add(new ButtonLancerConway(jeu, canvas));

        //Pour la gestion de la fermeture de la Frame
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pour faire en sorte de ne pas pouvoir mettre la fenetre en grand
        this.setResizable(false);

        this.pack();
        this.setVisible(true);

    }


}
