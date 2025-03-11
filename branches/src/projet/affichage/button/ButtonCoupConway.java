package projet.affichage.button;

import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.Conway;
import projet.game.Jeu;

public class ButtonCoupConway extends JButton implements ActionListener {
    
    private Jeu jeu;

    public ButtonCoupConway(Jeu jeu){
        super("Coup");
        
        this.jeu = jeu;

        this.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        this.jeu.coup();
    }
}
