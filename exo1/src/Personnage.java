/**
 * Classe Personnage.
 *
 * @author Justin Gervais
 */

public abstract class Personnage {
    /** Force du personnage. */
    private int force;
    /** Intelligence du personnage. */
    private int intelligence;
    /** Sagesse du personnage. */
    private int sagesse;
    /** Dexterite du personnage. */
    private int dexterite;
    /** Constitution du personnage. */
    private int constitution;
    /** Charisme du personnage. */
    private int charisme;

    /**
     * Constructeur de la classe Personnage.
     *
     * @param force la force du personnage
     * @param intelligence l'intelligence du personnage
     * @param sagesse la sagesse du personnage
     * @param dexterite la dexterite du personnage
     * @param constitution la constitution du personnage
     * @param charisme le charisme du personnage
     */
    public Personnage(int force, int intelligence, int sagesse, int dexterite, int constitution, int charisme) {
        this.force = force;
        this.intelligence = intelligence;
        this.sagesse = sagesse;
        this.dexterite = dexterite;
        this.constitution = constitution;
        this.charisme = charisme;
    }

    public int getForce() {
        return force;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getSagesse() {
        return sagesse;
    }

    public int getDexterite() {
        return dexterite;
    }

    public int getConstitution() {
        return constitution;
    }

    public int getCharisme() {
        return charisme;
    }
}
