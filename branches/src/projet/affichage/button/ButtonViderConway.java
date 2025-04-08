package projet.affichage.button;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

import projet.game.*;

/**
 * Class qui définie un boutton vider sur le jeu de Conway.
 * Permet de vider l'entièreté du jeu.
 */
public class ButtonViderConway extends JButton implements ActionListener{

    private Jeu jeu;
    
    /**
     * Constructeur de ButtonViderConway.
     * Créer le bouton.
     * 
     * @param jeu jeu de Conway
     */
    public ButtonViderConway(Jeu jeu){
        super("Vider");

        this.jeu = jeu;
        this.addActionListener(this);
    }

    /**
     * Capte sa propre action et vide le contenue du jeu.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        this.jeu.vider();
    }
}
