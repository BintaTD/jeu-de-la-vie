package projet.affichage.button;

import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import projet.game.Conway;
import projet.game.Jeu;

/**
 * Class qui définie un boutton coup sur le jeu de Conway.
 * Permet de faire un coup sur le jeu.
 */
public class ButtonCoupConway extends JButton implements ActionListener {
    
    private Jeu jeu;

    /**
     * Constructeur de la classe ButtonCoupConway.
     * Créer le bouton.
     * 
     * @param jeu un jeu de Conway
     */
    public ButtonCoupConway(Jeu jeu){
        super("Coup");
        
        this.jeu = jeu;

        this.addActionListener(this);
    }

    /**
     * Capte sa propre action et fait un coup sur le jeu.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        this.jeu.coup();
    }
}
