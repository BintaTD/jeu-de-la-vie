package projet.game;
import projet.element.Element;
import projet.element.Human;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

import projet.rules.Regles;
import projet.util.*;

public class ConwayHashLife extends Grille implements Jeu {


    private static final int VERSION = 2;

    private Regles regles;
    private int nbVivants;
    private List<EcouteurModele> ecouteurs;



    public ConwayHashLife (Regles regles, int nbVivants , int nbLigne,int nbColonne )
    {/*Accesseurs */
        super(nbLigne,nbColonne);
        this.regles=regles;
        this.nbVivants=nbVivants;

        this.ecouteurs = new ArrayList<EcouteurModele>();
        this.naissanceAleatoire(nbVivants);
    }

    /**
     * retourne le nombre de ligne du jeu
     * 
     * @return la version du jeu
     */
    public int getVersion(){
        return ConwayHashLife.VERSION;
    }


    /**
     * Retourne le nombre d'élément vivantes dans le jeu
     * 
     * @return le nombre d'élément vivant 
     */
    public int getNbVivant()
    {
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

    /**
     * methode pour vider la grille
     * 
     * vide entierement  la grille
     */
    @Override
    public void vider() {
        for (int i = 0; i < this.nbLigne; i++) {
            for (int j = 0; j < this.nbColonne; j++) {
                this.grille[i][j]=new Human(i+j);
                if (this.grille[i][j].getEtat()==true){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nbVivants=0;
        this.fireChangement();
    }

    /**
     * creer une naissance
     * @param i n° de la ligne
     * @param j n° de la colonne
     * 
     * creer une naissance aux bonnes coordonées
     */
    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
            this.nbVivants+=1;
        }

        

    }


    /**
     * tue une licence
     * @param i n° de la ligne
     * @param j n° de la colonne
     * 
     * tue la cellule aux bonnes coordonées
     */
    public void mort(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==true){
            this.grille[i][j].setEtat();
            this.nbVivants-=1;
        }

        

    }

    /**
     * creer une naissance aléatoire
     * 
     * @param n le nombre d'éléments à faire naitre 
     */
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
        this.fireChangement();

    }

    /**
     * Transforme une grille en arbre
     * 
     * @param x n° de ligne de la ligne de départ
     * @param y n° de ligne de la colonne de départ
     * @param taille taille de la grille
     * 
     * @return l'arbre crée
     */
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

    /**
     * Transforme un arbre en grille
     * 
     * @param x n° de ligne de la ligne de départ
     * @param y n° de ligne de la colonne de départ
     * @param taille taille de la grille
     * 
     * @return la grille crée
     */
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


    /**
     *Fait evoluer la gille à son prochait etat
     */@Override
    public void coup()
    {

        Noeud arbre= grilleToNoeud(0,0,this.nbLigne);
        Noeud arbremodif =arbre.coupHashLife();
        viderGrille();
        noeudToGrille(arbremodif,0,0,this.nbLigne);

        this.fireChangement();
    }

        /**
     * Ajout d'un Ecouteur dans la liste des ecouteurs
     * 
     * @param e un ecouteur
     */
    @Override
    public void ajoutEcouteur(EcouteurModele e){
        this.ecouteurs.add(e);
    }

    /**
     * Retrait d'un Ecouteur dans la liste des ecouteurs 
     * 
     * @param e un ecouteur
     */
    @Override
    public void retraitEcouteur(EcouteurModele e){
        this.ecouteurs.remove(e);
    }

    /**
     * Prévuiens tout les ecouteurs qui écoutent le jeu que le jeu à changer
     * et qu'il faut se mettre à jour 
     */
    protected void fireChangement(){
        for(projet.util.EcouteurModele e : this.ecouteurs){
            e.modeleMisAJour(this);
        }
    }
}