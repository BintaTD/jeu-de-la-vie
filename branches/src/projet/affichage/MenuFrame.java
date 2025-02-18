package projet.affichage;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;


public class MenuFrame  extends JFrame implements ActionListener{
    
    

    public MenuFrame(){
        super("Menu Conway");
        

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(4,1));
        
        JPanel panelNbLigne= new JPanel();
        JPanel panelNbColonne= new JPanel();
        JPanel panelCellule = new JPanel();
        JPanel panelJeu = new JPanel();

        JTextField texte1 = new JTextField();
        JTextField texte2 = new JTextField();
        JTextField texte3 = new JTextField();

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
        panelNbLigne.add(new JLabel("nbLine"), BorderLayout.EAST);

        panelNbColonne.setLayout(new BorderLayout());
        panelNbColonne.add(texte2, BorderLayout.CENTER);
        panelNbColonne.add(new JLabel("nbCol"), BorderLayout.EAST);

        panelCellule.setLayout(new BorderLayout());
        panelCellule.add(texte3, BorderLayout.CENTER);
        panelCellule.add(new JLabel("nbCell"), BorderLayout.EAST);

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
        System.out.println("BinT Tu GERES!");

    }
    public static void main(String[] args){
        new MenuFrame();

    }

}
