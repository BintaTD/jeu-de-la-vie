package projet.affichage.frame;

import javax.swing.JFrame;

import projet.game.*;

public class FrameInfosConway extends JFrame {

    private Jeu jeu;

    public FrameInfosConway(Jeu jeu){
        super("Infos Conway");

        this.jeu = jeu;
    }

}
