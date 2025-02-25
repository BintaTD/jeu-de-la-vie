

package projet.game;

import org.w3c.dom.Noeud;

public class Noeud{

    private int niveau;
    public boolean vivant;
    private Noeud no, ne, so ,se;

    private Noeud resultat ;
    
    //Constructeur pour les feuilles
    
    public Noeud(boolean vivant){

        this.niveau = 0;
        this.vivant = vivant;
        this.no = this.ne = this.se = this.so = null;

    }

    //Constructeur pour les Noeuds
    public Noeud (Noeud no , Noeud ne , Noeud so , Noeud se){

        this.niveau = no.niveau + 1;
        this.vivant = false ; //Pas utile
        
        this.no = no ;
        this.ne = ne ;
        this.so = so ;
        this.se = se ;
    }

    public boolean estVide(){

        if (this.niveau == 0){
            return !vivant;
        }

        return ne.estVide() && no.estVide() && so.estVide() && se.estVide() ;
    }

    public int nbVivants(){

        if (this.niveau == 0){
            if (this.vivant){
                return 1;
            }
            return 0;
        }

        return ne.nbVivants() + no.nbVivants() + so.nbVivants() + se.nbVivants() ;
    }

    /*public Noeud nouvelleFeuille(boolean vivant){
        return new Noeud(vivant);
    }*/

    public Noeud newGen(){

        if (this.resultat != null){
            return resultat;
        }

        if (this.niveau == 2){
            return petitNoeud();
        }

        Noeud n00 = this.no.centre();
        Noeud n01 = combine(this.no, this.ne).centre();
        Noeud n10 = combine(this.so, this.no).centre();
        Noeud n11 = combine(this.so, this.se).centre();

        Noeud res= new Noeud(
            n00.newGen(),
            n01.newGen(),
            n10.newGen(),
            ne.newGen()
        );

        return res;



    }


    private Noeud computeSmallNoeud() {
    // Construire un tableau 4x4 avec l'état actuel des cellules
    boolean[][] miniGrille = new boolean[4][4];
 
    // Remplir le tableau à partir du quadtree (niveau 2)

    //Ligne 1
    miniGrille[0][0] = this.no.no.alive; miniGrille[0][1] = this.no.ne.alive; miniGrille[0][2] = this.ne.no.alive; miniGrille[0][3] = this.ne.ne.alive;
    //Ligne 2
    miniGrille[1][0] = this.no.so.alive; miniGrille[1][1] = this.no.se.alive; miniGrille[1][2] = this.ne.so.alive; miniGrille[1][3] = this.ne.se.alive;
    //Ligne 3
    miniGrille[2][0] = this.so.no.alive; miniGrille[2][1] = this.so.ne.alive; miniGrille[2][2] = this.se.no.alive; miniGrille[2][3] = this.se.ne.alive;
    //Ligne 4
    miniGrille[3][0] = this.so.so.alive; miniGrille[3][1] = this.so.se.alive; miniGrille[3][2] = this.se.so.alive; miniGrille[3][3] = this.se.se.alive;
 
    // Calculer la prochaine génération pour la zone centrale 2x2
    boolean[][] nextGen = new boolean[2][2];
 
    for (int i = 1; i <= 2; i++) {
        for (int j = 1; j <= 2; j++) {
            int voisins = nbVoisins(miniGrille, i, j);
            boolean etat = miniGrille[i][j];
 
            // Appliquer les règles de Conoay
            if (etat) {
                nextGen[i - 1][j - 1] = (voisins == 2 || voisins == 3);
            } else {
                nextGen[i - 1][j - 1] = (voisins == 3);
            }
        }
    }
 
    // Retourner le nouveau noeud avec les états mis à jour
    return new Noeud(
        new Noeud(nextGen[0][0]), new Noeud(nextGen[0][1]),
        new Noeud(nextGen[1][0]), new Noeud(nextGen[1][1])
    );
    }
 
    // Compte le nombre de voisins vivants d'une cellule
    private int nbVoisins(boolean[][] grid, int x, int y) {
        int count = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue; // Ignorer la cellule elle-même
                if (grid[x + dx][y + dy]) count++;
            }
        }
        return count;
    }

    public Noeud centre(){
        return Noeud(this.no.se, this.ne.so, this.so.ne, this.se.no);
    }

    public Noeud combine(Noeud a, Noeud b){
        return new Noeud(a.ne, b.no, a.se, b.so);
    }



    public coupHashLife(){
        // V1 Voué a rajouter une fontionalité de generation
        newGen();
    }

}


