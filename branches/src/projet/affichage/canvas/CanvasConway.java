package projet.affichage.canvas;

import java.awt.*;

import projet.game.Conway;
import projet.game.Grille;
import projet.game.Jeu;
import projet.element.Element;
import projet.affichage.*;;

public class CanvasConway extends Canvas implements CanvasAffichable{

    private Jeu jeu;
    private Jeu copyJeu;
    private Color couleurFond;
    private int tailleCase;
    private int marge;

    public CanvasConway(Jeu jeu, Color fond, int tailleCase, int marge){
        super();
        this.jeu = jeu;
        this.couleurFond = fond;
        this.tailleCase = tailleCase;
        this.marge = marge;

        this.copyJeu = null;

        //abonnement au jeu pour savoir quand il se modifie
        this.jeu.ajoutEcouteur(this);

        this.setSize(new Dimension(this.largeurCanvas(), this.longeurCanvas()));
    }

    public CanvasConway(Jeu jeu){
        this(jeu, Color.WHITE, 20, 0);
    }

    /**
     * fonction qui retourne le canvas
     * 
     * @return le canvas
     */
    @Override
    public Canvas getCanvas(){
        return this;
    }

    /**
     * calcul la longueur du canvas selon la marge et la taille des cases
     * 
     * @return la longueur du canvas 
     */
    @Override
    public int longeurCanvas(){
        return 2*this.marge + this.jeu.getNbLigne() * this.tailleCase;
    }

    /**
     * calcul la largeur du canvas selon la marge et la taille des cases
     * 
     * @return la largeur du canvas 
     */
    @Override
    public int largeurCanvas(){
        return 2*this.marge + this.jeu.getNbColonne() * this.tailleCase;
    }

    /**
     * fonction qui dessine le canvas avec tout les élements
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
                
                // avancement du x pour tracer le prochain
                g.setColor(Color.BLACK);
                g.drawRect(x,y,this.tailleCase,this.tailleCase);
                x = x + this.tailleCase;
                
            }
            // remise à marge de x et saut de ligne pour y
            x = this.marge;
            y = y + this.tailleCase;
        }

        //mise à jour de la copie du jeu
        this.copyJeu = this.jeu.copyJeu();
    }

     /**
     * fonction qui repaint le canvas
     */ 
    @Override
    public void repaint(){
        super.repaint();
    }

    /**
     * Remise à jour du canvas suite au changemen du jeu
     * 
     * @param source la source de la mise à jour
     */
    @Override
    public void modeleMisAJour(Object source){
        super.repaint();
    }


}