package projet.affichage.button;

import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.Conway;
import projet.game.Jeu;
import projet.affichage.canvas.*;

public class ButtonCoupConway extends JButton implements ActionListener {
    
    private Jeu jeu;
    private CanvasAffichable canvas;

    public ButtonCoupConway(Jeu jeu, CanvasAffichable canvas){
        super("Coup");
        
        this.jeu = jeu;
        this.canvas = canvas;

        this.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        this.jeu.coup();
        this.canvas.repaint();
    }
}
