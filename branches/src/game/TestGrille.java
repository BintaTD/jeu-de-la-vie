package game;

public class TestGrille{

    public void testConstructor(){
        Grille grille = new Grille(50,50);
        assert grille.getNbLigne()==50 : "Erreur dans le constructeur : mauvaise initialisation des lignes";
        assert grille.getNbColonne()==50 : "Erreur dans le constructeur : mauvaise initialisation des colonnes";
        assert grille.getElement()==null : "Erreur dans le constructeur : grille mal initialisée";
    }

    
}