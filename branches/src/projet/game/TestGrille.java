package projet.game;
import java.awt.Color;
import projet.element.Element;
import projet.element.Human;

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

    public void testGetNombre(){
        Grille grille = new Grille(10,10);
        int coord = grille.getNombre(1,2);
        assert coord==12 : "Erreur dans getCoordonnee";
    }

    public void testGetElement(){
        Grille grille = new Grille(10,10);
<<<<<<< HEAD
<<<<<<< HEAD
        Element element=new  Human(20);
=======
        Element element=new Element(Color.BLACK,20);
>>>>>>> affichage
=======
        Element element=new Element(Color.BLUE,20);
>>>>>>> 43da21cbdb7e0bc5a60dc5a8d24102eb8015f8f4
        
        assert grille.getElement(20)==element  : "Erreur dans getElement ou dans SetElement";
    }

    public void testNbVoisins(){
        Grille grille = new Grille(5,5);
<<<<<<< HEAD
<<<<<<< HEAD
        Element element=new Human(6);
        Element element1=new Human(7);
        Element element2=new Human(11);
=======
        Element element=new Element(Color.BLACK,6);
        Element element1=new Element(Color.BLACK,7);
        Element element2=new Element(Color.BLACK,11);
>>>>>>> affichage
=======
        Element element=new Element(Color.BLUE,6);
        Element element1=new Element(Color.BLUE,7);
        Element element2=new Element(Color.BLUE,11);
>>>>>>> 43da21cbdb7e0bc5a60dc5a8d24102eb8015f8f4
        int voisin=grille.nbVoisins(2,2);
        assert voisin==3  : "Erreur dans nbVoisins";
    }

    public void testCopy(){
        Grille grille = new Grille(5,5);
<<<<<<< HEAD
<<<<<<< HEAD
        Element element=new Human(6);
=======
        Element element=new Element(Color.BLACK,6);
>>>>>>> affichage
=======
        Element element=new Element(Color.BLUE,6);
>>>>>>> 43da21cbdb7e0bc5a60dc5a8d24102eb8015f8f4
        Grille copie=grille.copy();
        assert copie.getElement(6)==element  : "Erreur dans copy";
        assert copie!=grille : "Ereur dans copy";
    }

    public static void main(String[] args){
        

        System.out.println("Début des tests Grille");
        TestGrille test = new TestGrille();
        test.testConstructor();
        test.testGetCoordonnee();
        test.testGetNombre();
        test.testGetElement();
        test.testNbVoisins();
        test.testCopy();
        System.out.println("All test ok");
        
    }
    
}
