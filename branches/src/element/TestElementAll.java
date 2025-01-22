package element;

public class TestElementAll{

    public void testGetEtat(){
        System.out.println("Début test getEtat");
        Element test = new Element("test", 0, 0);
        assert test.getEtat() == false : "Erreur dans getEtat : mauvaise initialisation";
    }


    public static void main(String[] args){
        //exécuter avec java -cp build/ -ea element.testElementAll 

        System.out.println("Début des tests");
        testElementAll test = new testElementAll();
        test.testGetEtat();
    }
}