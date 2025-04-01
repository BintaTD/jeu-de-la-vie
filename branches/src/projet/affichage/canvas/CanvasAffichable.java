package projet.affichage.canvas;

import java.awt.*;

import projet.util.EcouteurModele;

public interface CanvasAffichable extends EcouteurModele{

     /**
     * calcul la longueur du canvas selon la marge et la taille des cases
     * 
     * @return la longueur du canvas 
     */
    int longeurCanvas();

    /**
     * calcul la largeur du canvas selon la marge et la taille des cases
     * 
     * @return la largeur du canvas 
     */
    int largeurCanvas();

    /**
     * retourne la valeur qui dit si les lignes doivent être tracées
     * 
     * @return si la ligne est visible
     */
    boolean getLigneVisible();

    /**
     * change la valeur de ligneVisible avec la nouvelle valeur 
     * 
     * @param newVisible la nouvelle valeur de ligneVisible
     */
    void setLigneVisible(boolean newVisible);

    /**
     * fonction qui dessine le canvas avec tout les élements
     * 
     * @param g un element graphics
     */
    void paint(Graphics g);

    /**
     * fonction qui retourne le canvas
     * 
     * @return le canvas
     */
    Canvas getCanvas();

}