package projet.affichage;

import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.Conway;

public class ButtonLigne extends JButton implements ActionListener {
    
    //private Conway jeu;
    private CanvasInter canvas;

    public ButtonLigne(CanvasInter canvas){
        super("NbLigne");
        
        //this.jeu = jeu;
        this.canvas = canvas;

        this.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        //this.jeu.Coup();
        this.canvas.repaint();
    }
}