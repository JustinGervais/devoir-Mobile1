/**
 * Classe Elf.
 *
 * @author Justin Gervais
 */

public class Elf extends Personnage {
    /**
     * Constructeur de la classe Elf.
     *
     * @param force la force de l'elf
     * @param intelligence l'intelligence de l'elf
     * @param sagesse la sagesse de l'elf
     * @param dexterite la dexterite de l'elf
     * @param constitution la constitution de l'elf
     * @param charisme le charisme de l'elf
     */
    public Elf(int force, int intelligence, int sagesse, int dexterite, int constitution, int charisme) {
        super(force, intelligence, sagesse, dexterite + 2, constitution, charisme);
    }
}
