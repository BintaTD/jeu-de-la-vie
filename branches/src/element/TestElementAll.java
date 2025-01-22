package element;

public class TestElementAll{

    public void testGetEtat(){
        System.out.println("Début test getEtat");
        Element test = new Element("test", 0, 0);
        assert test.getEtat() == false : "Erreur dans getEtat : mauvaise initialisation";
    }
}