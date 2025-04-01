package projet.game;
import projet.element.Element;
import projet.element.Human;

import java.util.Random;

import projet.rules.Regles;

public class ConwayHashLife extends Grille{


    private static final int VERSION = 2;

    private Regles regles;
    private int nbVivants;



    public ConwayHashLife (Regles regles, int nbVivants , int nbLigne,int nbColonne )
    {/*Accesseurs */
        super(nbLigne,nbColonne);
        this.regles=regles;
        this.nbVivants=nbVivants;
    }

    /**
     * retourne le nombre de ligne du jeu
     * 
     * @return le nombre de ligne
     */
    public int getVersion(){
        return ConwayHashLife.VERSION;
    }



    public int getNbVivant()
    {/*Retourne le nombre de Cases vivantes */
        return this.nbVivants;
    }

    /*Remplir une grille avec des huimais*/
    public void remplirGrille() {
        for (int i = 0; i < this.nbLigne; i++) {
            for (int j = 0; j < this.nbColonne; j++) {
                this.grille[i][j]=new Human(i+j);
                if (this.grille[i][j].getEtat()==false){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nbVivants=this.nbColonne*this.nbLigne;
    }


    public void viderGrille() {
        for (int i = 0; i < this.nbLigne; i++) {
            for (int j = 0; j < this.nbColonne; j++) {
                this.grille[i][j]=new Human(i+j);
                if (this.grille[i][j].getEtat()==true){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nbVivants=0;
    }

    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
            this.nbVivants+=1;
        }

        

    }

    public void mort(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==true){
            this.grille[i][j].setEtat();
            this.nbVivants-=1;
        }

        

    }

    public void naissanceAleatoire(int n){

        int i=0;
        Random rand = new Random();


        while (i<n) {
            int caseAleatoire= rand.nextInt(this.nbColonne*this.nbLigne);
            int[] coor=getCoordonnee(caseAleatoire);
            int l= coor[0];
            int c=coor[1];
            
            while (this.grille[l][c].getEtat()) {
                caseAleatoire= rand.nextInt(this.nbColonne*this.nbLigne);

                coor=getCoordonnee(caseAleatoire);
                l=coor[0];
                c=coor[1];
            }

            naissance(l, c);
            i++;
        }

    }

    public Noeud grilleToNoeud(int x,int y,int taille){
        
        Noeud arbre;

        if (taille==1){
            arbre = new Noeud(this.grille[x][y].getEtat());
            return arbre;
        }

        int moitie =taille/2;

        return new Noeud(grilleToNoeud(x,y, moitie), 
                         grilleToNoeud(x , y + moitie , moitie), 
                         grilleToNoeud(x + moitie, y , moitie), 
                         grilleToNoeud(x + moitie, y + moitie, moitie));

    }


    public void noeudToGrille(Noeud arbre, int x, int y, int taille){

        

        if(taille==1){
            if(arbre.estVide()){
                mort(x, y);
            }
            else{
                naissance(x, y);
            }
            
        }
        else{
            int moitie=taille/2;
            

            noeudToGrille(arbre.getNo() ,x, y, moitie);
            noeudToGrille(arbre.getNe() ,x ,y + moitie, moitie);
            noeudToGrille(arbre.getSo() ,x + moitie,y, moitie);
            noeudToGrille(arbre.getSe() ,x + moitie,y + moitie, moitie);

            
        }

        


    }

    public void coup()
    {/*Fait evoluer la gille à son prochait etat */

        Noeud arbre= grilleToNoeud(0,0,this.nbLigne);
        arbre =arbre.coupHashLife();
        viderGrille();
        noeudToGrille(arbre,0,0,this.nbLigne);

    }
}