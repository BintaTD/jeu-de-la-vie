package element;

public class TestElementAll{

    public void testGetEtat(){
        System.out.println("Début test getEtat de Element");
        Element test = new Element("test", 0);
        assert test.getEtat() == false : "Erreur dans getEtat : mauvaise initialisation";
    }

    public void tesPosition(){
        System.out.println("Début test getPosition de Element");
        for (int i=0; i < 50; i++){
            Element test = new Element ("test", i);
            assert test.getPosition() == i : "Erreur sur getPosition";
        }
    }

    public static void main(String[] args){
        //exécuter avec java -cp build/ -ea element.testElementAll 

        System.out.println("Début des tests");
        TestElementAll test = new TestElementAll();
        test.testGetEtat();
        test.tesPosition();
    }
}