package iut.sae.algo.sobriete.etu78;

public class TasDeSable {

    public static int[][] effondrer(int bac[][]) {


        boolean estModifier = true;
        int limiteHaut = 0;
        int limiteBas = bac.length -1, limiteDroite = bac[0].length-1;

        while (estModifier){
            estModifier = false;

            int futurHaut = bac.length;
            for(int i = limiteHaut; i <= limiteBas; i++){


                for(int j = 0; j <= limiteDroite; j++){

                    boolean aBouge = false;
                    
                    if( i > 0 && (bac[i][j] - bac[i-1][j]) >= 2){ // Haut
                        bac[i][j]--;
                        bac[i-1][j]++;
                        estModifier = true;
                        aBouge=true;

                    }
                     if(j+1< bac[i].length && (bac[i][j] - bac[i][j+1]) >= 2){ // Droite
                        bac[i][j]--;
                        bac[i][j+1]++;
                        estModifier = true;
                        aBouge=true;

                    }
                     if(i+1 < bac.length && (bac[i][j] - bac[i+1][j]) >= 2){ // Bas
                        bac[i][j]--;
                        bac[i+1][j]++;
                        estModifier = true;
                        aBouge=true;

                    }
                     if(j > 0 && (bac[i][j] - bac[i][j-1]) >= 2){ // Gauche
                        bac[i][j]--;
                        bac[i][j-1]++;
                        estModifier = true;
                        aBouge=true;
                    }
                    if (aBouge && i < futurHaut) {
                        futurHaut = i;
                    }
                }  
            }
            if(estModifier){
                limiteHaut = futurHaut - 1;
                if (limiteHaut < 0) {
                    limiteHaut = 0;
                }
            }
        }

        return bac;
    }
}
