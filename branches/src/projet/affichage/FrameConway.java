package projet.affichage;

import java.awt.*;
import javax.swing.JFrame;

import projet.game.*;
import projet.rules.Regles;

public class FrameConway extends JFrame{
    
    private static String NAME = "Jeu de la vie";
    private static int MARGE = 40;

    private CanvasConway canvas;

    public FrameConway(CanvasConway canvas){
        super(FrameConway.NAME);
        this.canvas = canvas;
    }

    public void init(){
        this.setSize(this.canvas.longeurCanvas() + FrameConway.MARGE, this.canvas.largeurCanvas() + FrameConway.MARGE);
        this.add(this.canvas);

        this.pack();
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
