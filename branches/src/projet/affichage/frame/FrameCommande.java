package projet.affichage.frame;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import affichage.button.ButtonCoupConway;
import affichage.button.ButtonLancerConway;
import game.Jeu;

import java.awt.*;

import projet.game.*;
import projet.affichage.canvas.*;
import projet.affichage.button.*;

public class FrameCommande extends JFrame {

    private JButton buttonInfo;
    
    public FrameCommande(Jeu jeu){
        super("Commandes du jeu de la vie");

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(2, 1));

        //Pour afficher tout les boutons en haut 
        JPanel containerToutBouton = new JPanel();
        containerToutBouton.setLayout(new GridLayout(1, 2));
        cp.add(containerToutBouton);

        // Ajout du bouton coup à la Frame
        containerToutBouton.add(new ButtonCoupConway(jeu));

        // Ajout du bouton de lancement de la boucle 
        containerToutBouton.add(new ButtonLancerConway(jeu));

        //Création du bouton infos 
        this.buttonInfo = new JButton("Infos");

        //Pour la gestion de la fermeture de la Frame
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pour faire en sorte de ne pas pouvoir mettre la fenetre en grand
        this.setResizable(false);

        this.pack();
        this.setVisible(true);

    }


}
