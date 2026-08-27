/**
 * Classe High Elf.
 *
 * @author Justin Gervais
 */

public class HighElf extends Elf {

    /**
     * Constructeur de la classe HighElf.
     *
     * @param force la force du high elf
     * @param intelligence l'intelligence du high elf
     * @param sagesse la sagesse du high elf
     * @param dexterite la dexterite du high elf
     * @param constitution la constitution du high elf
     * @param charisme le charisme du high elf
     */
    public HighElf(int force, int intelligence, int sagesse, int dexterite, int constitution, int charisme) {
        super(force, intelligence + 1, sagesse, dexterite, constitution, charisme);
    }
}
