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

    /**
     * methode pour initialiser  la grille
     * 
     * initialise la grille avec des humans  la grille
     */
    public void init() {
        for (int i=0; i < this.nb_ligne; i++){
            for (int j=0; j < this.nb_colonne; j++){
                this.grille[i][j]= new Human(this.getNombre(i, j));
            }
        }
    }

    /**
     * methode pour afficher la grille
     * 
     *affiche toute la grille
     */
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

    /**
     * methode pour remplir la grille
     * 
     * remplit la grille
     */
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

    /**
     * methode pour vider la grille
     * 
     * vide entierement  la grille
     */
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
        return this.nb_ligne;  
    }

    /**
     * guetteur du nombre de colonne de la grille
     * 
     * @return  le nombre de colonne de la grille
     */
    public int getNbColonne(){
        return this.nb_colonne;  
    }

    /**
     * methode pour obtenir les coordonnées d'un nombre
     * @param nombre
     * @return  les coordonnées (ligne,colonne) d'un index donné
     */
    public int [] getCoordonnee(int nombre){
        int []res=new int [2];
        res[0]=nombre/nb_colonne; 
        res[1]=nombre%nb_colonne;
        return res;
    }

    /**
     * methode pour obtenirles nombres a partir des coordonnées données
     * @param ligne 
     * @param colonne 
     * @return  le nombre obtenu a partir des coordonnées(ligne,colonne)
     */
    public int getNombre(int ligne, int colonne){
        int nombre=ligne*nb_colonne+colonne;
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
                if (i >= 0 && i < this.nb_ligne && j >= 0 && j < this.nb_colonne) {
                    if (grille[i][j] != null && grille[i][j].getEtat()) {
                        nb++;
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
        Grille copie=new Grille(this.nb_ligne, this.nb_colonne);
        for(int i=0; i<nb_ligne; i++){
            for(int j=0; j<nb_colonne; j++){
            copie.grille[i][j] = new Element(this.grille[i][j].getCouleur(), this.grille[i][j].getPosition());            }
        }
        return copie;
    }
 

    /*public void Margolus(int generation){
        boolean changer;
        if(generation % 2 ==1){
            changer=true;
        } 
        else{
            changer=false;
        }
        int debutX;
        int debutY;
        if(changer){
            debutX=1;
            debutY=1;
        }
        else{
            debutX=0;
            debutY=0;
        }
        Grille margo = this.copy();
        for (int i = debutY; i < nb_ligne; i++) {
            for (int j = debutX; j < nb_colonne; j++) { // Correction ici, j doit être dans la boucle intérieure
                Element first = grille[i][j];
                Element second = grille[i][j + 1];
                Element third = grille[i + 1][j];
                Element fourth = grille[i + 1][j + 1];

                Element[] margolus = Regles.applyMargolus(new Element[]{first, second, third, fourth});
                margo.grille[i][j] = margolus[0];
                margo.grille[i][j + 1] = margolus[1];
                margo.grille[i + 1][j] = margolus[2];
                margo.grille[i + 1][j + 1] = margolus[3];
            }


        }
        grille=margo;
        
    }*/

   

}

