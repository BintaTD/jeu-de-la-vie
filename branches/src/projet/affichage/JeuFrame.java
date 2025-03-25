package projet.affichage;

import projet.game.Grille;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;

public class JeuFrame extends JFrame  {
    private  Grille grid;
    private  int cellSize;
    


    // Constructeur pour initialiser l'affichage graphique de la grille avec un nombre de lignes et de colonnes donné
    public JeuFrame(int line, int col){
        
        this.grid = new Grille(line, col); 
        
        this.cellSize = 50;
        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        

    JPanel pan=new JPanel(){
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        for(int i=0; i<=line; i++){
            g.drawLine(0,i*cellSize, col*cellSize, i*cellSize);
        }
        for(int j=0; j<=col; j++){
            g.drawLine(j*cellSize,0, j*cellSize, line*cellSize);
        }
    }
    };
    cp.add(pan);
    this.pack();
    this.setSize(400,300);
    
    this.setVisible(true);

    // Pour fermer la page 
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
}
