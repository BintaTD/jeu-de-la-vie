package projet.game;
import projet.rules.Regles;

public class Conway extends Grille{


    private Regles regles;
    private int nb_vivants;



    public Conway (Regles regles, int nb_vivants , int nb_ligne,int nb_colonne )
    {/*Accesseurs */
        super(nb_ligne,nb_colonne);
        this.regles=regles;
        this.nb_vivants=nb_vivants;
    }



    public int GetNbVivant()
    {/*Retourne le nombre de Cases vivantes */
        return this.nb_vivants;
    }

    


    public void Coup()
    {/*Fait evoluer la gille à son prochait etat */

        Grille copieGrille=copy();

        int c=0;

        for (int i = 0; i < nb_ligne; i++) {
            for (int j = 0; j < nb_colonne; j++) {
                int nb_voisins=nbVoisins(i,j);
                int futurEtat=this.regles.evolution(nb_voisins);

                boolean etatActuel =getElement(c).getEtat();

                if (futurEtat == 1 && !etatActuel ){
                    System.out.println("naissance de la case " + (c) +" qui a "+ nb_voisins+ " voisins");
                    copieGrille.switchElement(c);
                }

                if (futurEtat == 2 && etatActuel ){
                    System.out.println("mort de la case " + (c)+" qui a "+ nb_voisins+ " voisins");
                    copieGrille.switchElement(c);
                }

                c++;
            }
        }

        this.grille=copieGrille.getGrille();

    }

    /*public void jouer(int g){
        if(g%5==0){
            grille.Margolus(g);
        }
        else{
            grille.coup();
        }
    }*/
}