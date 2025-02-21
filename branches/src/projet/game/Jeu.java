package projet.game;

import projet.element.Element;

public interface Jeu {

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
     * retourne l'élément présent à cette position dans le jeu
     * 
     * @param position la position à aller chercher 
     * @return l'élément à la position donnée 
     */
    Element getElement(int position);

    /**
     * Exécute un coup selon la régle du jeu
     */
    void coup();
    
} 
  
