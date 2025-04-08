package projet.affichage.button;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * Class qui définie un boutton fermer.
 * Permet de fermer une frame.
 */
public class ButtonFermerFrame extends JButton implements ActionListener{
    
    private JFrame frameMere;

    /**
     * Constructeur de ButtonFermerFrame.
     * Créer le bouton.
     * 
     * @param frame la frame que le bouton ferme
     */
    public ButtonFermerFrame(JFrame frame){
        super("Fermer");
        this.frameMere = frame;

        this.addActionListener(this);
    }

    /**
     * Capte sa propre action et ferme la frame dont il est le bouton.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        this.frameMere.dispose();
    }
}
