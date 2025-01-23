package game;

public class TestGrille{

    public void testConstructor(){
        Grille grille = new Grille(50,50);
        assert grille.getNbLigne()==50 : "Erreur dans le constructeur : mauvaise initialisation des lignes";
        assert grille.getNbColonne()==50 : "Erreur dans le constructeur : mauvaise initialisation des colonnes";
        assert grille.getElement(0)==null : "Erreur dans le constructeur : grille mal initialisée";
    }

    public void testGetCoordonnee(){
        Grille grille = new Grille(10,10);
        int [] coord = grille.getCoordonnee(12);
        assert coord[0]==1 && coord[1]==2 : "Erreur dans getCoordonnee";
    }

    public void testGetElement(){
        Grille grille = new Grille(10,10);
        Element element=new element("Cellule",20);
        
        assert grille.getElement(20)==element  : "Erreur dans getElement ou dans SetElement";
    }
    
}