package projet.rules;
import projet.element.Element;

public class Regles{

    private static int[] NAISSANCE = {3};
    private static int[] VIVANT = {2,3};
    private static int[] MORT = {0,1,4,5,6,7,8};

    private int[] naissance;
    private int[] vivant;
    private int[] mort;

    public Regles(int[] naissance, int[] vivant, int[] mort)
    {
        this.naissance = naissance;
        this.vivant = vivant;
        this.mort = mort;
    }

    public Regles(){
        this(Regles.NAISSANCE, Regles.VIVANT, Regles.MORT);
    }


    public int[] GetNaissance()
    {
        return this.naissance;
    }

    public int[] GetVivant()
    {
        return this.vivant;
    }

    public int[] GetMort()
    {
        return this.mort;
    }

    public boolean contient(int[] liste, int n)
    {/*Fonction pour regarder si un chiffre est dans la liste */
        
        for(int i=0;i<liste.length;i++)
        {
            if (liste[i]==n)
            {
                return true;
            }
        }
        return false;
    }

    /**
     * donne l'évolution de la cellule selon son etat et son nombre de voisins
     * retourne 0 pour aucun changement
     * retourne 1 pour naissance
     * retourne 2 pour mort
     * 
     * @param voisins nb de voisins
     * @param etat etat de la cellule
     * @return type d'évolution
     */
    public int evolution(int voisins, boolean etat)
    {
        if(contient(naissance,voisins) && etat==false)
        {/*Si le nombre de voisins est propice a une naissance */
            return 1;
        }

        if(contient(mort,voisins) && etat == true)
        {/*Si le nombre de voisins est propice a une mort */
            return 2;
        }
        
        /*Sinon rien */
        return 0;
    }
   
}