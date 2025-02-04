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

<<<<<<< HEAD
    public boolean contient(int[] liste, int n)
=======
    private boolean contient(int[] liste, int n)
>>>>>>> 5c3cb60182006fe69b2c151c65014c0f9c38a598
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

    public int evolution(int voisins)
    {
        if(contient(naissance,voisins))
        {/*Si le nombre de voisins est propice a une naissance */
            return 1;
        }

        if(contient(mort,voisins))
        {/*Si le nombre de voisins est propice a une mort */
            return 2;
        }
        
        /*Sinon rien */
        return 0;
    }
}