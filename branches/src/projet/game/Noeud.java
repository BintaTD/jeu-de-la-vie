

package projet.game;



public class Noeud{

    private int niveau;
    private boolean vivant;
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


    public Noeud getNo(){
        return this.no;
    }

    public Noeud getNe(){
        return this.ne;
    }

    public Noeud getSo(){
        return this.so;
    }

    public Noeud getSe(){
        return this.se;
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

        System.out.println("Nouveau tour");
        if (this.resultat != null){
            return resultat;
        }

        System.out.println("je suis au niveau "+ this.niveau );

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
            n11.newGen()
        );

        this.resultat= res.centre();

        return this.resultat;



    }


    public Noeud petitNoeud() {
    // Construire un tableau 4x4 avec l'état actuel des cellules
    boolean[][] miniGrille = new boolean[4][4];
 
    // Remplir le tableau à partir du quadtree (niveau 2)

    //Ligne 1
    miniGrille[0][0] = this.no.no.vivant; 
    miniGrille[0][1] = this.no.ne.vivant; 
    miniGrille[0][2] = this.ne.no.vivant; 
    miniGrille[0][3] = this.ne.ne.vivant;
    //Ligne 2
    miniGrille[1][0] = this.no.so.vivant; 
    miniGrille[1][1] = this.no.se.vivant; 
    miniGrille[1][2] = this.ne.so.vivant; 
    miniGrille[1][3] = this.ne.se.vivant;
    //Ligne 3
    miniGrille[2][0] = this.so.no.vivant; 
    miniGrille[2][1] = this.so.ne.vivant; 
    miniGrille[2][2] = this.se.no.vivant; 
    miniGrille[2][3] = this.se.ne.vivant;
    //Ligne 4
    miniGrille[3][0] = this.so.so.vivant; 
    miniGrille[3][1] = this.so.se.vivant; 
    miniGrille[3][2] = this.se.so.vivant; 
    miniGrille[3][3] = this.se.se.vivant;

    voirGrille(miniGrille, 4, 4);
 
    // Calculer la prochaine génération pour la zone centrale 2x2
    boolean[][] nextGen = new boolean[2][2];
 
    for (int i = 1; i < 3; i++) {
        for (int j = 1; j <3; j++) {
            int voisins = nbVoisins(miniGrille, i, j);
            boolean etat = miniGrille[i][j];

            System.out.println("la cellule [" +i + " "+ j +"] a "+ voisins +  " voisins \n");
            System.out.println("la cellule [" +i + " "+ j +"] est " + etat +  "\n");

            // Appliquer les règles de Conoay
            if (etat && (voisins == 2 || voisins == 3)) {
                nextGen[i-1][j-1] = true ;
                
            } else if (voisins == 3){
                nextGen[i-1][j-1] = true ;
            }
            
            voirGrille(nextGen, 2, 2);
        }
        
    }
    Noeud res = new Noeud(
        new Noeud(nextGen[0][0]), new Noeud(nextGen[0][1]),
        new Noeud(nextGen[1][0]), new Noeud(nextGen[1][1])
    );

    
 
    // Retourner le nouveau noeud avec les états mis à jour
    return res;
    }
 
    // Compte le nombre de voisins vivants d'une cellule
    public int nbVoisins(boolean[][] grid, int x, int y) {
        
        int count = 0;
        for (int dx = -1; dx <= 1; dx++) {

            for (int dy = -1; dy <= 1; dy++) {

                if (dx == 0 && dy == 0) continue; // Ignorer la cellule elle-même

                else{
                    if (!((x+dx<0)||(x+dx>4)||(y+dy<0)||(y+dy>4))) {

                        if (grid[x + dx][y + dy]){
    
                            count++;
                        }
                    }
                }
                
                
            }
        }
        return count;
    }

    public Noeud centre(){
        return new Noeud(this.no.getSe(), this.ne.getSo(), this.so.getNe(), this.se.getNo());
    }

    public Noeud combine(Noeud a, Noeud b){
        return new Noeud(a.ne, b.no, a.se, b.so);
    }



    public void coupHashLife(){
        // V1 Voué a rajouter une fontionalité de generation
        newGen();
    }


    public void voirGrille(boolean [][] grille,int nb_ligne,int nb_colonne){
        for (int i = 0; i < nb_ligne; i++) {
            for (int j = 0; j < nb_colonne; j++) {

                if (grille[i][j]){
                    System.out.print("H ");
                }
                else{
                    System.out.print("0 ");
                }
                    
            }
            System.out.println();
        }
    }

}


