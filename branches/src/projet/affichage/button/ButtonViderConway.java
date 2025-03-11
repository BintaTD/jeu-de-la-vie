package projet.affichage.button;

import java.awt.event.ActionListener;
import javax.swing.JButton;

import projet.game.*;

public class ButtonViderConway extends JButton implements ActionListener{

    private Jeu jeu;
    
    public ButtonViderConway(Jeu jeu){
        super("Vider");

        this.jeu = jeu;
        this.addActionListener(this);
    }
}
