package iut.sae.algo.sobriete.etu81;

public class TasDeSable {

    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return bac;
        }

        final int lig = bac.length;
        final int col = bac[0].length;
        boolean changed = true;

        while (changed) {
            changed = false;

            for (int i = 0; i < lig; i++) {
                for (int j = 0; j < col; j++) {
                    
                    if (bac[i][j] > 1) {

                        if (i > 0 && bac[i][j] - bac[i - 1][j] > 1) {
                            bac[i][j]--;
                            bac[i - 1][j]++;
                            changed = true;
                        }

                        if (j < col - 1 && bac[i][j] - bac[i][j + 1] > 1) {
                            bac[i][j]--;
                            bac[i][j + 1]++;
                            changed = true;
                        }

                        if (i < lig - 1 && bac[i][j] - bac[i + 1][j] > 1) {
                            bac[i][j]--;
                            bac[i + 1][j]++;
                            changed = true;
                        }

                        if (j > 0 && bac[i][j] - bac[i][j - 1] > 1) {
                            bac[i][j]--;
                            bac[i][j - 1]++;
                            changed = true;
                        }
                    }
                }
            }
        }
        return bac;
    }
}
