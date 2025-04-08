package projet.test;

public class TestLancement {

    public static void main(String[] args) {
        System.out.println("Lancement des tests.");
        
        // Element 
        System.out.println("Début des tests de Element");
        TestElementAll testElement = new TestElementAll();
        testElement.testGetEtat();
        testElement.tesPosition();
        testElement.testSetEtat();
        testElement.testEquals();
        testElement.testHashCode();
        System.out.println("Tout les tests de Element sont ok");

        // Regle 
        System.out.println("Début des tests de Regle");
        TestRegles testRegle = new TestRegles();
        testRegle.testAccesseurs();
        testRegle.testContient();
        testRegle.testEvolution();
        System.out.println("Tout les tests de Regle sont ok");

        // Grille
        System.out.println("Début des tests de Grille");
        TestGrille testGrille = new TestGrille();
        testGrille.testConstructor();
        testGrille.testGetCoordonnee();
        testGrille.testGetNombre();
        testGrille.testGetElement();
        testGrille.testNbVoisins();
        testGrille.testCopy();
        System.out.println("Tout les tests de Grille sont ok");

        // Conway 
        System.out.println("Début des tests de Conway");
        TestConway testConway = new TestConway();
        testConway.testNaissance();
        testConway.testNaissanceAlea();
        testConway.testCoup();
        System.out.println("Tout les tests de Conway sont ok");

        // HashLife
        System.out.println("Début des tests de Hashlife");
        TestConwayHashLife testHashLife = new TestConwayHashLife();
        testHashLife.testNaissance();
        testHashLife.testNaissanceAlea();
        testHashLife.testCoup();
        System.out.println("Tout les tests de Hashlife sont ok");

        System.out.println("Tout les tests sont ok");






    }
    
}
