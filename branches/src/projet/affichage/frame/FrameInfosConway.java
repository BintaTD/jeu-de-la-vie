package projet.affichage.frame;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ContainerAdapter;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import projet.affichage.button.ButtonFermerFrame;
import projet.game.*;
import projet.util.EcouteurModele;

/**
 * Class qui défini une frame qui affiche des insformations sur le jeu de Conway.
 */
public class FrameInfosConway extends JFrame implements EcouteurModele{

    private Jeu jeu;

    private JLabel texteNBVivant;

    /**
     * Constructeur de FrameInfosConway.
     * 
     * @param jeu jeu de Conway
     */
    public FrameInfosConway(Jeu jeu){
        super("Infos Conway");

        this.jeu = jeu;
        this.texteNBVivant = new JLabel();

        // abonnement au jeu 
        this.jeu.ajoutEcouteur(this);

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(2,1));

        JPanel contenairNnVivant = new JPanel();
        contenairNnVivant.setLayout(new BorderLayout());
        cp.add(contenairNnVivant);
        cp.add(new ButtonFermerFrame(this));

        // add le jLabel et faire un setLayout
        contenairNnVivant.add(new JLabel("Nombre d'éléments vivant : "), BorderLayout.CENTER);
        contenairNnVivant.add(this.texteNBVivant, BorderLayout.EAST);

        // mise à jour du texte à la création
        this.miseAJourTexte();

        // Pour faire en sorte de ne pas pouvoir mettre la fenetre en grand
        this.setResizable(false);

        this.pack();
        this.setVisible(true);
    }

    /**
     * Met à jour le texte selon les informations du jeu.
     */
    public void miseAJourTexte(){
        this.texteNBVivant.setText(Integer.toString(this.jeu.getNbVivant()));
    }

    /**
     * Remise à jour toutes les informations à jour suite au changement du jeu.
     * 
     * @param source la source de la mise à jour
     */
    @Override
    public void modeleMisAJour(Object source){
        this.miseAJourTexte();
    }

}
