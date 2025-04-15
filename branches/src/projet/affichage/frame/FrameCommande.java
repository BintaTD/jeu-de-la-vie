package projet.affichage.frame;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.*;
import projet.affichage.canvas.CanvasConway;
import projet.affichage.button.*;

/**
 * Class qui définie une frame avec tout les boutons qui peuvent avoir une actions sur le jeu de Conway.
 */
public class FrameCommande extends JFrame implements ActionListener{

    private JButton buttonInfo;
    private JButton buttonAjout;
    private Jeu jeu;
    private CanvasConway canvas;
    /**
     * Constructeur de FrameCommande. 
     * Créé et positionne les boutons puis les rend visisble pour l'utilisateur.
     * 
     * @param jeu jeu de Conway
     */
    public FrameCommande(Jeu jeu,CanvasConway canvas){
        super("Commandes du jeu de la vie");
        this.jeu = jeu;
        this.canvas=canvas;
        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(3, 1));

        //Pour afficher tout les boutons en haut 
        JPanel containerToutBouton = new JPanel();
        containerToutBouton.setLayout(new GridLayout(1, 4));
        cp.add(containerToutBouton);

        /////////// Ajout des boutons dans le première partie /////////////////

        // Ajout du bouton coup à la Frame
        containerToutBouton.add(new ButtonCoupConway(jeu));

        // Ajout du bouton de lancement de la boucle 
        containerToutBouton.add(new ButtonLancerConway(jeu));

        //Ajout du button pour vider le jeu 
        containerToutBouton.add(new ButtonViderConway(jeu));
        //////////////////////////////////


        //Création du bouton ajout
        this.buttonAjout = new JButton("Ajout");
        this.buttonAjout.addActionListener(this);

        containerToutBouton.add(this.buttonAjout);

        //Création du bouton infos 
        this.buttonInfo = new JButton("Infos");
        this.buttonInfo.addActionListener(this);

        cp.add(this.buttonInfo);

        //Pour la gestion de la fermeture de la Frame
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Ajout du bouton fermer 
        cp.add(new ButtonFermerFrame(this));

        // Pour faire en sorte de ne pas pouvoir mettre la fenetre en grand
        this.setResizable(false);

        this.pack();
        this.setVisible(true);

    }

    /**
     * Capte sa propre action pour aplliquer l'action demandée.
     * Lance soit une frame d'informations soit une frame d'ajout.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == this.buttonInfo){
            new FrameInfosConway(this.jeu);
        }
        else if (e.getSource() == this.buttonAjout){
            new FrameAjout(this.jeu,this.canvas);
        }
    }

    /**
     * Rédéfini la méthode dispose de JFrame
     * Ferme l'application en plus de fermer la Frame
     */
    @Override
    public void dispose(){
        super.dispose();
        System.exit(0);
    }

}
