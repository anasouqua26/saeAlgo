package iut.sae.algo.simplicite.etu69;

public class TasDeSable {

    public static int[][] effondrer(int[][] bac) {
        int ligne = bac.length;
        if (ligne == 0) {
            return bac;
        }

        int colonne = bac[0].length;

        boolean change = true;
        while (change) {
            change = false;

            for (int i = 0; i < ligne; i++) {
                for (int j = 0; j < colonne; j++) {
                    if (traiterCellule(bac, i, j, ligne, colonne)) {
                        change = true;
                    }
                }
            }
        }

        return bac;
    }

    public static boolean traiterCellule(int[][] bac, int i, int j,
                                         int ligne, int colonne) {

        boolean change = false;
        int v = bac[i][j];

        // Haut
        if (estDansGrille(i - 1, j, ligne, colonne)
                && Coule(v, bac[i - 1][j])) {

            bac[i][j]--;
            bac[i - 1][j]++;
            v--;
            change = true;
        }

        // Droite
        if (estDansGrille(i, j + 1, ligne, colonne)
                && Coule(v, bac[i][j + 1])) {

            bac[i][j]--;
            bac[i][j + 1]++;
            v--;
            change = true;
        }

        // Bas
        if (estDansGrille(i + 1, j, ligne, colonne)
                && Coule(v, bac[i + 1][j])) {

            bac[i][j]--;
            bac[i + 1][j]++;
            v--;
            change = true;
        }

        // Gauche
        if (estDansGrille(i, j - 1, ligne, colonne)
                && Coule(v, bac[i][j - 1])) {

            bac[i][j]--;
            bac[i][j - 1]++;
            v--;
            change = true;
        }

        return change;
    }

    public static boolean Coule(int valeurCellule, int valeurVoisin) {
        return valeurCellule - valeurVoisin >= 2;
    }

    public static boolean estDansGrille(int i, int j,
                                        int ligne, int colonne) {
        return i >= 0 && i < ligne
                && j >= 0 && j < colonne;
    }
}
