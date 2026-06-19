package iut.sae.algo.efficacite.etu57;

public class TasDeSable {
    // Complexité temporelle approximative : O(H * L * T)
    //  - H = hauteur du bac, L = largeur du bac
    //  - T = nombre total de déplacements de grains jusqu'à stabilisation
    public static int[][] effondrer(int[][] bac) {
        // Sécurité tableau vide
        if (bac == null || bac.length == 0)
            return bac;

        boolean estFinit = false;
        int hauteur = bac.length;
        int largeur = bac[0].length;

        // Ordre des voisins : Haut, Droite, Bas, Gauche
        int[] dLigne = { -1, 0, 1, 0 };
        int[] dColonne = { 0, 1, 0, -1 };
        
        while (!estFinit) {
            estFinit = true; 
            
            for (int ligne = 0; ligne < hauteur; ligne++) {
                for (int colonne = 0; colonne < largeur; colonne++) {
                    
                    if (bac[ligne][colonne] > 1) {
                        int val = bac[ligne][colonne];
                        
                        for (int i = 0; i < 4; i++) {
                            int voisinL = ligne + dLigne[i];
                            int voisinC = colonne + dColonne[i];
                            
                            // Vérification des limites de la grille
                            if (voisinL >= 0 && voisinL < hauteur && voisinC >= 0 && voisinC < largeur) {
                                
                                if (val - bac[voisinL][voisinC] >= 2) {
                                    bac[ligne][colonne]--;
                                    bac[voisinL][voisinC]++;
                                    val--; // Reste synchro pour le prochain voisin
                                    estFinit = false; 
                                }
                            }
                        }
                    }
                }
            }
        }
        return bac;
    }
}
