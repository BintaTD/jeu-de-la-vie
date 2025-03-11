package projet.affichage;

import projet.game.Grille;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import projet.game.*;
import projet.rules.Regles;

public class MenuFrame  extends JFrame implements ActionListener{
    
    private JTextField texte1,texte2,texte3;
    
    public MenuFrame(){
        super("Menu Conway");
        

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(4,1));
        
        JPanel panelNbLigne= new JPanel();
        JPanel panelNbColonne= new JPanel();
        JPanel panelCellule = new JPanel();
        JPanel panelJeu = new JPanel();

        texte1 = new JTextField();
        texte2 = new JTextField();
        texte3 = new JTextField();

        texte1.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if ( ((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {
                    e.consume();  // ignorer l'événement
                }
                }
        });

        texte2.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if ( ((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {
                    e.consume();  // ignorer l'événement
                }
                }
        });

        texte3.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if ( ((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {
                    e.consume();  // ignorer l'événement
                }
                }
        });

        panelNbLigne.setLayout(new BorderLayout());
        panelNbLigne.add(texte1, BorderLayout.CENTER);
        panelNbLigne.add(new JLabel("X"), BorderLayout.EAST);

        panelNbColonne.setLayout(new BorderLayout());
        panelNbColonne.add(texte2, BorderLayout.CENTER);
        panelNbColonne.add(new JLabel("Y"), BorderLayout.EAST);

        panelCellule.setLayout(new BorderLayout());
        panelCellule.add(texte3, BorderLayout.CENTER);
        panelCellule.add(new JLabel("C"), BorderLayout.EAST);

        panelJeu.setLayout(new GridLayout(1,1));
        JButton jeu = new JButton("Jouer");
        jeu.addActionListener(this);
        //jeu.setBackground(Color.GREEN);
        //jeu.setForeground(Color.BLACK);
        //jeu.setFocusPainted(false);

        panelJeu.add(jeu);

        cp.add(panelNbLigne);
        cp.add(panelNbColonne);
        cp.add(panelCellule);
        cp.add(panelJeu);

        // Pour ajouter les éléments et rendre la frame visible
        this.pack();
        this.setSize(400,300);
        this.setResizable(false);
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        
            int nbLigne=Integer.parseInt(texte1.getText());
            int nbColonne=Integer.parseInt(texte2.getText());
            int nbCell=Integer.parseInt(texte3.getText());
            


            int[] r1 = {3};
            int[] r2 = {2, 3};
            int[] r3 = {0,1,4,5, 6, 7, 8};
            Conway jeu = new Conway(new Regles(r1, r2, r3), 2, nbLigne, nbColonne);

            jeu.bornRandomly(nbCell);

            CanvasConway canvas = new CanvasConway(jeu, Color.WHITE, 20, 10);

            ButtonCoupConway b = new ButtonCoupConway(jeu, canvas);
            

            FrameConway frame = new FrameConway(canvas, b);
            
            this.dispose();
            System.out.println("BinT Tu GERES!");
        
        
        

    }
    public static void main(String[] args){
        new MenuFrame();

    }

}
