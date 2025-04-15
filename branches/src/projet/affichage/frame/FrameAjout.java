package projet.affichage.frame;

import java.awt.*;
import java.awt.event.*;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import projet.affichage.canvas.CanvasConway;
import projet.game.*;
import projet.rules.*;
import projet.affichage.button.ButtonFermerFrame;

/**
 * Class qui définie une frame pour ajouter des éléments dans le jeu de Conway.
 * L'ajout peut être manuel ou bien aléatoire.
 * le choix est laissé à l'utilisateur.
 */
public class FrameAjout extends JFrame implements ActionListener{

    private JButton boutonValider;
    private JRadioButton radioAlea, radiaoAjoutMain;
    private JTextField jTextAjout;
    private Jeu jeu;
    private CanvasConway canvas;
    /**
     * Constructeur de FrameAjout.
     * Construit la frame et la rend visible à l'utilistateur.
     * 
     * @param jeu jeu de Conway
     */
    public FrameAjout(Jeu jeu, CanvasConway canvas){
        super("Ajout d'éléments");
        this.jeu = jeu;
        this.canvas=canvas;
        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(4, 1));

        JPanel jPanelNbAjout = new JPanel();
        cp.add(jPanelNbAjout);
        jPanelNbAjout.setLayout(new GridBagLayout());
        GridBagConstraints cPanelNbAjout = new GridBagConstraints();
        cPanelNbAjout.gridx = 0;
        cPanelNbAjout.gridy = 0;
        jPanelNbAjout.add(new JLabel("Nombre d'élément à ajouter :"), cPanelNbAjout);

        this.jTextAjout = new JTextField();
        this.jTextAjout.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if ( ((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {
                    e.consume();  // ignorer l'événement
                }
                }
        });
        cPanelNbAjout.gridy = 1;
        cPanelNbAjout.ipadx = 70;
        cPanelNbAjout.ipady = 10;
        jPanelNbAjout.add(this.jTextAjout, cPanelNbAjout);

        // ajout des boutons radios 
        this.radioAlea = new JRadioButton("Ajout aléatoire");
        this.radioAlea.setSelected(true); // pour mettre aléatoire par défaut
        this.radiaoAjoutMain = new JRadioButton("Ajout manuel");

        // ajout en groupe 
        ButtonGroup bg = new ButtonGroup();
        bg.add(this.radioAlea);
        bg.add(this.radiaoAjoutMain);

        JPanel panelBoutonRadio = new JPanel();
        panelBoutonRadio.setLayout(new GridLayout(1,2));
        panelBoutonRadio.add(this.radioAlea);
        panelBoutonRadio.add(this.radiaoAjoutMain);
        cp.add(panelBoutonRadio);

        this.boutonValider = new JButton("Valider");
        this.boutonValider.addActionListener(this);
        cp.add(this.boutonValider);

        cp.add(new ButtonFermerFrame(this));

        // Pour faire en sorte de ne pas pouvoir mettre la fenetre en grand
        this.setResizable(false);

        this.pack();
        this.setVisible(true);
    }

    /**
     * Capte sa propre action et fait l'ajout des éléments selon la demande de l'utilisateur.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == this.boutonValider){
            if(this.jTextAjout.getText().equals("")){
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur.");
            }
            else{
                if(this.radioAlea.isSelected()){ // ajout aléatoire
                    int nb = Integer.parseInt(this.jTextAjout.getText());
                    // test pour savoir si l'ajout est possible 
                    int nbEltRestant = this.jeu.getNbColonne() * this.jeu.getNbLigne() - this.jeu.getNbVivant();
                    if (nbEltRestant >= nb){
                        this.jeu.naissanceAleatoire(nb);
                        this.dispose();
                    }
                    else{ // ajout pas possible car pas assez d'elt restant
                        JOptionPane.showMessageDialog(this, "Le nombre d'éléments que vous voulez ajouter est trop grand par rapport aux nombres d'éléments restant.");
                    }
                }
                else{ // ajout à la main
                    Container cp = this.getContentPane();
                    //cp.removeAll();
                    int nb = Integer.parseInt(this.jTextAjout.getText());
                    
                    this.canvas.ajoutManuel(nb);
                    this.dispose();
                    /*this.pack();
                    this.setVisible(true);*/
                } 
            }
        }
        
    }
    
}