

package projet.game;



public class Noeud{

    private int niveau;
    private boolean vivant;
    private Noeud no, ne, so ,se;

    
    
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

    /**
     * retourne le noeud Nord ouest
     * 
     * @return  le noeud nord ouest
     */
    public Noeud getNo(){
        return this.no;
    }

    /**
     * retourne le noeud Nord est
     * 
     * @return  le noeud nord est
     */
    public Noeud getNe(){
        return this.ne;
    }


    /**
     * retourne le noeud Sud ouest
     * 
     * @return  le noeud Sud ouest
     */
    public Noeud getSo(){
        return this.so;
    }


    /**
     * retourne le noeud Sud est
     * 
     * @return  le noeud Sud est
     */
    public Noeud getSe(){
        return this.se;
    }

    /**
     * Retourne le niveau du noeud
     * 
     * @return  le niveau du noeud
     */
    public int getNiveau(){
        return this.niveau;
    }

    /**
     * Retourne l'etat d'une cellule
     * 
     * @return  l'etat d'une cellule
     */
    public boolean getVivant(){
        return this.vivant;
    }


    /**
     * retourne True si l'arbre est vide False sinon
     * 
     * @return  True si l'arbre est vide
     */
    public boolean estVide(){

        if (this.niveau == 0){
            return !vivant;
        }

        return ne.estVide() && no.estVide() && so.estVide() && se.estVide() ;
    }


    /**
     * retourne Le nombre de de vivants de l'arbre
     * 
     * @return  Le nombre de de vivants de l'arbre
     */
    public int nbVivants(){

        if (this.niveau == 0){
            if (this.vivant){
                return 1;
            }
            return 0;
        }

        return ne.nbVivants() + no.nbVivants() + so.nbVivants() + se.nbVivants() ;
    }

    /**
     * methode pour faire evoluer l'arbre
     * 
     * fait évoluer l'arbre
     */
    public Noeud evolution(){
        
        if (this.niveau == 2){
            if (estVide()){
                return this;
            }
            else{
                Noeud res= petitNoeud();
                voirNoeud(res);
                return res;
            }
                
        }
        else{
            
            Noeud NNordOuest=this.no.evolution();
            Noeud NNord=combine(this.no.ne,this.ne.no,this.no.se,this.ne.so).evolution();
            Noeud NNordEst=this.ne.evolution();
            
            
            Noeud NOuest=combine(this.no.so, this.no.se, this.so.no, this.so.ne).evolution();
            Noeud NCentre= this.centre().evolution();
            Noeud NEst=combine(this.ne.so, this.ne.se, this.se.no, this.se.ne).evolution();

            Noeud NSudOuest=this.so.evolution();
            Noeud NSud=combine(this.so.ne,this.se.no,this.so.se,this.se.so).evolution();
            Noeud NSudEst=this.se.evolution();
        

            Noeud NNordOuestFinal = combine(NNordOuest.getNo(), NNord.getNo(), NOuest.getNo(), NCentre.getNo());
            Noeud NNordEstFinal = combine(NNordEst.getNo(), NNordEst.getNe(), NEst.getNo(), NEst.getNe());
            Noeud NSudOuestFinal = combine(NSudOuest.getNo(), NSud.getNo(), NSudOuest.getSo(), NSud.getSe());
            Noeud NSudEstFinal = NSudEst;

            
            
            Noeud res= combine(
                NNordOuestFinal,
                NNordEstFinal,
                NSudOuestFinal,
                NSudEstFinal);



            return res;

            
        }



    }


    
    /**
     * methode pour faire evoluer un arbre de niveau 2
     * 
     * fait évoluer un arbre de niveau 2
     */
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

    


    voirGrille(miniGrille,4,4);


    // Calculer la prochaine génération pour la zone centrale 4x4
    boolean[][] nextGen = new boolean[4][4];
    int l =0;
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j <4; j++) {
            int voisins = nbVoisins(miniGrille, i, j);
            boolean etat = miniGrille[i][j];

         
            // Appliquer les règles de Conoay

            System.out.println("la case "+ i +","+j+" a " + voisins+ " voisins ");

            if (etat && (voisins == 2 || voisins == 3)) {
                nextGen[i][j] = true ;
                l++;
                
            } else if (voisins == 3){
                nextGen[i][j] = true ;
                l++;
            }
            else{
                nextGen[i][j] = false ;
            }
            
        }
        
    }

    voirGrille(nextGen,4,4);

    Noeud res = new Noeud(
        new Noeud(new Noeud(nextGen[0][0]), new Noeud(nextGen[0][1]),
        new Noeud(nextGen[1][0]), new Noeud(nextGen[1][1])),

        new Noeud(new Noeud(nextGen[0][2]), new Noeud(nextGen[0][3]),
        new Noeud(nextGen[1][2]), new Noeud(nextGen[1][3])),

        new Noeud(new Noeud(nextGen[2][0]), new Noeud(nextGen[2][1]),
        new Noeud(nextGen[3][0]), new Noeud(nextGen[3][1])),

        new Noeud(new Noeud(nextGen[2][2]), new Noeud(nextGen[2][3]),
        new Noeud(nextGen[3][2]), new Noeud(nextGen[3][3]))
    );

    
 
    // Retourner le nouveau noeud avec les états mis à jour
    return res;
    }
 


    

    /**
     * Compte le nombre de voisins vivants d'une cellule
     * 
     * @param grid grille de booleens
     * @param x numéro de la ligne 
     * @param y numéro de la colonne
     * 
     * 
     * @return le nombre de voisins 
     */
    public int nbVoisins(boolean[][] grid, int x, int y) {
        
        int count = 0;
        for (int dx = -1; dx <= 1; dx++) {

            for (int dy = -1; dy <= 1; dy++) {

                if (dx == 0 && dy == 0) continue; // Ignorer la cellule elle-même

                else{
                    if (!((x+dx<0)||(x+dx>=4)||(y+dy<0)||(y+dy>=4))) {

                        if (grid[x + dx][y + dy]){
    
                            count++;
                        }
                    }

                }
                
                
            }
        }
        return count;
    }

    /**
     * retourne le centre de l'arbre
     * 
     * @return  le centre de l'arbre
     */
    public Noeud centre(){
        return new Noeud(this.no.getSe(), this.ne.getSo(), this.so.getNe(), this.se.getNo());
    }

    /**
     * Crée un noeud a partir de quatres autres noeuds
     * 
     * @param a un noeud
     * @param b un noeud
     * @param c un noeud
     * @param d un noeud
     * 
     * @return  le noeud crée
     */
    public Noeud combine(Noeud a, Noeud b,Noeud c, Noeud d){
        return new Noeud(a, b, c, d);
    }




   

    /**
     * Compte le nombre de voisins vivants d'une cellule
     * 
     * @param grid grille de booleens
     * @param x nombre de ligne 
     * @param y nombre de colonne
     * 
     * 
     * affiche la grille
     */
    public void voirGrille(boolean [][] grille,int nbLigne,int nbColonne){
        for (int i = 0; i < nbLigne; i++) {
            for (int j = 0; j < nbColonne; j++) {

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


