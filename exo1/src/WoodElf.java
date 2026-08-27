/**
 * Classe Wood Elf.
 *
 * @author Justin Gervais
 */

public class WoodElf extends Elf {

    /**
     * Constructeur de la classe WoodElf.
     *
     * @param force la force du wood elf
     * @param intelligence l'intelligence du wood elf
     * @param sagesse la sagesse du wood elf
     * @param dexterite la dexterite du wood elf
     * @param constitution la constitution du wood elf
     * @param charisme le charisme du wood elf
     */
    public WoodElf(int force, int intelligence, int sagesse, int dexterite, int constitution, int charisme) {
        super(force, intelligence, sagesse + 1, dexterite, constitution, charisme);
    }
}
