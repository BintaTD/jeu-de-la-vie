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

    public FrameConway(CanvasConway canvas, ButtonCoupConway bouton){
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
        Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize(); 
        this.setMaximumSize(new Dimension((int) tailleEcran.getHeight(), (int) tailleEcran.getWidth()));


        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());

        // ajout du canvas 
        cp.add(canvas, BorderLayout.CENTER);

        //Pour gérer le reste de l'interface
        JPanel block = new JPanel();
        block.setLayout(new BorderLayout());
        block.setSize(new Dimension(100, this.largeur));
        block.setBackground(Color.RED);

        bouton.setPreferredSize(new Dimension(80, 20)); // ne sert à rien

        block.add(bouton, BorderLayout.SOUTH);
        this.add(block, BorderLayout.EAST);

        // Pour ajouter les éléments et rendre la frame visible
        this.pack();
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args){
        Conway jeu = new Conway(new Regles(), 2, 20, 10);
        jeu.remplirGrille();
        jeu.getGrille()[0][0].setEtat();
        jeu.getGrille()[5][5].setEtat();
        CanvasConway canvas = new CanvasConway(jeu, Color.WHITE, 20, 10);
        ButtonCoupConway b = new ButtonCoupConway(jeu, canvas);
        //CanvasConway canvas = new CanvasConway(jeu);

        FrameConway frame = new FrameConway(canvas, b);

        JFrame f = new JFrame("Commandes");
        ButtonCoupConway b2 = new ButtonCoupConway(jeu, canvas);
        f.add(b2);
        f.pack();
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
