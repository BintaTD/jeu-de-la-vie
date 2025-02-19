package projet.affichage;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Toolkit;

import projet.game.*;
import projet.rules.Regles;

public class FrameConway extends JFrame{
    
    private static String NAME = "Jeu de la vie";

    private int longueur;
    private int largeur;

    public FrameConway(CanvasAffichable canvas){
        super(FrameConway.NAME);

        this.longueur = 400;
        this.largeur = 200;

        if (canvas.longeurCanvas() > this.longueur){
            this.longueur = canvas.longeurCanvas();
        }
        if(canvas.largeurCanvas() > this.largeur){
            this.largeur = canvas.largeurCanvas();
        }

        // Dimentionnage de la Frame en fonction du canvas
        this.setMinimumSize(new Dimension(this.longueur, this.largeur));

        // Pour que la Frame ne soit pas plus grande que l'écran 
        Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize(); 
        this.setMaximumSize(new Dimension((int) tailleEcran.getHeight(), (int) tailleEcran.getWidth()));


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

}
