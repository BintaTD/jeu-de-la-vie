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
    private int nb_vivants;

    private List<EcouteurModele> ecouteurs;

    public Conway (Regles regles, int nb_vivants , int nb_ligne,int nb_colonne )
    {/*Accesseurs */
        super(nb_ligne,nb_colonne);
        this.regles=regles;
        this.nb_vivants=nb_vivants;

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

    /**
     * Vide l'intégraliter du jeu 
     * Met tout les Elements à mort 
     */
    @Override
    public void vider() {
        for (int i = 0; i < this.nb_ligne; i++) {
            for (int j = 0; j < this.nb_colonne; j++) {
                if (this.grille[i][j].getEtat()==true){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nb_vivants=0;
        this.fireChangement();
    }

    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
        }

        this.nb_vivants+=1;
        this.fireChangement();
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


    public void coup()
    {/*Fait evoluer la gille à son prochain etat */

        Grille copieGrille=this.copy();

        int c=0;

        for (int i = 0; i < this.nb_ligne; i++) {
            for (int j = 0; j < this.nb_colonne; j++) {
                int nb_voisins=copieGrille.nbVoisins(i,j);
                boolean etatActuel =copieGrille.getElement(c).getEtat();
                System.out.println("cellule " + (c) + " avec " +(nb_voisins) +"voisins et d'état = " +(etatActuel));
                int futurEtat=this.regles.evolution(nb_voisins, etatActuel);

                if (futurEtat == 1){
                    System.out.println("naissance de la case " + (c) +" qui a "+ nb_voisins+ " voisins");
                    this.switchElement(c);
                    this.nb_vivants+=1;
                    
                }

                else if (futurEtat == 2){
                    System.out.println("mort de la case " + (c)+" qui a "+ nb_voisins+ " voisins");
                    this.switchElement(c);
                    this.nb_vivants-=1;
                }

                c++;
            }
        }

        //this.grille=copieGrille.getGrille();
        this.fireChangement();
    }

    @Override
    public Jeu copyJeu(){
        Conway copy = new Conway(this.regles, this.nb_vivants, super.getNbLigne(), super.getNbColonne());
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