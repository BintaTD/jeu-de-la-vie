package projet.game;

import projet.element.Element;
import projet.util.*;
import util.ModeleEcoutable;

public interface Jeu extends ModeleEcoutable {

    /**
     * retourne le nombre de ligne du jeu
     * 
     * @return le nombre de ligne
     */
    int getNbLigne();

    /**
     * retourne le nombre de colonne du jeu
     * 
     * @return le nombre de colonne
     */
    int getNbColonne();

    /**
     * Retourne le nombre d'élément vivantes dans le jeu
     * 
     * @return le nombre d'élément vivant 
     */
    int getNbVivant();

    /**
     * retourne l'élément présent à cette position dans le jeu
     * 
     * @param position la position à aller chercher 
     * @return l'élément à la position donnée 
     */
    Element getElement(int position);

    /**
     * Retourne la position de l'élément à la ligne et colonne donnée 
     * 
     * @param ligne numéro de la ligne 
     * @param colonne numéro de la colonne
     * @return la position de la ligne et colonne donnée 
     */
    int getNombre(int ligne, int colonne);

    /**
     * Exécute un coup selon la régle du jeu
     */
    void coup();

    /**
     * Vide l'intégraliter du jeu 
     * Met tout les Elements à mort 
     */
    void vider();

    /**
     * créer une copie du jeu 
     * 
     * @return une copie du jeu 
     */
    Jeu copyJeu();
    
} 
  
