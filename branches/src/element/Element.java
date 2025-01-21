package element;

public class Element {

    private String charactere;
    private boolean etat;
    private int posX;
    private int posY;

    public Element(String charactere, int posX, int posY){
        this.charactere = charactere;
        this.posX = posX;
        this.posY = posY;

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
     * guetteur de l'attribut posX
     * 
     * @return le numéro de la ligne de l'element 
     */
    public int getPosX(){
        return this.posX;
    }

    /**
     * guetteur de l'attribut posY
     * 
     * @return le numéro de la colonne de l'element
     */
    public int getPosY(){
        return this.posY;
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
        return this.posX == elt.posX && this.posY == elt.posY;
    }



}