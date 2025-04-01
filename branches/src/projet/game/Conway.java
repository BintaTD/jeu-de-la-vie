package projet.game;
import projet.element.Element;
import projet.element.Human;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import projet.rules.Regles;
import projet.util.*;



public class Conway extends Grille implements Jeu{

    private static final int VERSION = 1;

    private Regles regles;
    private int nbVivants;

    private List<EcouteurModele> ecouteurs;

    public Conway (Regles regles, int nbVivants , int nbLigne,int nbColonne )
    {/*Accesseurs */
        super(nbLigne,nbColonne);
        this.regles=regles;
        this.nbVivants=nbVivants;

        this.ecouteurs = new ArrayList<EcouteurModele>();
    }


    public int getVersion(){
        return Conway.VERSION;
    }

    /**
     * Retourne le nombre d'élément vivantes dans le jeu
     * 
     * @return le nombre d'élément vivant 
     */
    @Override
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
     * Vide l'intégraliter du jeu 
     * Met tout les Elements à mort 
     */
    @Override
    public void vider() {
        for (int i = 0; i < this.nbLigne; i++) {
            for (int j = 0; j < this.nbColonne; j++) {
                if (this.grille[i][j].getEtat()==true){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nbVivants=0;
        this.fireChangement();
    }

    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
        }

        this.nbVivants+=1;
        this.fireChangement();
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


    public void coup()
    {/*Fait evoluer la gille à son prochain etat */

        Grille copieGrille=this.copy();

        int c=0;

        for (int i = 0; i < this.nbLigne; i++) {
            for (int j = 0; j < this.nbColonne; j++) {
                int nbVoisins=copieGrille.nbVoisins(i,j);
                boolean etatActuel =copieGrille.getElement(c).getEtat();
                int futurEtat=this.regles.evolution(nbVoisins, etatActuel);

                if (futurEtat == 1){
                    this.switchElement(c);
                    this.nbVivants+=1;
                    
                }

                else if (futurEtat == 2){
                    this.switchElement(c);
                    this.nbVivants-=1;
                }

                c++;
            }
        }

        //this.grille=copieGrille.getGrille();
        this.fireChangement();
    }

    @Override
    public Jeu copyJeu(){
        Conway copy = new Conway(this.regles, this.nbVivants, super.getNbLigne(), super.getNbColonne());
        copy.setGrille(this.copy().getGrille());
        return copy;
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