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
    private int nbVivant;
    private boolean alterner = false;
    private List<EcouteurModele> ecouteurs;

    public Conway (Regles regles, int nbVivant , int nbLigne,int nbColonne )
    {/*Accesseurs */
        super(nbLigne,nbColonne);
        this.regles=regles;
        this.nbVivant=nbVivant;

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
        return this.nbVivant;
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
        this.nbVivant=this.nbColonne*this.nbLigne;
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
        this.nbVivant=0;
        this.fireChangement();
    }

    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
        }

        this.nbVivant+=1;
        this.fireChangement();
    }

    public void naissanceAleatoire(int n){

        int i=0;
        Random rand = new Random();


        while (i<n) {
            int case_aleatoire= rand.nextInt(this.nbColonne*this.nbLigne);
            int[] coor=getCoordonnee(case_aleatoire);
            int l= coor[0];
            int c=coor[1];
            
            while (this.grille[l][c].getEtat()) {
                case_aleatoire= rand.nextInt(this.nbColonne*this.nbLigne);

                coor=getCoordonnee(case_aleatoire);
                l=coor[0];
                c=coor[1];
            }

            naissance(l, c);
            i++;
        }

    }


<<<<<<< HEAD
<<<<<<< HEAD
    public void coup()
    {/*Fait evoluer la gille à son prochain etat */
=======
    /*public void coup()
    {/*Fait evoluer la gille à son prochait etat 
>>>>>>> margolus
=======
    /*public void coup()
    {/*Fait evoluer la gille à son prochait etat 
>>>>>>> margolus

        Grille copieGrille=this.copy();

        int c=0;

<<<<<<< HEAD
<<<<<<< HEAD
        for (int i = 0; i < this.nb_ligne; i++) {
            for (int j = 0; j < this.nb_colonne; j++) {
                int nb_voisins=copieGrille.nbVoisins(i,j);
                boolean etatActuel =copieGrille.getElement(c).getEtat();
                System.out.println("cellule " + (c) + " avec " +(nb_voisins) +"voisins et d'état = " +(etatActuel));
                int futurEtat=this.regles.evolution(nb_voisins, etatActuel);
=======
=======
>>>>>>> margolus
        for (int i = 0; i < this.nbLigne; i++) {
            for (int j = 0; j < this.nbColonne; j++) {
                int nb_voisins=nbVoisins(i,j);
                int futurEtat=this.regles.evolution(nb_voisins);
>>>>>>> margolus

                if (futurEtat == 1){
                    System.out.println("naissance de la case " + (c) +" qui a "+ nb_voisins+ " voisins");
<<<<<<< HEAD
<<<<<<< HEAD
                    this.switchElement(c);
                    this.nb_vivants+=1;
=======
                    copieGrille.switchElement(c);
                    this.nbVivant+=1;
>>>>>>> margolus
=======
                    copieGrille.switchElement(c);
                    this.nbVivant+=1;
>>>>>>> margolus
                    
                }

                else if (futurEtat == 2){
                    System.out.println("mort de la case " + (c)+" qui a "+ nb_voisins+ " voisins");
<<<<<<< HEAD
<<<<<<< HEAD
                    this.switchElement(c);
                    this.nb_vivants-=1;
=======
                    copieGrille.switchElement(c);
                    this.nbVivant-=1;
>>>>>>> margolus
=======
                    copieGrille.switchElement(c);
                    this.nbVivant-=1;
>>>>>>> margolus
                }

                c++;
            }
        }

        //this.grille=copieGrille.getGrille();
        this.fireChangement();
    }*/

    @Override
    public Jeu copyJeu(){
        Conway copy = new Conway(this.regles, this.nbVivant, super.getNbLigne(), super.getNbColonne());
        copy.setGrille(this.copy().getGrille());
        return copy;
    }

    public void margolus(){
        Grille margolus = copy();
        int debut=alterner ? 1 : 0;
        for(int i = debut ; i<nbLigne-1; i+=2){
            for(int j=debut; j<nbColonne-1; j+=2){
                boolean[] etats={
                    grille[i][j].getEtat(),
                    grille[i][j+1].getEtat(),
                    grille[i+1][j].getEtat(),
                    grille[i+1][j+1].getEtat()
                };
                int vivant=0;
                for(boolean etat : etats){
                    if(etat){
                        vivant++;
                    }
                }
                boolean[] nouveauxEtats = appliquerReglesMargolus(etats, vivant);
                
                
                nvEtat(margolus.getGrille(),i,j,nouveauxEtats);
            }
        }

        this.grille = margolus.getGrille();
        alterner = !alterner; 
        this.nbVivant = compterVivants();
        this.fireChangement();
    }

        private void nvEtat(Element[][] grille, int i, int j, boolean[] nouveauxEtats){
        if(grille[i][j].getEtat() != nouveauxEtats[0]){
            grille[i][j].setEtat();
        }
        if(grille[i][j+1].getEtat() != nouveauxEtats[1]){
            grille[i][j+1].setEtat();
        }
        if(grille[i+1][j].getEtat() != nouveauxEtats[2]){
            grille[i+1][j].setEtat();
        }
        if(grille[i+1][j+1].getEtat() != nouveauxEtats[3]){
            grille[i+1][j+1].setEtat();
        }
    }

    private boolean[] appliquerReglesMargolus(boolean[] etats, int vivants) {
        boolean[] nouveauxEtats = new boolean[4];
        
        Random rand=new Random();
        if (vivants == 0 || vivants == 1 ) {

            for(int i=0; i<4; i++){
                nouveauxEtats[i]=false;
            }
        }
        else if(vivants==3){
            for(int i=0; i<4; i++){
                nouveauxEtats[i]=true;
            }
        }
        else if(vivants==4){
            int i=rand.nextInt(4);
            int j=rand.nextInt(4);
            while(i==j){
                j=rand.nextInt(4);
            }
            nouveauxEtats[i]=false;
            nouveauxEtats[j]=false;
        }
        else {
            nouveauxEtats[0] = etats[0] || etats[1];
            nouveauxEtats[1] = etats[1] || etats[2];
            nouveauxEtats[2] = etats[2] || etats[3];
            nouveauxEtats[3] = etats[3] || etats[0];
            
            
        }
        
        return nouveauxEtats;
    }

    private int compterVivants() {
        int count = 0;
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {
                if (grille[i][j].getEtat()) count++;
            }
        }
        return count;
    }

    public void coup() {
        margolus(); 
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