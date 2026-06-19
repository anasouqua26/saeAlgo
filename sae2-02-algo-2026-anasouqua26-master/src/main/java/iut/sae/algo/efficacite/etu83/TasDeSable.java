package iut.sae.algo.efficacite.etu83;

public class TasDeSable {

    public static int[][] effondrer(int bac[][]) {

        int lig = bac.length;
        int col = bac[0].length;

        // O(N**2) dans le pire des cas
        boolean[][] aVisiter = new boolean[lig][col];
        for (int i = 0; i < lig; i++)
            for (int j = 0; j < col; j++)
                if (bac[i][j] > 0)
                    aVisiter[i][j] = true;

        boolean tas = true;
        while (tas) {
            tas = false;

            // O(k*N**2) dans le pire des cas, k étant le nombre d'effondrement
            for (int i = 0; i < lig; i++) {
                for (int j = 0; j < col; j++) {

                    if (aVisiter[i][j]) {

                        if (i - 1 >= 0 && bac[i][j] - bac[i - 1][j] > 1) {
                            bac[i - 1][j]++;
                            bac[i][j]--;
                            aVisiter[i - 1][j] = true;
                            tas = true;
                        }

                        if (j + 1 < col && bac[i][j] - bac[i][j + 1] > 1) {
                            bac[i][j + 1]++;
                            bac[i][j]--;
                            aVisiter[i][j + 1] = true;
                            tas = true;
                        }

                        if (i + 1 < lig && bac[i][j] - bac[i + 1][j] > 1) {
                            bac[i + 1][j]++;
                            bac[i][j]--;
                            aVisiter[i + 1][j] = true;
                            tas = true;
                        }

                        if (j - 1 >= 0 && bac[i][j] - bac[i][j - 1] > 1) {
                            bac[i][j - 1]++;
                            bac[i][j]--;
                            aVisiter[i][j - 1] = true;
                            tas = true;
                        }
                    }
                }
            }
        }

        return bac;
    }
}
