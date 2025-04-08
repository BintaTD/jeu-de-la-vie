package projet.affichage.canvas;

import java.awt.*;

import projet.util.EcouteurModele;

/**
 * Interface pour les class qui veulent être afficher dans la frame du jeu.
 */
public interface CanvasAffichable extends EcouteurModele{

     /**
     * Calcul la longueur du canvas selon la marge et la taille des cases.
     * 
     * @return la longueur du canvas 
     */
    int longeurCanvas();

    /**
     * Calcul la largeur du canvas selon la marge et la taille des cases.
     * 
     * @return la largeur du canvas 
     */
    int largeurCanvas();

    /**
     * Retourne la valeur qui dit si les lignes doivent être tracées.
     * 
     * @return si la ligne est visible
     */
    boolean getLigneVisible();

    /**
     * Change la valeur de ligneVisible avec la nouvelle valeur.
     * 
     * @param newVisible la nouvelle valeur de ligneVisible
     */
    void setLigneVisible(boolean newVisible);

    /**
     * Fonction qui dessine le canvas avec tout les élements.
     * 
     * @param g un element graphics
     */
    void paint(Graphics g);

    /**
     * Fonction qui retourne le canvas.
     * 
     * @return le canvas
     */
    Canvas getCanvas();

}