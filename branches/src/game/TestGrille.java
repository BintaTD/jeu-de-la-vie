package game;

public class TestGrille{

    public void testConstructor(){
        Grille grille = new Grille(50,50);
        assert grille.getNbLigne()==50 : "Erreur dans le constructeur : mauvaise initialisation des lignes";
        assert grille.getNbColonne()==50 : "Erreur dans le constructeur : mauvaise initialisation des colonnes";
        assert grille.getElement()==null : "Erreur dans le constructeur : grille mal initialisée";
    }

    public void testGetCoordonnee(){
        Grille grille = new Grille(50,50);
        int [] coord = grille.getCoordonnee(12);
        assert coord[0]==0 && coord[1]==12 : "Erreur dans getCoordonnee";
    }

    /*public void testNbVoisins(){
        Grille grille = new Grille(50,50);
        int [] coord = grille.getCoordonnee(12);
        assert coord[0]==0 && coord[1]==12 : "Erreur dans getCoordonnee";
    }*/
    
}