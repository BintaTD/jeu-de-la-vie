package projet.play;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import projet.game.*;
import projet.rules.Regles;
import projet.affichage.*;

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

        panelNbLigne.setLayout(new GridBagLayout());
        GridBagConstraints cPanelNbLigne = new GridBagConstraints();

        cPanelNbLigne.gridx = 0;
        cPanelNbLigne.gridy = 0;
        panelNbLigne.add(new JLabel("Nombre de lignes : "), cPanelNbLigne);

        cPanelNbLigne.gridy = 1;
        cPanelNbLigne.ipadx = 70;
        cPanelNbLigne.ipady = 10;
        panelNbLigne.add(texte1, cPanelNbLigne);


        panelNbColonne.setLayout(new GridBagLayout());
        GridBagConstraints cPanelNbColonne = new GridBagConstraints();

        cPanelNbColonne.gridx = 0;
        cPanelNbColonne.gridy = 0;
        panelNbColonne.add(new JLabel("Nombre de colonnes : "), cPanelNbColonne);

        cPanelNbColonne.gridy = 1;
        cPanelNbColonne.ipadx = 70;
        cPanelNbColonne.ipady = 10;
        panelNbColonne.add(texte2, cPanelNbColonne);


        panelCellule.setLayout(new GridBagLayout());
        GridBagConstraints cPanelCellule = new GridBagConstraints();

        cPanelCellule.gridx = 0;
        cPanelCellule.gridy = 0;
        panelCellule.add(new JLabel("Nombre d'éléments vivant au départ : "), cPanelCellule);

        cPanelCellule.gridy = 1;
        cPanelCellule.ipadx = 70;
        cPanelCellule.ipady = 10;
        panelCellule.add(texte3,cPanelCellule);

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
            
            Jeu jeu = new Conway(new Regles(), 2, nbLigne, nbColonne);

            jeu.naissanceAleatoire(nbCell);

            new LancementConway(jeu, jeu.getVersion());
            
            this.dispose();
            System.out.println("BinT Tu GERES!");
        
        
        

    }
    public static void main(String[] args){
        new MenuFrame();

    }

}
