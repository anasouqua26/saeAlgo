package iut.sae.algo.efficacite.etu27;

public class TasDeSable {

    // on garde dans des variables pour pas les recalculer a chaque fois
    public static int[][] effondrer(int[][] bac) {

        int nbLignes = bac.length;
        
        if (nbLignes == 0){
            return bac;
        } 

        int nbCols = bac[0].length;

        boolean Bouge = true;

        while (Bouge) {
            Bouge = false;

            for (int i = 0; i < nbLignes; i++) {
                for (int j = 0; j < nbCols; j++) {

                    if (bac[i][j] > 0) {
                        // on lit la valeur une seulee fois
                        int val = bac[i][j];

                        // haut
                        if (i > 0 && val - bac[i-1][j] > 1) {
                            bac[i][j] = bac[i][j] - 1;
                            bac[i-1][j] = bac[i-1][j] + 1;
                            val = val - 1;
                            Bouge = true;
                        }
                        // droite
                        if (j < nbCols - 1 && val - bac[i][j+1] > 1) {
                            bac[i][j] = bac[i][j] - 1;
                            bac[i][j+1] = bac[i][j+1] + 1;
                            val = val - 1;
                            Bouge = true;
                        }
                        // bas
                        if (i < nbLignes - 1 && val - bac[i+1][j] > 1) {
                            bac[i][j] = bac[i][j] - 1;
                            bac[i+1][j] = bac[i+1][j] + 1;
                            val = val - 1;
                            Bouge = true;
                        }
                        // gauche 
                        if (j > 0 && val - bac[i][j-1] > 1) {
                            bac[i][j] = bac[i][j] - 1;
                            bac[i][j-1] = bac[i][j-1] + 1;
                            val = val - 1;
                            Bouge = true;
                        }
                    }
                }
            }
        }

        return bac;
    }
}
