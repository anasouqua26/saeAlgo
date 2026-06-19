package iut.sae.algo.efficacite.etu41;

public class TasDeSable {

    public static int[][] effondrer(int bac[][]) {
        boolean sable = false;
        // O(k*l*c) avec k le nb de passage jusqu'a stabilite
        // l le nb de lignes et c le nb de colonnes
        while (!sable) {
            sable = true;
            // O(l*c) avec l le nb de lignes et c le nb de colonnes
            for (int i = 0; i < bac.length; i++) {
                for (int j = 0; j < bac[0].length; j++) {
                    if(bac[i][j] > 1) {
                        if (ecoulerSable(bac, i, j)) {
                        sable = false;
                        }
                    }
                    
                }
            }
        }
        return bac;
    }


    // O(1) Verification que la case existe.
    public static boolean estValide(int[][] grille, int i, int j) {
        if (i > grille.length-1 || j > grille[0].length-1 || i < 0 || j < 0 ) {
            return false;
        }
        return true;
    }

    // O(1) Verification pour haut, droite, bas, et gauche.
    public static boolean ecoulerSable(int[][] grille, int i, int j) {
        boolean ecouler = false;
        int carre = grille[i][j];
        if (estValide(grille, i-1, j) && carre - grille[i-1][j] > 1) {
            grille[i-1][j] += 1;
            carre -= 1;
            ecouler = true;
        }

        if (carre > 1 && estValide(grille, i, j+1) && carre - grille[i][j+1] > 1) {
            grille[i][j+1] += 1;
            carre -= 1;
            ecouler = true;
        }

        if (carre > 1 && estValide(grille, i+1, j) && carre - grille[i+1][j] > 1) {
            grille[i+1][j] += 1;
            carre -= 1;
            ecouler = true;
        }

        if (carre > 1 &&estValide(grille, i, j-1) && carre - grille[i][j-1] > 1) {
            grille[i][j-1] += 1;
            carre -= 1;
            ecouler = true;
        }

        if(ecouler) {
            grille[i][j] = carre;
        }
        return ecouler;
    }
}
