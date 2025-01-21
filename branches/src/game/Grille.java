package game;


public class Grille{

    protected int nb_ligne;

    protected int nb_colonne;

    protected Element[][]grille;
    
	
	public Grille(int nb_ligne,int nb_colonne) {

		this.nb_ligne=nb_ligne;
        this.nb_colonne=nb_colonne;
        this.grille=new Element [50][50];
        
	}




    public Element get_grille(){
    
        return this.grille;  
    }

    public int getNbLigne(){
    
        return this.nb_ligne;  
    }

    public int getNbColonne(){
    
        return this.nb_colonne;  
    }

    public int [] get_cordonnee(int nombre){
        int []res=new int [2];
        res[0]=nombre/nb_colonne; 
        res[1]=nombre%nb_colonne;
        return res;
    }

    public int nb_voisins(int ligne , int colonne){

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

    
    public Element copy(){
        Grille copie=new Grille(this.nb_ligne, this.nb_colonne);
        for(int i=0; i<nb_ligne; i++){
            for(int j=0; j<nb_colonne; j++){
                copie.grille[i][j]=this.grille[i][j];
            }
        }
        return copie;
    }

    

   

}

