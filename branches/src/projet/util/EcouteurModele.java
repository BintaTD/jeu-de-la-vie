package projet.util;


/**
 * Interface pour toutes les class qui veulent écouter un modéle.
 * Permet à la classe qui implémente cette interface d'être prévenue dès que le modéle subit un changement.
 * Une fois l'information reçue, la class qui implémente peut se mettre à jour.
 * Cette interface fait partie de la structure <b>MVC</b>.
 */
public interface EcouteurModele {
    
    /**
     * Remise à jour du canvas suite au changement du jeu
     * 
     * @param source la source de la mise à jour
     */
    void modeleMisAJour(Object source);
}
