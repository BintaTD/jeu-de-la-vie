
package projet.game;

import projet.rules.Regles;
import projet.element.Element;


import projet.element.Element;


public class TestConwayHashLife {

    int [] naissance={2,3};
    int [] vivant={4,5,6};
    int [] mort={0,1,7,8};
    Regles r = new Regles(naissance,vivant,mort);
    
    ConwayHashLife test = new ConwayHashLife(r, 0, 1024, 1024);


    public void testNaissance(){

        System.out.println("Début test Naissance");

        test.viderGrille();

        test.afficherGrille();
        test.naissance(1, 1);
        test.naissance(8, 1);
        test.naissance(1, 8);
        test.naissance(8, 8);
        System.out.println("=============================");

        test.afficherGrille();

        assert test.grille[1][1].getEtat()==true : "Erreur Naissance test 1";
        assert test.grille[8][1].getEtat()==true : "Erreur Naissance test 2";
        assert test.grille[1][8].getEtat()==true : "Erreur Naissance test 3";
        assert test.grille[8][8].getEtat()==true : "Erreur Naissance test 4";

        System.out.println("test Naissance carré");
        System.out.println("=============================");
        System.out.println("=============================");
    }

    public void testNaissanceAlea(){

        System.out.println("Début test NaissanceAlea");

        test.viderGrille();

        test.naissanceAleatoire(5);

        assert test.getNbVivant()==5:"Erreur NaissanceAlea test 1";

        test.naissanceAleatoire(5);

        assert test.getNbVivant()==10:"Erreur NaissanceAlea test 2";

        test.naissanceAleatoire(50);

        assert test.getNbVivant()==60:"Erreur NaissanceAlea test 3";

        System.out.println("=============================");

        test.afficherGrille();
        System.out.println("test NaissanceAlea carré");
    }


    public void testCoup(){

        /*System.out.println("Grille vide \n");
        test.viderGrille();
        test.afficherGrille();
        System.out.println("Coup executé \n");
        test.Coup();
        test.afficherGrille();*/

        test.viderGrille();
        
        /*for(int i=0; i < 5; i++){
            int l= (int)(Math.random() * 16);
            test.switchElement(l);
        }
        */

        test.naissance(1, 1);
        test.naissance(1, 2);
        test.naissance(1, 3);
        
        System.out.println("Grille remplie \n");
        test.afficherGrille();
        System.out.println("Coup executé \n");
        test.coup();
        System.out.println("Voici la grille finale \n");
        test.afficherGrille();


    }

    public static void main(String[] args) {

        TestConwayHashLife a =new TestConwayHashLife();
        //a.testNaissance();
        //a.testNaissanceAlea();
        
        a.testCoup();
    }
    
}