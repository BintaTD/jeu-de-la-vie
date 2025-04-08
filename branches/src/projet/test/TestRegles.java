package projet.test;

import java.util.*;
import projet.rules.Regles;

public class TestRegles {
    
    int [] naissance={2,3};
    int [] vivant={4,5,6};
    int [] mort={0,1,7,8};

    public void testAccesseurs(){
        Regles r = new Regles(naissance,vivant,mort);
        assert r.GetNaissance() == naissance : "Erreur dans le constructeur : mauvaise initialisation des naissnces";
        assert r.GetVivant() == vivant : "Erreur dans le constructeur : mauvaise initialisation des vivants";
        assert r.GetMort() == mort : "Erreur dans le constructeur : mauvaise initialisation des morts";
    }

    public void testContient(){
        Regles r = new Regles(naissance,vivant,mort);
        int [] l1 = {1,2,3,45,8};
        
        assert r.contient(l1,8)==true:"Erreur dans contient :Test 1";
        
        assert r.contient(l1,89)==true:"Erreur dans contient :Test 2";
        
        assert r.contient(l1,45)==true:"Erreur dans contient :Test 3";

        int[] l4 = {1,2,3,45,8};
        
        assert r.contient(l4,158)==false:"Erreur dans contient :Test 4";
    }

    public void testEvolution(){
        Regles r = new Regles(naissance,vivant,mort);

        assert r.evolution(0, true )==2:"Erreur dans evolution :Test 1";
        assert r.evolution(1, true)==2:"Erreur dans evolution :Test 2";
        assert r.evolution(2, false )==1:"Erreur dans evolution :Test 3";
        assert r.evolution(3, false )==1:"Erreur dans evolution :Test 4";
        assert r.evolution(4, true)==0:"Erreur dans evolution :Test 5";
        assert r.evolution(5, true )==0:"Erreur dans evolution :Test 6";
        assert r.evolution(6, true )==0:"Erreur dans evolution :Test 7";
        assert r.evolution(7, true )==2:"Erreur dans evolution :Test 8";
        assert r.evolution(8, true)==2:"Erreur dans evolution :Test 9";
        
    }

    public static void main(String[] args) {
        TestRegles t = new TestRegles();
        t.testAccesseurs();
        t.testContient();
        t.testEvolution();
        System.out.println("Carré");
    }
}
