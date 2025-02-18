package projet.affichage;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;


public class MenuFrame  extends JFrame implements ActionListener{
    
    private static String NAME = "Jeu de la vie";
    private static int MARGE = 30;

    public MenuFrame(CanvasConway canvas){
        super(FrameConway.NAME);

        

        // Pour ajouter les éléments et rendre la frame visible
        this.pack();
        this.setVisible(true);

        // Pour fermer la page 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        System.out.println("BinT Tu GERES!");

    }
    

}
