/**
 * Classe Affichage.
 *
 * @author Justin Gervais
 */

public class Affichage {

    /**
     * Constructeur de la classe Affichage.
     */

    public Affichage() {

    }

    /**
     * Méthode qui affiche la fiche d'un personnage.
     *
     * @param perso Une instance d'un personnage
     */

    public void Afficher(Personnage perso) {

        System.out.println("----------" + perso.getClass().getName() + "----------");
        System.out.println("Force : " + perso.getForce());
        System.out.println("Intelligence : " + perso.getIntelligence());
        System.out.println("Sagesse : " + perso.getSagesse());
        System.out.println("Dexterite : " + perso.getDexterite());
        System.out.println("Constitution : " + perso.getConstitution());
        System.out.println("Charisme : " + perso.getCharisme());
    }
}
