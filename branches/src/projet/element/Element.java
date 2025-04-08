package projet.element;

import java.awt.Color;

/**
 * Class modélisant un Element du jeu de Conway.
 * Se fera hériter de tout les éléments pouvant être dans un jeu de Conway.
 */
public class Element {

    private Color couleur;
    private boolean etat;
    private int position;

    /**
     * Constructeur de la class Element.
     * Défini également l'état de l'élement à <em>false</em> par défaut. 
     * 
     * @param couleur couleur de l'élément 
     * @param position position de l'élément dans le jeu
     */
    public Element(Color couleur, int position){
        this.couleur = couleur;
        this.position = position;

        // Etat est initialisé à faux lors de la construction de la grille
        this.etat = false;
    }

    /**
     * guetteur de l'attribut etat.
     * true = vivant 
     * false = mort
     * 
     * @return l'etat de l'element
     */
    public boolean getEtat(){
        return this.etat;
    }

    /**
     * guetteur de l'attribut position.
     * 
     * @return la position de l'element dans la grille
     */
    public int getPosition(){
        return this.position;
    }

    /**
     * geutteur de l'attribut couleur.
     * 
     * @return
     */
    public Color getCouleur(){
        return this.couleur;
    }

    /**
     * modifie la valeur d'etat.
     * passe de true à false et inversement
     */
    public void setEtat(){
        this.etat = !etat;
    }

    /**
     * compare les deux element selon le type et position dans la grille
     * 
     * @return si l'element comparé est le même 
     */
    @Override
    public boolean equals(Object obj){
        if ( ! (obj instanceof Element)){ // ce n'est pas un Element
            return false;
        }
        else if (obj.getClass() != this.getClass()){ // test si c'est de la même class 
            return false;
        }
        Element elt = (Element) obj;
        return this.position == elt.position;
    }

    /**
     * donne la valeur qui représente l'objet 
     * 
     * @return la position de l'element dans la grille
     */
    @Override
    public int hashCode(){
        return this.position;
    }
}
