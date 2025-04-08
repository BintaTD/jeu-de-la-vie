package projet.test;

import java.awt.Color;
import java.lang.reflect.Constructor;
import projet.element.*;

public class TestElementAll{

    public void testGetEtat(){
        System.out.println("Début test getEtat de Element");
        Element test = new Element(Color.BLUE, 0);
        assert test.getEtat() == false : "Erreur dans getEtat : mauvaise initialisation";
    }

    public void tesPosition(){
        System.out.println("Début test getPosition de Element");
        for (int i=0; i < 50; i++){
            Element test = new Element (Color.BLUE, i);
            assert test.getPosition() == i : "Erreur sur getPosition";
        }
    }

    public void testSetEtat(){
        System.out.println("Début test setEtat de Element");
        for (int i=0; i<50; i++){
            boolean var = false;
            Element test = new Element(null, 0);
            assert var == test.getEtat() : "Erreur avant le setEtat de Element";
            test.setEtat();
            assert !var == test.getEtat() : "Erreur après le setEtat de Element";
        }
    }

    public void testEquals(){
        System.out.println("Début test equals de Element");
        int j = 0;
        for (int i=0; i<50; i++){
            Element test1 = new Element(null, i);
            Element test2 = new Element(null, j);
            assert test1.equals(test2) == true : "Erreur sur equals de Element";
            j++;
        }
    }

    public void testHashCode(){
        System.out.println("Début test hashCode de Element");
        int j = 0;
        for (int i=0; i<50; i++){
            Element test1 = new Element(null, i);
            Element test2 = new Element(null, j);
            assert test1.hashCode() == test2.hashCode() : "Erreur sur hashCode de Element";
            j++;
        }
    }
/*
    public void testCreation(String c){
        try{

            System.out.println(Class.forName(c));
            
            Class<Human> test = (Class<Human>) Class.forName(c);
            

            Constructor<Human> cons = test.getConstructor(new Class[]{
                int.class });

            Human ins = cons.newInstance(new Object[] {
                1});
            
                System.out.println("ok");

        }
        catch(Exception e){
            System.out.println("echec");
        }
        
    }
*/
    public static void main(String[] args){
        //exécuter avec java -cp build/ -ea element.testElementAll 

        System.out.println("Début des tests de Element");
        TestElementAll test = new TestElementAll();
        test.testGetEtat();
        test.tesPosition();
        test.testSetEtat();
        test.testEquals();
        test.testHashCode();

        //System.out.println("Tout les tests sont ok");
        //System.out.println(Class.forName("projet.element.Human"));

        //test.testCreation("projet.element.Human");




    }
}
