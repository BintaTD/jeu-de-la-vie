package projet.play;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import projet.game.*;
import projet.rules.Regles;
import projet.affichage.button.*;
import projet.affichage.LancementConway;

/**
 * Class pour le lancement de l'application.
 * Demande à l'utilisateur toute les informations névessaire pour le lancement d'un jeu.
 * La class traite également certaines erreurs possibles suite à la saisie de l'utilisateur.
 */
public class MenuFrame  extends JFrame implements ActionListener{
    
    private JTextField texte1,texte2,texte3;
    private JRadioButton radioButtonGrille, radioButtonArbre, radioButtonLigneVisible, radioButtonLigneInvisible;

    /**
     * Constructeur de la class MenuFrame
     * Fabrique la frame du menu.
     */
    public MenuFrame(){
        super("Menu Conway");
        

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(7,1));
        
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

        // Choix du type de jeu (grille ou arbre )
        JPanel panelChoixTypeJeu = new JPanel();
        panelChoixTypeJeu.setLayout(new GridBagLayout());
        GridBagConstraints cBagChoixTypeJeu = new GridBagConstraints();

        JPanel panelBoutonRadioTypeJeu = new JPanel();
        panelBoutonRadioTypeJeu.setLayout(new GridLayout(1,2));
        // Création des boutons radios
        this.radioButtonGrille = new JRadioButton("Grille");
        this.radioButtonGrille.setSelected(true);
        this.radioButtonArbre = new JRadioButton("Arbre");

        //Groupe de bouton 
        ButtonGroup groupeTypeJeu = new ButtonGroup();
        groupeTypeJeu.add(this.radioButtonGrille);
        groupeTypeJeu.add(this.radioButtonArbre);

        // ajout au JPanel
        panelBoutonRadioTypeJeu.add(this.radioButtonGrille);
        panelBoutonRadioTypeJeu.add(this.radioButtonArbre);
        cBagChoixTypeJeu.gridx = 0;
        cBagChoixTypeJeu.gridy = 0;
        panelChoixTypeJeu.add(new JLabel("Votre choix sur le type de jeu utilisé : "), cBagChoixTypeJeu);
        cBagChoixTypeJeu.gridy = 1;
        panelChoixTypeJeu.add(panelBoutonRadioTypeJeu, cBagChoixTypeJeu);

        // choix de la visibilité des lignes dans le canvas
        JPanel panelChoixVisibiliteLigne = new JPanel();
        panelChoixVisibiliteLigne.setLayout(new GridBagLayout());
        GridBagConstraints cBagChoixLigneVisible = new GridBagConstraints();

        JPanel panelBoutonRadioChoixLigne = new JPanel();
        panelBoutonRadioChoixLigne.setLayout(new GridLayout(1,2));
        // Création des boutons radios 
        this.radioButtonLigneVisible = new JRadioButton("avec ligne visible");
        this.radioButtonLigneVisible.setSelected(true);
        this.radioButtonLigneInvisible = new JRadioButton("sans ligne visible");

        //Groupe de boutons 
        ButtonGroup groupeChoixLigne = new ButtonGroup();
        groupeChoixLigne.add(this.radioButtonLigneVisible);
        groupeChoixLigne.add(this.radioButtonLigneInvisible);

        // ajout au JPanel
        panelBoutonRadioChoixLigne.add(this.radioButtonLigneVisible);
        panelBoutonRadioChoixLigne.add(this.radioButtonLigneInvisible);
        cBagChoixLigneVisible.gridx = 0;
        cBagChoixLigneVisible.gridy = 0;
        panelChoixVisibiliteLigne.add(new JLabel("Choix de la visibilité des lignes :"), cBagChoixLigneVisible);
        cBagChoixLigneVisible.gridy = 1;
        panelChoixVisibiliteLigne.add(panelBoutonRadioChoixLigne, cBagChoixLigneVisible);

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
        cp.add(panelChoixTypeJeu);
        cp.add(panelChoixVisibiliteLigne);
        cp.add(panelJeu);
        cp.add(new ButtonFermerFrame(this));

        // Pour ajouter les éléments et rendre la frame visible
        this.pack();
        this.setSize(400,300);
        this.setResizable(false);
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Capte les actiosn des boutons.
     * Traite également les erreurs avec la saisie de l'utilisateur.
     */
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (this.texte1.getText().equals("") || this.texte2.getText().equals("") || this.texte3.getText().equals("")){
            JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur.");
        }
        else{
            int nbLigne=Integer.parseInt(texte1.getText());
            int nbColonne=Integer.parseInt(texte2.getText());
            int nbCell=Integer.parseInt(texte3.getText());
            if(nbLigne*nbColonne < nbCell){
                JOptionPane.showMessageDialog(this, "Votre nombre d'éléments de départ est supérieur à la capacité de votre grille.");
            }
            else{
                if(this.radioButtonGrille.isSelected()){ // avec une grille
                    Jeu jeu = new Conway(new Regles(), nbCell, nbLigne, nbColonne);
                    new LancementConway(jeu, jeu.getVersion(), this.radioButtonLigneVisible.isSelected());
                    this.dispose();
                }
                else{ // avec un arbre 
                    if(nbLigne%4 == 0 && nbColonne%4 == 0){ // c'est ok
                        Jeu jeu = new ConwayHashLife(new Regles(), nbCell, nbLigne, nbColonne);
                        new LancementConway(jeu, jeu.getVersion(), this.radioButtonLigneVisible.isSelected());
                        this.dispose();
                    }
                    else{
                        JOptionPane.showMessageDialog(this, "Votre nombre de lignes et de colonnes doivent être des multiples de 4.");
                    }
                }
            }
        }
    }

    public static void main(String[] args){
        new MenuFrame();

    }

}
