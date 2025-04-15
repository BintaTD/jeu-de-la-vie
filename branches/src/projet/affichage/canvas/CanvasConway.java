package projet.affichage.canvas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import projet.game.Conway;
import projet.game.Grille;
import projet.game.Conway;
import projet.game.Jeu;
import projet.element.Element;
import projet.affichage.*;

/**
 * Class qui défini un canvas qui représenete le jeu.
 * 
 */
public class CanvasConway extends Canvas implements CanvasAffichable{

    private Jeu jeu;
    private Jeu copyJeu;
    private Color couleurFond;
    private int tailleCase;
    private int marge;
    private boolean ligneVisible;
    private int nbRestant;
    /**
     * Constructeur de CanvasConway.
     * Défini également une copy du jeu à null.
     * S'abonne au jeu pour être informer des changements.
     * 
     * @param jeu jeu de Conway
     * @param fond couleur du fond du Canvas
     * @param tailleCase taille des cases
     * @param marge marge sur le bord du canvas
     * @param ligneVisible visibilité de la ligne
     */
    public CanvasConway(Jeu jeu, Color fond, int tailleCase, int marge, boolean ligneVisible){
        super();
        this.jeu = jeu;
        this.couleurFond = fond;
        this.tailleCase = tailleCase;
        this.marge = marge;
        this.ligneVisible = ligneVisible;
        
        this.copyJeu = null;

        //abonnement au jeu pour savoir quand il se modifie
        this.jeu.ajoutEcouteur(this);

        this.setSize(new Dimension(this.largeurCanvas(), this.longeurCanvas()));
    }

    /**
     * Constructeur de CanvasConway.
     * Demande moins de paramètres pour être plus rapide.
     * 
     * @param jeu jeu de Conway
     * @param visibiliteLigne visibilité de la ligne
     */
    public CanvasConway(Jeu jeu, boolean visibiliteLigne){
        this(jeu, Color.WHITE, 20, 0, visibiliteLigne);
    }

    /**
     * Fonction qui retourne le canvas.
     * 
     * @return le canvas
     */
    @Override
    public Canvas getCanvas(){
        return this;
    }

    /**
     * Calcul la longueur du canvas selon la marge et la taille des cases.
     * 
     * @return la longueur du canvas 
     */
    @Override
    public int longeurCanvas(){
        return 2*this.marge + this.jeu.getNbLigne() * this.tailleCase;
    }

    /**
     * Calcul la largeur du canvas selon la marge et la taille des cases.
     * 
     * @return la largeur du canvas 
     */
    @Override
    public int largeurCanvas(){
        return 2*this.marge + this.jeu.getNbColonne() * this.tailleCase;
    }

    /**
     * Retourne la valeur qui dit si les lignes doivent être tracées.
     * 
     * @return si la ligne est visible
     */
    @Override
    public boolean getLigneVisible(){
        return this.ligneVisible;
    }

    /**
     * Change la valeur de ligneVisible avec la nouvelle valeur.
     * 
     * @param newVisible la nouvelle valeur de ligneVisible
     */
    @Override
    public void setLigneVisible(boolean newVisible){
        this.ligneVisible = newVisible;
    }

    /**
     * Fonction qui dessine le canvas avec tout les élements.
     * 
     * @param g un element graphics
     */
    @Override
    public void paint(Graphics g){
        super.paint(g);
        g.setColor(this.couleurFond);

        int x = this.marge;
        int y = this.marge;
        

        for (int i=0; i < this.jeu.getNbLigne(); i++){
           
            for (int j=0; j< this.jeu.getNbColonne(); j++){
                
                //récupérartion de l'element
                Element elt = this.jeu.getElement(this.jeu.getNombre(i, j));
                
                // On test si l'élément à changé d'état
                // On modif uniquement si c'est le début ou si l'état à changé
                //if(this.copyJeu == null || elt.getEtat() != this.copyJeu.getElement(this.copyJeu.getNombre(i,j)).getEtat()){
                    //On regarde si l'element est vivant
                    if(elt.getEtat()){
                        // Element est vivant => affichage de sa couleur 
                        g.setColor(elt.getCouleur());
                        g.fillRect(x, y, this.tailleCase, this.tailleCase);
                    }
                    else{
                        // Element non vivant => couleur de fond 
                        g.setColor(this.couleurFond);
                        g.fillRect(x, y, this.tailleCase, this.tailleCase);
                    }
                //}
                
                if(this.ligneVisible){
                    g.setColor(Color.BLACK);
                    g.drawRect(x,y,this.tailleCase,this.tailleCase);
                }
                
                // avancement du x pour tracer le prochain
                x = x + this.tailleCase;
                
            }
            // remise à marge de x et saut de ligne pour y
            x = this.marge;
            y = y + this.tailleCase;
        }

        //mise à jour de la copie du jeu
        //this.copyJeu = this.jeu.copyJeu();
    }

    public void ajoutManuel(int nb){
        this.nbRestant=nb;
        this.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                if(nbRestant>0){
                    int x = (e.getY()-marge)/tailleCase;
                    int y=(e.getX() - marge)/tailleCase;
                    if(x>= 0 && x< jeu.getNbLigne() && y>=0 && y<jeu.getNbColonne()){
                        ((Conway)jeu).naissance(x,y);
                        nbRestant--;
                        repaint();
                    }
                }
                else if(nbRestant==0){
                    removeMouseListener(this);
                    JOptionPane.showMessageDialog(CanvasConway.this,"Tout les ajouts sont bon!");
                    
                }
            }
        });
    }
    /**
     * Remise à jour du canvas suite au changemen du jeu.
     * 
     * @param source la source de la mise à jour
     */
    @Override
    public void modeleMisAJour(Object source){
        super.repaint();
    }


}