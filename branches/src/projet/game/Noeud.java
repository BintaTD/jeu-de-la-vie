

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

    public Noeud evolution(){
        System.out.println("je suis au niveau "+ this.niveau );

        if (this.niveau == 2){
            if (estVide()){
                return this;
            }
            else{
                Noeud res= petitNoeud();
                res.voirNoeud();
                return res;
            }
                
        }
        else{

            Noeud NNordOuest=this.no.centre();
            Noeud NNord=combine(this.no.ne,this.ne.no,this.no.se,this.ne.so).centre();
            Noeud NNordEst=this.ne.centre();
            
            
            Noeud NOuest=combine(this.no.so, this.no.se, this.so.no, this.so.ne).centre();
            Noeud NCentre= this.centre().centre();
            Noeud NEst=combine(this.ne.so, this.ne.se, this.se.no, this.se.ne).centre();

            Noeud NSudOuest=this.so.centre();
            Noeud NSud=combine(this.so.ne,this.se.no,this.so.se,this.se.so).centre();
            Noeud NSudEst=this.se.centre();




            /* 
            Noeud resultatNSudOuest= NNordOuest.evolution();
            Noeud resultatNSud= NSud.evolution();
            Noeud resultatNSudEst= NSudEst.evolution();

            Noeud resultatNOuest= NOuest.evolution();
            Noeud resultatNCentre= NCentre.evolution();
            Noeud resultatNEst= NEst.evolution();

            Noeud resultatNNordOuest= NNordEst.evolution();
            Noeud resultatNNord= NNord.evolution();
            Noeud resultatNNordEst= NNordEst.evolution();*/
            
            
            Noeud res= new Noeud(
                new Noeud(NNordOuest,NNord,NOuest,NCentre).evolution(),
                new Noeud(NNord,NNordEst,NCentre,NEst).evolution(),
                new Noeud(NOuest,NCentre,NSudOuest,NSud).evolution(),
                new Noeud(NCentre,NEst,NSud,NSudEst).evolution());

            
            System.out.println("je passe");

            return res;
    


            
        }



    }



    /* 
    public Noeud newGen(){

        System.out.println("Nouveau tour");
        if (this.resultat != null){
            return resultat;
        }

        System.out.println("je suis au niveau "+ this.niveau );

        if (this.niveau == 2){
            if (estVide()){
                return this;
            }
            else{
                return petitNoeud();
            }
                
        }

        

        

        Noeud n00 = this.no;
        Noeud n01 = this.ne;
        Noeud n10 = this.so;
        Noeud n11 = this.se;

        Noeud res= new Noeud(
            n00.newGen(),
            n01.newGen(),
            n10.newGen(),
            n11.newGen()
        );

        this.resultat= res;

        return this.resultat;



    }
*/

    public Noeud petitNoeud() {
    // Construire un tableau 4x4 avec l'état actuel des cellules
    boolean[][] miniGrille = new boolean[4][4];
 
    // Remplir le tableau à partir du quadtree (niveau 2)
    System.out.println("Je fais une mini grille");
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
 
    // Calculer la prochaine génération pour la zone centrale 4x4
    boolean[][] nextGen = new boolean[4][4];
    int l =0;
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j <4; j++) {
            int voisins = nbVoisins(miniGrille, i, j);
            boolean etat = miniGrille[i][j];

            System.out.println("la cellule [" +i + " "+ j +"] a "+ voisins +  " voisins \n");
         
            // Appliquer les règles de Conoay
            if (etat && (voisins == 2 || voisins == 3)) {
                nextGen[i][j] = true ;
                System.out.println( l+"  la cellule [" +i + " "+ j +"] nait \n");
                l++;
                
            } else if (voisins == 3){
                nextGen[i][j] = true ;
                System.out.println(l+"  la cellule [" +i + " "+ j +"] nait \n");
                l++;
            }
            else{
                nextGen[i][j] = false ;
            }
            
            voirGrille(nextGen, 4, 4);
        }
        
    }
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
 


    // Compte le nombre de voisins vivants d'une cellule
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

    public Noeud centre(){
        return new Noeud(this.no.getSe(), this.ne.getSo(), this.so.getNe(), this.se.getNo());
    }

    public Noeud combine(Noeud a, Noeud b,Noeud c, Noeud d){
        return new Noeud(a, b, c, d);
    }



    public void coupHashLife(){
        // V1 Voué a rajouter une fontionalité de generation
        evolution();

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

    public void voirNoeud(){

        

        

        
            
        }
        

}


