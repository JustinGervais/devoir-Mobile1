/**
 * Entrée du programme.
 *
 * @author Justin Gervais
 */

void main() {
    Elf elf = new Elf(15, 14, 13, 12, 10, 8);
    WoodElf woodElf = new WoodElf(15, 14, 13, 12, 10, 8);
    HighElf highElf = new HighElf(15, 14, 13, 12, 10, 8);
    Affichage afficher = new Affichage();

    afficher.Afficher(elf);
    afficher.Afficher(woodElf);
    afficher.Afficher(highElf);

}
