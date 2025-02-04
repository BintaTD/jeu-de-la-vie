package projet.element;

import java.awt.Color;

public class Element {

    private Color couleur;
    private boolean etat;
    private int position;

    public Element(Color couleur, int position){
        this.couleur = couleur;
        this.position = position;

        // Etat est initialisé à faux lors de la construction de la grille
        this.etat = false;
    }

    /**
     * guetteur de l'attribut etat
     * true = vivant 
     * false = mort
     * 
     * @return l'etat de l'element
     */
    public boolean getEtat(){
        return this.etat;
    }

    /**
     * guetteur de l'attribut position
     * 
     * @return la position de l'element dans la grille
     */
    public int getPosition(){
        return this.position;
    }

    /**
     * modifie la valeur d'etat 
     * passe de true à false et inversement
     */
    public void setEtat(){
        this.etat = !etat;
    }

    /**
     * donne la chaine de charractere de element 
     * 
     * @return la chaine de l'element
     */
    @Override
    public String toString(){
        return this.charactere;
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
