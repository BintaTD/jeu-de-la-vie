package projet.affichage;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

import projet.game.*;
import projet.rules.Regles;

public class FrameInter extends JFrame{
    
    private static String NAME = "Jeu de la vie";
    private static int MARGE = 30;

    public FrameInter(CanvasInter canvas, ButtonLigne ligne,ButtonCol colonne){
        super(FrameInter.NAME);

        // Dimentionnage de la Frame en fonction du canvas
        this.setSize(new Dimension(canvas.longeurCanvas() + FrameInter.MARGE, canvas.largeurCanvas() + FrameInter.MARGE));


        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());

        // ajout du canvas 
        cp.add(canvas, BorderLayout.CENTER);

        //Pour gérer le reste de l'interface
        JPanel block = new JPanel();
        block.setLayout(new BorderLayout());

        block.add(colonne, BorderLayout.SOUTH);
        block.add(ligne, BorderLayout.WEST);
        this.add(block, BorderLayout.EAST);

        // Pour ajouter les éléments et rendre la frame visible
        this.pack();
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args){
        /*int[] r1 = {3};
        int[] r2 = {2, 3, 4};
        int[] r3 = {5, 6, 7, 8};
        Conway jeu = new Conway(new Regles(r1, r2, r3), 2, 10, 10);
        jeu.remplirGrille();
        jeu.getGrille()[0][0].setEtat();
        jeu.getGrille()[5][5].setEtat();*/
        CanvasInter canvas = new CanvasInter(Color.WHITE, 20, 10);
        ButtonCol b = new ButtonCol(canvas);
        ButtonLigne l = new ButtonLigne(canvas);
        //CanvasConway canvas = new CanvasConway(jeu);

        FrameInter frame = new FrameInter(canvas,l,b);
        

    }

}
