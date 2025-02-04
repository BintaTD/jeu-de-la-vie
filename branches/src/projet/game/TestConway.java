
package projet.game;

import projet.rules.Regles;

public class TestConway {

    int [] naissance={2,3};
    int [] vivant={4,5,6};
    int [] mort={0,1,7,8};
    Regles r = new Regles(naissance,vivant,mort);
    Grille g = new Grille(10, 10);
    Conway test = new Conway(r, 0, 10, 10);



    public void testCoup(){

        /*System.out.println("Grille vide \n");
        test.viderGrille();
        test.afficherGrille();
        System.out.println("Coup executé \n");
        test.Coup();
        test.afficherGrille();*/

        test.viderGrille();
        
        for(int i=0; i < 5; i++){
            int l= (int)(Math.random() * 100);
            test.switchElement(l);
        }

        
        System.out.println("Grille remplie \n");
        test.afficherGrille();
        System.out.println("Coup executé \n");
        test.Coup();
        test.afficherGrille();


    }

    public static void main(String[] args) {

        TestConway a =new TestConway();
        a.testCoup();
    }
    
}