package projet.game;
import java.awt.Color;
import java.lang.annotation.ElementType;

import projet.element.Element;
import projet.element.Human;
import java.util.Random;
public class Grille{

    //Nombre de ligne et de colonnes de la grille
    protected int nbLigne;
    protected int nbColonne;
    //Tableau 2D représentant la grille
    protected Element[][]grille;
    
	//Constructeur de la classe
	public Grille(int nbLigne,int nbColonne) {

		this.nbLigne=nbLigne;
        this.nbColonne=nbColonne;
        this.grille=new Element [nbLigne][nbColonne];//Initialisation de la grille
        this.init();
        
	}

    

    /**
     * methode pour afficher la grille
     * 
     *affiche toute la grille
     */
    public void afficherGrille() {
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {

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




    
    /**
     * fonction qui initialise toute la grille avec des Human
     * /!\ fonction temporaire, ne doit pas créer que des Human
     */
    public void init() {
        for (int i=0; i < this.nbLigne; i++){
            for (int j=0; j < this.nbColonne; j++){
                this.grille[i][j] = new Human(this.getNombre(i, j));
            }

        }
    }

    /**
     * methode pour vider la grille
     * 
     * vide entierement  la grille
     */
    public void viderGrille() {
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {
                if (grille[i][j].getEtat()==true){
                    grille[i][j].setEtat();
                }
            }
            
        }
    }

    public void setGrille(Element [][]  grille){
        this.grille = grille;
    }

    /**
     * guetteur de la grille
     * 
     * @return toute la grille
     */
    public Element [][] getGrille(){
        return this.grille;  
    }

    /**
     * guetteur du nombre de ligne de la grille
     * 
     * @return  le nombre de ligne de la grille
     */
    public int getNbLigne(){
        return this.nbLigne;  
    }

    /**
     * guetteur du nombre de colonne de la grille
     * 
     * @return  le nombre de colonne de la grille
     */
    public int getNbColonne(){
        return this.nbColonne;  
    }

    /**
     * methode pour obtenir les coordonnées d'un nombre
     * @param nombre
     * @return  les coordonnées (ligne,colonne) d'un index donné
     */
    public int [] getCoordonnee(int nombre){
        int []res=new int [2];
        res[0]=nombre/nbColonne; 
        res[1]=nombre%nbColonne;
        return res;
    }

    /**
     * methode pour obtenirles nombres a partir des coordonnées données
     * @param ligne 
     * @param colonne 
     * @return  le nombre obtenu a partir des coordonnées(ligne,colonne)
     */
    public int getNombre(int ligne, int colonne){
        int nombre=ligne*nbColonne+colonne;
        return nombre;
    }
    
    /**
     * methode pour obtenir un élement a partir d'une position
     * @param position
     * @return  l'element de la position donnée
     */
    public Element getElement(int position){
        int []res=getCoordonnee(position);
        return this.grille[res[0]][res[1]];
    }

    /**
     * methode pour passer d'un etat a un autre
     * @param position
     * change d'un etat a un autre
     */
    public void switchElement(int position){
        getElement(position).setEtat();
    }

    /**
     * methode pour obtenir le nombre de voisins vivants
     * @param ligne 
     * @param colonne
     * @return  le nombre de voisins vivants autour d'une cellule
     */
    public int nbVoisins(int ligne, int colonne) {
        int nb = 0; // Initialisation correcte
        for (int i = ligne - 1; i <= ligne + 1; i++) {
            for (int j = colonne - 1; j <= colonne + 1; j++) {
                // Vérifier que i et j sont bien dans les bornes de la grille
                if (i >= 0 && i < this.nbLigne && j >= 0 && j < this.nbColonne) {
                    if (ligne != i || colonne != j) {
                        if(grille[i][j] != null && grille[i][j].getEtat()){
                            nb++;
                        }  
                    }
                }
            }
        }
        return nb;
    }


    /**
     * methode pour creer de facon aleatoire des elements
     * @param nbCell
     * peuple aleatoirement la grille
     */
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


     /**
     * methode pour copier la grille
     * 
     * @return une copie de la grille
     */
    //
    public Grille copy(){
        Grille copie=new Grille(this.nbLigne, this.nbColonne);
        Element[][] copieGrille = copie.getGrille();
        for(int i=0; i<nbLigne; i++){
            for(int j=0; j<nbColonne; j++){
                int pos=getNombre(i, j);
                copieGrille[i][j]=new Human(pos);

                if (getElement(pos).getEtat()) {
                    copieGrille[i][j].setEtat();
                }
            }
        }
        return copie;
    }
 

    
        
    

   

}

