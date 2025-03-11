package projet.util;

public interface ModeleEcoutable {
    
    /**
     * Ajout d'un Ecouteur dans la liste des ecouteurs
     * 
     * @param e un ecouteur
     */
    void ajoutEcouteur(EcouteurModele e);

    /**
     * Retrait d'un Ecouteur dans la liste des ecouteurs 
     * 
     * @param e un ecouteur
     */
    void retraitEcouteur(EcouteurModele e);
}
