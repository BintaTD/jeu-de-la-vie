package game;
import element.Element;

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

    //Ajoute un element a la grille a une position donnéé
    public void setElement(int position, Element element){
        int []res=getCoordonnee(position);
        this.grille[res[0]][res[1]]=element;
    }

    //Retourne l'element de la position donnée
    public Element getElement(int position){
        int []res=getCoordonnee(position);
        return this.grille[res[0]][res[1]];
    }

    //Calcule le nombre de voisins vivants autour d'une cellule
    public int nbVoisins(int ligne , int colonne){
        int nb=-1;
        for(int i=ligne-1; i<=ligne+1; i++){
            for(int j=colonne-1; j<colonne+1; j++){
                    if(grille[i][j].getEtat()){
                        nb++;
                    }
            }
        }
        return nb;                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       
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

