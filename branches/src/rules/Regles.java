package rules;


public class Regles{


    private int[] naissance;
    private int[] vivant;
    private int[] mort;

    public Regles(int[] naissance, int[] vivant, int[] mort)
    {
        this.naissance = naissance;
        this.vivant = vivant;
        this.mort = mort;
    }

    public int[] GetNaissance()
    {
        return this.naissance();
    }

    public int[] GetVivant()
    {
        return this.vivant();
    }

    public int[] GetMort()
    {
        return this.mort();
    }

    private boolean contient(int[] liste, int n)
    {/*Fonction pour regarder si un  */
        for(int i=0;i<liste.length;i++)
        {
            if (liste[i]==n)
            {
                return true;
            }
        }
        return false;
    }

    public int evolution(int voisins)
    {
        if(contient(naissance,voisins))
        {
            return 1;
        }

        if(contient(mort,voisins))
        {
            return 2;
        }

        return 0;
    }
}