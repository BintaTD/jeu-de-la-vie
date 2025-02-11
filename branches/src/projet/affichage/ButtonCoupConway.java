package projet.affichage;

import java.util.EventListener;
import javax.swing.JButton;

import projet.game.Conway;

public class ButtonCoupConway extends JButton implements EventListener {
    
    private Conway jeu;
    private CanvasConway canvas;

    public ButtonCoupConway(Conway jeu, CanvasConway canvas){
        super("Coup");
        
        this.jeu = jeu;
        this.canvas = canvas;
    }


}
