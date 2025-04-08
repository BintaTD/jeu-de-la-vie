package projet.util;

/**
 * Interface pour les class qui se faire suivre par des écouteurs.
 * Permet à la class qui implémente cette interface de laisser des écouteurs s'abonner ou se désabonner à elle.
 * En étant abonné, chaque changement de la class informera les écouteurs.
 * Cette interface fait partie de la structure <b>MVC</b>.
 */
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
