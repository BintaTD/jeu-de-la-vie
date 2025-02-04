package projet.affichage;

import java.awt.*;

import projet.game.Conway;

public class CanvasConway extends Canvas{

    private Conway jeu;
    private Color couleurFond;
    private int tailleCase;
    private int marge;

    public CanvasConway(Conway jeu, Color fond, int tailleCase, int marge){
        super();
        this.jeu = jeu;
        this.couleurFond = fond;
        this.tailleCase = tailleCase;
        this.marge = marge;
    }

}