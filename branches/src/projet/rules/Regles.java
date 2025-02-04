package projet.rules;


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
    public boolean contient(int[] liste, int n)
>>>>>>> cefc27b (patch problème de merge avec les package)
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