package iut.sae.algo.sobriete.etu93;

public class TasDeSable {

    /**
     * Simule l'effondrement d'un tas de sable (modèle d'Abelian Sandpile).
     *
     * Optimisations mémoire :
     *  - Pas de boolean[][] inQueue : le marqueur "en file" est encodé
     *    en négatif directement dans etat[i][j] (etat < 0 => en file).
     *    On économise un tableau N×N de booléens.
     *  - File implémentée comme un tableau circulaire d'int primitifs
     *    (indices aplatis i*colonnes+j), sans boxing Integer ni allocation
     *    de nœuds internes comme dans ArrayDeque<Integer>.
     *    Taille maximale théorique = N*M (chaque cellule au plus une fois).
     *  - Traitement par batch (fois = |valeur| / 4) : distribution groupée.
     *
     * Convention d'encodage dans etat[][] :
     *   etat[i][j] >= 0  : valeur réelle, cellule absente de la file
     *   etat[i][j] <  0  : cellule présente dans la file,
     *                       valeur réelle = -etat[i][j]
     *
     * @param bac le tableau 2D représentant l'état initial du tas
     * @return le tableau 2D représentant l'état stable après effondrement
     */
    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return bac;
        }

        int lignes   = bac.length;
        int colonnes = bac[0].length;

        // Copie de l'état initial
        int[][] etat = new int[lignes][colonnes];
        for (int i = 0; i < lignes; i++) {
            System.arraycopy(bac[i], 0, etat[i], 0, colonnes);
        }

        // File circulaire d'int primitifs (indices aplatis)
        // Capacité max = nombre total de cellules (chaque cellule au plus une fois)
        int capacite = lignes * colonnes;
        int[] file   = new int[capacite];
        int tete = 0, queue = 0, taille = 0;

        // Initialisation : enfile les cellules instables
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (etat[i][j] >= 4) {
                    etat[i][j] = -etat[i][j];          // marquage "en file"
                    file[queue] = i * colonnes + j;
                    queue = (queue + 1) % capacite;
                    taille++;
                }
            }
        }

        // Directions : haut, bas, gauche, droite
        int[] di = {-1, 1,  0, 0};
        int[] dj = { 0, 0, -1, 1};

        while (taille > 0) {
            int idx = file[tete];
            tete = (tete + 1) % capacite;
            taille--;

            int i = idx / colonnes;
            int j = idx % colonnes;

            // Décodage : la valeur réelle est le négatif de ce qui est stocké
            int valeur = -etat[i][j];
            etat[i][j] = valeur % 4;              // résidu (>= 0, hors file)

            int fois = valeur / 4;

            // Propagation aux 4 voisins
            for (int d = 0; d < 4; d++) {
                int ni = i + di[d];
                int nj = j + dj[d];
                if (ni >= 0 && ni < lignes && nj >= 0 && nj < colonnes) {
                    int voisin = etat[ni][nj];
                    if (voisin < 0) {
                        // Déjà en file : on ajoute directement au négatif
                        etat[ni][nj] = voisin - fois;
                    } else {
                        etat[ni][nj] = voisin + fois;
                        if (etat[ni][nj] >= 4) {
                            // Devient instable : on enfile et on marque
                            etat[ni][nj] = -etat[ni][nj];
                            file[queue] = ni * colonnes + nj;
                            queue = (queue + 1) % capacite;
                            taille++;
                        }
                    }
                }
            }

            // Si le résidu est encore instable, on réenfile
            if (etat[i][j] >= 4) {
                etat[i][j] = -etat[i][j];
                file[queue] = idx;
                queue = (queue + 1) % capacite;
                taille++;
            }
        }

        return etat;
    }
}
