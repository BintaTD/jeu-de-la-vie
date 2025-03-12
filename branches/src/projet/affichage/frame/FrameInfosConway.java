package projet.affichage.frame;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JLabel;

import projet.game.*;
import projet.util.EcouteurModele;

public class FrameInfosConway extends JFrame implements EcouteurModele{

    private Jeu jeu;

    private JLabel texteNBVivant;

    public FrameInfosConway(Jeu jeu){
        super("Infos Conway");

        this.jeu = jeu;
        this.texteNBVivant = new JLabel();

        // abonnement au jeu 
        this.jeu.ajoutEcouteur(this);

        // add le jLabel et faire un setLayout

        // mise à jour du texte à la création
        this.miseAJourTexte();

        //Dimension par défaut 
        this.setPreferredSize(new Dimension(100, 20));
        this.setMinimumSize(new Dimension(100, 20));

        // Pour faire en sorte de ne pas pouvoir mettre la fenetre en grand
        this.setResizable(false);

        this.pack();
        this.setVisible(true);
    }

    public void miseAJourTexte(){
        this.texteNBVivant.setText("Nombre d'éléments vivant : " + this.jeu.getNbVivant());
    }

    /**
     * Remise à jour toutes les informations à jour suite au changement du jeu
     * 
     * @param source la source de la mise à jour
     */
    @Override
    public void modeleMisAJour(Object source){
        this.miseAJourTexte();
    }


}
