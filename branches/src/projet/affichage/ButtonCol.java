package projet.affichage;

import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.Conway;

public class ButtonCol extends JButton implements ActionListener {
    
    
    private CanvasInter canvas;

    public ButtonCol(CanvasInter canvas){
        super("NbColonne");
        
        
        this.canvas = canvas;

        this.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        //this.jeu.Coup();
        this.canvas.repaint();
    }
}