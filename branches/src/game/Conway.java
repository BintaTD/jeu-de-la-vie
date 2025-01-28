package game;
import rules.Regles;

public class Conway extends Grille{


    private Regles regles;
    private int nb_vivants;



    public Conway (Regles regles, int nb_vivants )
    {/*Accesseurs */
        this.regles=regles;
        this.nb_vivants=nb_vivants;
    }



    public int GetNbVivant()
    {/*Retourne le nombre de Cases vivantes */
        return this.nb_vivants;
    }



    public void Coup(Grille grille)
    {/*Fait evoluer la gille à son prochait etat */

        Grille copie_grille=grille.copy();

        for(int i=0;i<(grille.this.nb_ligne*grille.this.nb_colonne);i++)
        {
            /*On calcule le Nombre de voisins de la case */
            int voisins=grille.nb_voisins(i);

            /*Et on en deduit son futur état */
            int futur_etat=regles.evolution(voisins);



            if(futur_etat > 0)
            {/*De toute façon il n'y a que deux etat donc le fait que la case doit mourrir ou naitre n'a pas d'importance */
                copie_grille.getcase(i).setEtat();
            }

        }

        grille = copie_grille;

    }
}