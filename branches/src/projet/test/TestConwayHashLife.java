
package projet.test;

import projet.rules.Regles;
import projet.element.Element;
import projet.game.ConwayHashLife;


public class TestConwayHashLife {

    int [] naissance={2,3};
    int [] vivant={4,5,6};
    int [] mort={0,1,7,8};
    Regles r = new Regles(naissance,vivant,mort);
    
    ConwayHashLife test = new ConwayHashLife(r, 0, 8, 8);


    public void testNaissance(){

        System.out.println("Début test Naissance");

        test.viderGrille();

        test.afficherGrille();
        test.naissance(1, 1);
        test.naissance(7, 1);
        test.naissance(1, 7);
        test.naissance(7, 7);
        

        test.afficherGrille();

        assert test.getGrille()[1][1].getEtat()==true : "Erreur Naissance test 1";
        assert test.getGrille()[7][1].getEtat()==true : "Erreur Naissance test 2";
        assert test.getGrille()[1][7].getEtat()==true : "Erreur Naissance test 3";
        assert test.getGrille()[7][7].getEtat()==true : "Erreur Naissance test 4";

        System.out.println("test Naissance carré");
        
        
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

        

        test.afficherGrille();
        System.out.println("test NaissanceAlea carré");
    }


    public void testCoup(){

        /*System.out.println("Grille vide \n");
        test.viderGrille();
        test.afficherGrille();
        System.out.println("Coup executé \n");
        test.Coup();
        test.afficherGrille();

        test.viderGrille();
        
        for(int i=0; i < 100; i++){
            int l= (int)(Math.random() * 16*16);
            test.switchElement(l);
        }*/
        
        test.viderGrille();

        test.switchElement(1);
        test.switchElement(5);
        test.switchElement(18);
        test.switchElement(15);
        test.switchElement(20);
        
        test.switchElement(50);
        test.switchElement(51);
        test.switchElement(52);

       
        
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