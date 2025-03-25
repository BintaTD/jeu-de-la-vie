package projet.affichage.button;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class ButtonFermerFrame extends JButton implements ActionListener{
    
    private JFrame frameMere;

    public ButtonFermerFrame(JFrame frame){
        super("Fermer");
        this.frameMere = frame;

        this.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        this.frameMere.dispose();
    }
}
