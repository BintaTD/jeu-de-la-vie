package projet.affichage.frame;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Toolkit;

import projet.game.*;
import projet.rules.Regles;
import projet.affichage.canvas.*;
import projet.affichage.button.*;

/**
 * Class qui défini une frame qui affiche le jeu de Conway.
 */
public class FrameConway extends JFrame{
    
    private static String NAME = "Jeu de la vie";

    /**
     * Constructeur de FrameConway.
     * 
     * @param canvas le canvas du jeu de Conway
     */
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


}
