package projet.affichage;

import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.Conway;

public class ButtonCoupConway extends JButton implements ActionListener {
    
    private Conway jeu;
    private CanvasAffichable canvas;

    public ButtonCoupConway(Conway jeu, CanvasAffichable canvas){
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
