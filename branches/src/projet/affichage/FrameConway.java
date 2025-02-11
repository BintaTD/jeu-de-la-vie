package projet.affichage;

import java.awt.*;
import javax.swing.JFrame;

import projet.game.*;
import projet.rules.Regles;

public class FrameConway extends JFrame{
    
    private static String NAME = "Jeu de la vie";
    private static int MARGE = 30;

    private CanvasConway canvas;

    public FrameConway(CanvasConway canvas){
        super(FrameConway.NAME);
        this.canvas = canvas;

        this.setSize(this.canvas.longeurCanvas() + FrameConway.MARGE, this.canvas.largeurCanvas() + FrameConway.MARGE);
        this.add(this.canvas);

        this.pack();
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args){
        int[] r1 = {1};
        int[] r2 = {2, 3, 4};
        int[] r3 = {5, 6, 7, 8};
        Conway jeu = new Conway(new Regles(r1, r2, r3), 2, 10, 10);
        jeu.remplirGrille();
        jeu.getGrille()[0][0].setEtat();
        //CanvasConway canvas = new CanvasConway(jeu, Color.BLACK, 20, 50);
        CanvasConway canvas = new CanvasConway(jeu);

        FrameConway frame = new FrameConway(canvas);

    }

}
