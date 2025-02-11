package projet.affichage;

import java.awt.*;
import javax.swing.JFrame;

import projet.game.*;
import projet.rules.Regles;

public class FrameConway extends JFrame{
    
    private static String NAME = "Jeu de la vie";
    private static int MARGE = 30;

    public FrameConway(CanvasConway canvas){
        super(FrameConway.NAME);

        // Dimentionnage de la Frame en fonction du canvas
        this.setSize(canvas.longeurCanvas() + FrameConway.MARGE, canvas.largeurCanvas() + FrameConway.MARGE);

        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(canvas, BorderLayout.CENTER);

        // Pour ajouter les éléments et rendre la frame visible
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
        jeu.getGrille()[5][5].setEtat();
        CanvasConway canvas = new CanvasConway(jeu, Color.WHITE, 20, 10);
        jeu.afficherGrille();
        //CanvasConway canvas = new CanvasConway(jeu);

        FrameConway frame = new FrameConway(canvas);

    }

}
