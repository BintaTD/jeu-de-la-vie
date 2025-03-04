package projet.game;
import java.awt.Color;

import projet.element.Element;
import projet.element.Human;
import java.util.Random;
public class Grille{

    //Nombre de ligne et de colonnes de la grille
    protected int nb_ligne;
    protected int nb_colonne;
    //Tableau 2D représentant la grille
    protected Element[][]grille;
    
	//Cpnstructeur de la classe
	public Grille(int nb_ligne,int nb_colonne) {

		this.nb_ligne=nb_ligne;
        this.nb_colonne=nb_colonne;
        this.grille=new Element [nb_ligne][nb_colonne];//Initialisation de la grille
        this.init();
        
	}


        public void init() {
        for (int i=0; i < this.nb_ligne; i++){
            for (int j=0; j < this.nb_colonne; j++){
                this.grille[i][j]= new Human(this.getNombre(i, j));
            }
        }
    }

    public void afficherGrille() {
        for (int i = 0; i < nb_ligne; i++) {
            for (int j = 0; j < nb_colonne; j++) {

                if (grille[i][j].getEtat()==false){
                    System.out.print("0 ");
                }
                else{
                    System.out.print("H ");
                }
                    
            }
            System.out.println();
        }
    }

    public void remplirGrille() {
        for (int i = 0; i < nb_ligne; i++) {
            for (int j = 0; j < nb_colonne; j++) {
                grille[i][j]=new Element(Color.BLACK, i+j);
                if (grille[i][j].getEtat()==false){
                    grille[i][j].setEtat();
                }
            }
            
        }
    }

    public void viderGrille() {
        for (int i = 0; i < nb_ligne; i++) {
            for (int j = 0; j < nb_colonne; j++) {
                grille[i][j]=new Element(Color.BLACK, i+j);
                if (grille[i][j].getEtat()==true){
                    grille[i][j].setEtat();
                }
            }
            
        }
    }


    //Methode retournant toute la grille
    public Element [][] getGrille(){
        return this.grille;  
    }
    //Retourne le nombre de ligne de la grille
    public int getNbLigne(){
        return this.nb_ligne;  
    }

    //Retourne le nombre de colonne de la grille
    public int getNbColonne(){
        return this.nb_colonne;  
    }

    //Retourne les coordonnées (ligne,colonne) d'un index donné
    public int [] getCoordonnee(int nombre){
        int []res=new int [2];
        res[0]=nombre/nb_colonne; 
        res[1]=nombre%nb_colonne;
        return res;
    }

    //retourne les nombres a partir des coordonnées données
    public int getNombre(int ligne, int colonne){
        int nombre=ligne*nb_colonne+colonne;
        return nombre;
    }
    
    //Retourne l'element de la position donnée
    public Element getElement(int position){
        int []res=getCoordonnee(position);
        return this.grille[res[0]][res[1]];
    }

    public void switchElement(int position){
        getElement(position).setEtat();
    }

    //Calcule le nombre de voisins vivants autour d'une cellule
    public int nbVoisins(int ligne, int colonne) {
        int nb = 0; // Initialisation correcte
        for (int i = ligne - 1; i <= ligne + 1; i++) {
            for (int j = colonne - 1; j <= colonne + 1; j++) {
                // Vérifier que i et j sont bien dans les bornes de la grille
                if (i >= 0 && i < this.nb_ligne && j >= 0 && j < this.nb_colonne) {
                    if (grille[i][j] != null && grille[i][j].getEtat()) {
                        nb++;
                    }
                }
            }
        }
        return nb;
    }

    //creer de facon aleatoire des elements
    public void bornRandomly(int nbCell){
        Random rand= new Random();
        for(int i=0; i<nbCell; i++){
            int nombre=rand.nextInt(nbCell);
            int []res=getCoordonnee(nombre);
            int j=res[0];
            int k=res[1];
            if(!grille[j][k].getEtat()){
                grille[j][k].setEtat();
            }
        }
    }

    //Retourne une copie de la grille
    public Grille copy(){
        Grille copie=new Grille(this.nb_ligne, this.nb_colonne);
        for(int i=0; i<nb_ligne; i++){
            for(int j=0; j<nb_colonne; j++){
                copie.grille[i][j]=this.grille[i][j];
            }
        }
        return copie;
    }

    

   

}

