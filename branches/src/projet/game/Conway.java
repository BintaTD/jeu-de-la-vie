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
<<<<<<< HEAD
    private int nbVivants;

    private List<EcouteurModele> ecouteurs;

    public Conway (Regles regles, int nbVivants , int nbLigne,int nbColonne )
    {/*Accesseurs */
        super(nbLigne,nbColonne);
        this.regles=regles;
        this.nbVivants=nbVivants;
=======
    private int nbVivant;
    private boolean alterner = false;
    private List<EcouteurModele> ecouteurs;

    public Conway (Regles regles, int nbVivant , int nbLigne,int nbColonne )
    {/*Accesseurs */
        super(nbLigne,nbColonne);
        this.regles=regles;
        this.nbVivant=nbVivant;
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500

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
<<<<<<< HEAD
        return this.nbVivants;
=======
        return this.nbVivant;
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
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
<<<<<<< HEAD
<<<<<<< HEAD
        this.nbVivants=this.nbColonne*this.nbLigne;
=======
        this.nbVivant=this.nbColonne*this.nbLigne;
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
=======
        this.nbVivant=this.getNbColonne()*this.getNbLigne();
>>>>>>> 76acfacde2bc204e0023271576f65417a749eb4e
    }

    /**
     * Vide l'intégraliter du jeu 
     * Met tout les Elements à mort 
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
<<<<<<< HEAD
        this.nbVivants=0;
=======
        this.nbVivant=0;
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
        this.fireChangement();
    }

    public void naissance(int i,int j){
        
        

        if (this.grille[i][j].getEtat()==false){
            this.grille[i][j].setEtat();
        }

<<<<<<< HEAD
        this.nbVivants+=1;
=======
        this.nbVivant+=1;
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
        this.fireChangement();
    }

    public void naissanceAleatoire(int n){

        int i=0;
        Random rand = new Random();


        while (i<n) {
<<<<<<< HEAD
<<<<<<< HEAD
            int caseAleatoire= rand.nextInt(this.nbColonne*this.nbLigne);
            int[] coor=getCoordonnee(caseAleatoire);
=======
            int case_aleatoire= rand.nextInt(this.nbColonne*this.nbLigne);
=======
            int case_aleatoire= rand.nextInt(this.getNbColonne()*this.getNbLigne());
>>>>>>> 76acfacde2bc204e0023271576f65417a749eb4e
            int[] coor=getCoordonnee(case_aleatoire);
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
            int l= coor[0];
            int c=coor[1];
            
            while (this.grille[l][c].getEtat()) {
<<<<<<< HEAD
<<<<<<< HEAD
                caseAleatoire= rand.nextInt(this.nbColonne*this.nbLigne);
=======
                case_aleatoire= rand.nextInt(this.nbColonne*this.nbLigne);
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
=======
                case_aleatoire= rand.nextInt(this.getNbColonne()*this.getNbLigne());
>>>>>>> 76acfacde2bc204e0023271576f65417a749eb4e

                coor=getCoordonnee(caseAleatoire);
                l=coor[0];
                c=coor[1];
            }

            naissance(l, c);
            i++;
        }

    }




    public void coup()
    {/*Fait evoluer la gille à son prochait etat */


        Grille copieGrille=this.copy();

        int c=0;

<<<<<<< HEAD
<<<<<<< HEAD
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
=======
            for (int i = 0; i < this.nbLigne; i++) {
                for (int j = 0; j < this.nbColonne; j++) {
=======
            for (int i = 0; i < this.getNbLigne(); i++) {
                for (int j = 0; j < this.getNbColonne(); j++) {
>>>>>>> 76acfacde2bc204e0023271576f65417a749eb4e
                    int nbVoisins=nbVoisins(i,j);
                    int futurEtat=this.regles.evolution(nbVoisins, this.getElement(this.getNombre(i, j)).getEtat());


                    if (futurEtat == 1){
                        System.out.println("naissance de la case " + (c) +" qui a "+ nbVoisins+ " voisins");

                        this.switchElement(c);
                        this.nbVivant+=1;
                        
                    }

                    else if (futurEtat == 2){
                        System.out.println("mort de la case " + (c)+" qui a "+ nbVoisins+ " voisins");

                        this.switchElement(c);
                        this.nbVivant-=1;

                    }
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500

                c++;
            }
        }

        this.grille=copieGrille.getGrille();
        this.fireChangement();
    }
    

    @Override
    public Jeu copyJeu(){
<<<<<<< HEAD
        Conway copy = new Conway(this.regles, this.nbVivants, super.getNbLigne(), super.getNbColonne());
=======
        Conway copy = new Conway(this.regles, this.nbVivant, super.getNbLigne(), super.getNbColonne());
>>>>>>> dd0eacdc703a34d51f11f17aade3551b74327500
        copy.setGrille(this.copy().getGrille());
        return copy;
    }
    /** methode pour etendre le jeu aux voisinages de margolus
     
     */
    public void margolus(){
        Grille margolus = copy();
        int debut=alterner ? 1 : 0;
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