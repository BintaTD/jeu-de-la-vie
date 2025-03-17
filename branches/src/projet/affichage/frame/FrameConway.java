package projet.affichage.frame;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Toolkit;

import projet.game.*;
import projet.rules.Regles;
import projet.affichage.canvas.*;


public class FrameConway extends JFrame{
    
    private static String NAME = "Jeu de la vie";

    public FrameConway(CanvasAffichable canvas){
        super(FrameConway.NAME);

        // Dimentionnage de la Frame en fonction du canvas
        this.setMinimumSize(new Dimension(canvas.longeurCanvas(), canvas.largeurCanvas()));

        // Pour que la Frame ne soit pas plus grande que l'écran 
        Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize(); 
        this.setMaximumSize(new Dimension((int) tailleEcran.getWidth(), (int) tailleEcran.getHeight()));

        // Centrage de la frame
        int x = 0;
        x = (int) tailleEcran.getWidth() / 2;
        x = x - canvas.longeurCanvas()/2;
        if (x<0){
            x= 0;
        }
        this.setLocation(x, 0);
        //System.out.println(tailleEcran.getHeight() + " " + tailleEcran.getWidth());


        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());

        // ajout du canvas 
        // /!\ Utilisations de getCanvas pour dire au compilateur que CanvasAffichable est bien un Canvas donc un Component
        cp.add(canvas.getCanvas(), BorderLayout.CENTER);

        // Pour ajouter les éléments et rendre la frame visible
        this.pack();
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /*public static void main(String[] args){
        int[] r1 = {3};
        int[] r2 = {2, 3, 4};
        int[] r3 = {5, 6, 7, 8};
        Conway jeu = new Conway(new Regles(r1, r2, r3), 2, 10, 10);
        jeu.remplirGrille();
        jeu.getGrille()[0][0].setEtat();
        jeu.getGrille()[5][5].setEtat();
        CanvasConway canvas = new CanvasConway(jeu, Color.WHITE, 20, 10);
        ButtonCoupConway b = new ButtonCoupConway(jeu, canvas);
        //CanvasConway canvas = new CanvasConway(jeu);

        FrameConway frame = new FrameConway(canvas, b);

    }*/


}
