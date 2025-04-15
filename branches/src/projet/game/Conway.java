package projet.game;
import projet.element.Element;
import projet.element.Human;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Flow.Subscriber;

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
        this.naissanceAleatoire(nbVivant);
    }

    /**
     * retourne le nombre de ligne du jeu
     * 
     * @return la version du jeu
     */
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
        for (int i = 0; i < this.getNbLigne(); i++) {
            for (int j = 0; j < this.getNbColonne(); j++) {
                this.grille[i][j]=new Human(i+j);
                if (this.grille[i][j].getEtat()==false){
                    this.grille[i][j].setEtat();
                }
            }
            
        }

        this.nbVivant=this.getNbColonne()*this.getNbLigne();

    }

    /**
     * Vide l'intégraliter du jeu.
     * Met tout les Elements à mort.
     */
    @Override
    public void vider() {
        for (int i = 0; i < this.getNbLigne(); i++) {
            for (int j = 0; j < this.getNbColonne(); j++) {
                if (this.grille[i][j].getEtat()==true){
                    this.grille[i][j].setEtat();
                }
            }
            
        }
        this.nbVivant=0;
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
        }

        this.nbVivant+=1;
       this.fireChangement();
    }

    

    /**
     * creer une naissance aléatoire
     * 
     * creer une naissance aléatoire
     */
    public void naissanceAleatoire(int n){

        //int i=0;
        Random rand = new Random();

        ArrayList<Integer> listePossible = new ArrayList<>();
        for(int i = 0; i < this.nbLigne*this.nbColonne; i++){
            listePossible.add(i);
        }

        for(int j= 0; j < n; j++){
            int pos = rand.nextInt(listePossible.size() -1);
            int caseAleatoire= listePossible.get(pos);
            int[] coor=getCoordonnee(caseAleatoire);
            int l= coor[0];
            int c=coor[1];

            naissance(l, c);
            listePossible.remove(pos);
        }
        this.nbVivant = this.compterVivants();
        this.fireChangement();
    }



    /*Fait evoluer la gille à son prochait etat */
    public void coup()
    {


        Grille copieGrille=this.copy();

        int c=0;

        
            for (int i = 0; i < this.getNbLigne(); i++) {
                for (int j = 0; j < this.getNbColonne(); j++) {

                    int nbVoisins=nbVoisins(i,j);
                    int futurEtat=this.regles.evolution(nbVoisins, this.getElement(this.getNombre(i, j)).getEtat());


                    if (futurEtat == 1){
                        System.out.println("naissance de la case " + (c) +" qui a "+ nbVoisins+ " voisins");

                        copieGrille.switchElement(c);
                        this.nbVivant+=1;
                        
                    }

                    else if (futurEtat == 2){
                        System.out.println("mort de la case " + (c)+" qui a "+ nbVoisins+ " voisins");

                        copieGrille.switchElement(c);
                        this.nbVivant-=1;

                    }

                c++;
            }
        }

        this.grille=copieGrille.getGrille();
        this.fireChangement();
    }
    

    @Override
    public Jeu copyJeu(){

        Conway copy = new Conway(this.regles, this.nbVivant, super.getNbLigne(), super.getNbColonne());


        copy.setGrille(this.copy().getGrille());
        return copy;
    }
    /** methode pour etendre le jeu aux voisinages de margolus
     
     */
    public void margolus(){
        Grille margolus = copy();
        int debut= alterner ? 1 : 0;
        for(int i = debut ; i<this.getNbLigne()-1; i+=2){
            for(int j=debut; j<this.getNbColonne()-1; j+=2){
                //recupere les etats initiaux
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

    /**methode pour appliquer les regles a la grille pour margolus
     * @param etats tableau de boolean qui contient les etats precedents des celules
     * @param vivants le nombre de cellules vivantes dans un bloc 2x2
     * return les nouveaux etats apres transformations
     */
    private boolean[] appliquerReglesMargolus(boolean[] etats, int vivants) {
        boolean[] nouveauxEtats = new boolean[4];
        
        Random rand=new Random();
        //si le nombre de cellule dans un bloc est de 0 ou 1 la celule meure par isolement
        if (vivants == 0 || vivants == 1 ) {

            for(int i=0; i<4; i++){
                nouveauxEtats[i]=false;
            }
        }
        //si le nombre de cellule dans le bloc est de 3, il ya une naissance 
        else if(vivants==3){
            for(int i=0; i<4; i++){
                nouveauxEtats[i]=true;
            }
        }
        //si le nombre de cellule dans un bloc est de 4, on choisit deux cellules aleatoire pour les tuer
        else if(vivants==4){
            int i=rand.nextInt(4);
            int j=rand.nextInt(4);
            while(i==j){
                j=rand.nextInt(4);
            }
            nouveauxEtats[i]=false;
            nouveauxEtats[j]=false;
        }
        //si le nombre de cellule dans le bloc est de 2, la cellule reste vivante ou nait si son voisin direct est vivant
        else {
            nouveauxEtats[0] = etats[0] || etats[1];
            nouveauxEtats[1] = etats[1] || etats[2];
            nouveauxEtats[2] = etats[2] || etats[3];
            nouveauxEtats[3] = etats[3] || etats[0];
            
            
        }
        
        return nouveauxEtats;
    }

    /**la methode modifie la grille en mettant a jour l'etat d'un bloc   dont les coordonnées de la premiere cellule sont passées en parametre
     * @param grille qui est la grille de jeu
     * @param i,j les coordonnées de la cellule
     * @param nouveauxEtats un tableau de boolean qui contient les nouveaux etats du bloc apres application des regles de margolus
     */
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

    /**methode qui compte le nombre de cellule vivante dans la grille */
    private int compterVivants() {
        int count = 0;
        for (int i = 0; i < this.getNbLigne(); i++) {
            for (int j = 0; j < this.getNbColonne(); j++) {
                if (grille[i][j].getEtat()) count++;
            }
        }
        return count;
    }

    /*public void coup() {
        margolus(); 
    }*/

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