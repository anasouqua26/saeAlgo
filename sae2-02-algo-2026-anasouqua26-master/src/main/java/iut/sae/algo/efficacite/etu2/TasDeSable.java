package iut.sae.algo.efficacite.etu2;

// Version EFFICACITÉ - Optimisée pour la performance
public class TasDeSable {
    
    // Effondre le tas en limitant les itérations à la hauteur max
    // Complexité: O(n*m*h) où h = hauteur max, n = lignes, m = colonnes
    public static int[][] effondrer(int bac[][]) {
        if (bac == null) return null;
        
        int lignes = bac.length;
        int colonnes = bac[0].length;
        int hauteurMax = trouverHauteurMax(bac);  // O(n*m)
        
        // Itérer jusqu'à stabilisation - O(h * n * m)
        for (int niveau = 0; niveau < hauteurMax; niveau++) {
            boolean changement = false;
            for (int i = 0; i < lignes; i++) {
                for (int j = 0; j < colonnes; j++) {
                    changement |= transfererSable(bac, i, j, lignes, colonnes);
                }
            }
            if (!changement) break;
        }
        
        return bac;
    }
    
    // Transfère le sable vers les 4 voisins
    // Complexité: O(1) - 4 comparaisons et transfers
    private static boolean transfererSable(int[][] bac, int i, int j, int lignes, int colonnes) {
        boolean changement = false;
        // Haut
        if (i > 0 && bac[i][j] - bac[i-1][j] > 1) {
            bac[i][j]--;
            bac[i-1][j]++;
            changement = true;
        }
        // Droite
        if (j < colonnes - 1 && bac[i][j] - bac[i][j+1] > 1) {
            bac[i][j]--;
            bac[i][j+1]++;
            changement = true;
        }
        // Bas
        if (i < lignes - 1 && bac[i][j] - bac[i+1][j] > 1) {
            bac[i][j]--;
            bac[i+1][j]++;
            changement = true;
        }
        // Gauche
        if (j > 0 && bac[i][j] - bac[i][j-1] > 1) {
            bac[i][j]--;
            bac[i][j-1]++;
            changement = true;
        }
        
        return changement;
    }
    
    // Trouve le max du tas
    // Complexité: O(n*m)
    private static int trouverHauteurMax(int[][] bac) {
        int max = 0;
        for (int[] ligne : bac) {
            for (int valeur : ligne) {
                if (valeur > max) max = valeur;
            }
        }
        return max;
    }
}
