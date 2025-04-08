package projet.element;

import java.awt.Color;

/**
 * Classe modélisant un Human.
 * Elle hérite de la class <b>Element</b>
 */
public class Human extends Element{

    /**
     * Constructeur de la class Human
     * Hérite de la class Element en définisant la couleur à Bleu
     * 
     * @param position position de l'human
     */
    public Human(int position){
        super(Color.BLUE, position);
    }
}
