package iut.sae.algo.simplicite.etu81;

public class TasDeSable {
    /**
     * Secoue le bac à sable jusqu'à ce qu'il 
     * ne soit plus possible de le secouer
     * 
     * @param bac Le tableau à deux dimensions représentant le tas de sable
     * @return Le tableau après un effrondrement total
     */
    public static int[][] effondrer(int bac[][]) {
        while (secousse(bac)) {
        }
        return bac;
    }

    /**
     * Parcourt l'intégralité du bac pour déclencher l'effondrement 
     * du sable pour chaque cellule.
     * 
     * @param bac Le tableau à deux dimensions représentant le tas de sable
     * @return renvoie si le tas de sable a été secouer
     */
    public static boolean secousse(int bac[][]){
        boolean finie = false;
        for (int i = 0 ; i < bac.length ; i ++){
            for (int j = 0 ; j < bac[i].length; j ++){
                if (tomber(i, j, bac)){
                    finie = true;
                }
            }
        }    
        return finie;
    }

    /**
     * Fonction qui vérifie si les côté d'un point sont disponibles
     * 
     * @param x indice de la ligne
     * @param y indice de la colonne
     * @param bac matrice représentant le bac à sable
     * @return renvoie la true si la les indices sont compris dans la matrice
     **/
    public static boolean sideAvailable(int x, int y, int[][] bac){
        return ( ( x < bac.length  && x >= 0 ) && ( y < bac[0].length && y >= 0 ) ) ;
    }

    /**
     * Compare la hauteur de sable entre une cellule centrale et une cellule voisine.
     * Si la différence est strictement supérieure à 1, un grain de sable 
     * est déplacé du centre vers le voisin
     * 
     * @param i Indice de ligne de la cellule centrale
     * @param j Indice de colonne de la cellule centrale
     * @param x Indice de ligne de la cellule voisine
     * @param y Indice de colonne de la cellule voisine
     * @param bac Le tableau de sable modifié lors du transfert
     * @return renvoie s'il y'a une difference entre les deux cellules
     */
    public static boolean different(int i, int j, int x, int y, int[][] bac ){
        int centre = bac[i][j];
        int side = bac[x][y]; 
        if (centre - side  > 1){
            bac[x][y] ++;
            bac[i][j] --;
            return true;
        }
        return false;
    }

    /**
     * Fonction qui tente de faire tomber 
     * le sable sur les côtés disponibles
     * 
     * @param x indice de la ligne
     * @param y indice de la colonne
     * @param bac matrice représentant le bac à sable
     * @return renvoie la true si la les indices sont compris dans la matrice
     **/
    public static boolean tomber(int x, int y, int[][] bac){
        boolean res = false;

        //O(4)
        if (sideAvailable(x - 1, y, bac) && different(x, y, x - 1, y, bac)){
            res = true;
        } 
        if (sideAvailable(x, y + 1, bac) && different(x, y, x, y + 1, bac)){
            res = true;
        }
        if (sideAvailable(x + 1, y, bac) && different(x, y, x + 1, y, bac)) {
            res = true;
        }
        if (sideAvailable(x, y - 1, bac) && different(x, y, x, y - 1, bac)) {
            res = true;
        }

        return res;
    }
}
