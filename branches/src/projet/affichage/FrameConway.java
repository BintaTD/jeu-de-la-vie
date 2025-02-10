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


}
