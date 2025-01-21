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
     * getteur de l'attribut etat
     * true = vivant 
     * false = mort
     * 
     * @return l'etat de l'element
     */
    public boolean getEtat(){
        return this.etat;
    }
}