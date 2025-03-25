package projet.game;
import projet.element.Element;
import projet.element.Human;

import java.util.Random;

import projet.rules.Regles;

public class ConwayHashLife extends Grille{


    private Regles regles;
    private int nb_vivants;



    public ConwayHashLife (Regles regles, int nb_vivants , int nb_ligne,int nb_colonne )
    {/*Accesseurs */
        super(nb_ligne,nb_colonne);
        this.regles=regles;
        this.nb_vivants=nb_vivants;
    }



    public int getNbVivant()
    {/*Retourne le nombre de Cases vivantes */
        return this.nb_vivants;
    }

    /*Remplir une grille avec des huimais*/
    public void remplirGrille() {
        for (int i = 0; i < this.nb_ligne; i++) {
            for (int j = 0; j < this.nb_colonne; j++) {
                this.grille[i][j]=new Human(i+j);
                if (this.grille[i][j].getEtat()==false){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nb_vivants=this.nb_colonne*this.nb_ligne;
    }


    public void viderGrille() {
        for (int i = 0; i < this.nb_ligne; i++) {
            for (int j = 0; j < this.nb_colonne; j++) {
                this.grille[i][j]=new Human(i+j);
                if (this.grille[i][j].getEtat()==true){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nb_vivants=0;
    }

    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
            this.nb_vivants+=1;
        }

        

    }

    public void mort(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==true){
            this.grille[i][j].setEtat();
            this.nb_vivants-=1;
        }

        

    }

    public void naissanceAleatoire(int n){

        int i=0;
        Random rand = new Random();


        while (i<n) {
            int case_aleatoire= rand.nextInt(this.nb_colonne*this.nb_ligne);
            int[] coor=getCoordonnee(case_aleatoire);
            int l= coor[0];
            int c=coor[1];
            
            while (this.grille[l][c].getEtat()) {
                case_aleatoire= rand.nextInt(this.nb_colonne*this.nb_ligne);

                coor=getCoordonnee(case_aleatoire);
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

        Noeud arbre= grilleToNoeud(0,0,this.nb_ligne);
        arbre =arbre.coupHashLife();
        viderGrille();
        noeudToGrille(arbre,0,0,this.nb_ligne);

    }
}