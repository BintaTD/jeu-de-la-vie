package projet.affichage;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Canvas;
import javax.swing.JButton;

import projet.game.*;


public class ButtonLancerConway extends JButton implements ActionListener{
    
    private Conway jeu;
    private CanvasAffichable canvas;
    private Boolean etat;

    public ButtonLancerConway(Conway jeu, CanvasAffichable canvas){
        super("Lancer");

        // etat sera là pour savoir si c'est lancé ou non 
        this.etat = false;

        this.jeu = jeu;
        this.canvas = canvas;

        this.addActionListener(this);
    }

    public void setEtat(){
        this.etat = !this.etat;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        System.out.println("lancer");
    }
}
