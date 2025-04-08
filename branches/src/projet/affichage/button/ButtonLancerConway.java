package projet.affichage.button;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Canvas;
import java.awt.Color;

import javax.swing.JButton;

import projet.game.*;

/**
 * Class qui définie un boutton lancer sur le jeu de Conway.
 * Permet de lancer des coups en boucle sur le jeu.
 * Pour arrêter, il suffit de recliquer sur le bouton.
 */
public class ButtonLancerConway extends JButton implements ActionListener{
    
    private Jeu jeu;
    private Boolean etat;
    private ThreadTraitementCoup thread;

    /**
     * Constructeur de ButtonLancerConway.
     * Créer le bouton.
     * Défini sa couleur à vert et son etat à false par défaut.
     * 
     * @param jeu jeu de Conway
     */
    public ButtonLancerConway(Jeu jeu){
        super("Lancer");

        // etat sera là pour savoir si c'est lancé ou non 
        this.etat = false;

        this.jeu = jeu;

        // initialisation de couleur 
        this.setBackground(Color.GREEN);

        this.addActionListener(this);
    }

    /**
     * Modifie la valeur d'etat.
     * Passe de true à false et inversement.
     */
    public void setEtat(){
        this.etat = !this.etat;
    }

    /**
     * Fonction qui s'active lorsque le bouton est cliqué. 
     * Elle a différentes action selon son état, elle change le texte et la couleur de fond puis change d'état.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if (this.etat){
            // le bouton est actif
            this.setBackground(Color.GREEN);
            this.setText("Lancer");
            this.setEtat();
            this.thread.setEtat();
        }
        else{
            // le bouton est inactif
            this.setBackground(Color.RED);
            this.setText("Stop");
            this.setEtat();

            this.thread = new ThreadTraitementCoup(this.jeu);
            this.thread.setEtat();
            this.thread.start();
        }
    }
}
