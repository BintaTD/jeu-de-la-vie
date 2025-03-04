package projet.affichage.button;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Canvas;
import java.awt.Color;

import javax.swing.JButton;

import projet.game.*;
import projet.affichage.canvas.*;;

public class ButtonLancerConway extends JButton implements ActionListener{
    
    private Jeu jeu;
    private CanvasAffichable canvas;
    private Boolean etat;
    private ThreadTraitementCoup thread;

    public ButtonLancerConway(Jeu jeu, CanvasAffichable canvas){
        super("Lancer");

        // etat sera là pour savoir si c'est lancé ou non 
        this.etat = false;

        this.jeu = jeu;
        this.canvas = canvas;

        // initialisation de couleur 
        this.setBackground(Color.GREEN);

        this.addActionListener(this);
    }

    public void setEtat(){
        this.etat = !this.etat;
    }

    /**
     * Fonction qui s'active lorsque le bouton est cliqué
     * Elle a différentes action selon son état, elle change le texte et la couleur de fond puis change d'état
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
            this.setText("Arrêter");
            this.setEtat();


            System.out.println("lancé");
            this.thread = new ThreadTraitementCoup(this.jeu, this.canvas);
            this.thread.setEtat();
            this.thread.start();
        }
    }
}
