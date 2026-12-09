
package com.astier;

/**
 * Classe permettant de stocker les 27 pays membres de l'Union européenne.
 */

public class LesPays_U_E {

    // Tableau contenant les 27 objets de type Pays_U_E
    Pays_U_E[] lesPays = new Pays_U_E[27];

    public LesPays_U_E() {

        lesPays[0] = new Pays_U_E("Allemagne", "Berlin", 83491249, 357588, 1958);
        lesPays[1] = new Pays_U_E("Autriche", "Vienne", 9208163, 83879, 1995);
        lesPays[2] = new Pays_U_E("Belgique", "Bruxelles", 11941781, 30689, 1958);
        lesPays[3] = new Pays_U_E("Bulgarie", "Sofia", 6433302, 110994, 2007);
        lesPays[4] = new Pays_U_E("Chypre", "Nicosie", 1370754, 9251, 2004);
        lesPays[5] = new Pays_U_E("Croatie", "Zagreb", 3876200, 56594, 2013);
        lesPays[6] = new Pays_U_E("Danemark", "Copenhague", 6009169, 42925, 1973);
        lesPays[7] = new Pays_U_E("Espagne", "Madrid", 49355143, 505983, 1986);
        lesPays[8] = new Pays_U_E("Estonie", "Tallinn", 1366475, 45339, 2004);
        lesPays[9] = new Pays_U_E("Finlande", "Helsinki", 5646436, 338455, 1995);
        lesPays[10] = new Pays_U_E("France", "Paris", 68720337, 643801, 1958);
        lesPays[11] = new Pays_U_E("Grèce", "Athènes", 10413962, 131957, 1981);
        lesPays[12] = new Pays_U_E("Hongrie", "Budapest", 9514251, 93030, 2004);
        lesPays[13] = new Pays_U_E("Irlande", "Dublin", 5484367, 70273, 1973);
        lesPays[14] = new Pays_U_E("Italie", "Rome", 58915656, 302073, 1958);
        lesPays[15] = new Pays_U_E("Lettonie", "Riga", 1847785, 64589, 2004);
        lesPays[16] = new Pays_U_E("Lituanie", "Vilnius", 2888774, 65300, 2004);
        lesPays[17] = new Pays_U_E("Luxembourg", "Luxembourg", 686970, 2586, 1958);
        lesPays[18] = new Pays_U_E("Malte", "La Valette", 579704, 316, 2004);
        lesPays[19] = new Pays_U_E("Pays-Bas", "Amsterdam", 18087633, 41543, 1958);
        lesPays[20] = new Pays_U_E("Pologne", "Varsovie", 36435861, 312696, 2004);
        lesPays[21] = new Pays_U_E("Portugal", "Lisbonne", 10804871, 92226, 1986);
        lesPays[22] = new Pays_U_E("République tchèque", "Prague", 10886878, 78871, 2004);
        lesPays[23] = new Pays_U_E("Roumanie", "Bucarest", 19020271, 238397, 2007);
        lesPays[24] = new Pays_U_E("Slovaquie", "Bratislava", 5413813, 49035, 2004);
        lesPays[25] = new Pays_U_E("Slovénie", "Ljubljana", 2130986, 20273, 2004);
        lesPays[26] = new Pays_U_E("Suède", "Stockholm", 10596620, 450295, 1995);


    }

    public Pays_U_E [] trierParNom() {
        for (int i = 0; i < lesPays.length - 1 ; i++) {
            boolean flag = true;
            for (int j = 0; j < lesPays.length - 1  - i; j++) {
                if(lesPays[j].getNom().compareToIgnoreCase(lesPays[j + 1].getNom()) > 0) {
                    Pays_U_E buffer = lesPays[j];
                    lesPays[j] = lesPays[j + 1];
                    lesPays[j + 1] = buffer;
                    flag = false;
                }
            }
            if(flag ) {
                break;
            }
        }
        return lesPays;
    }
    public Pays_U_E [] trierParCapitale() {
        for (int i = 0; i < lesPays.length - 1 ; i++) {
            boolean flag = true;
            for (int j = 0; j < lesPays.length - 1  - i; j++) {
                if(lesPays[j].getCapital().compareToIgnoreCase(lesPays[j + 1].getCapital()) > 0) {
                    Pays_U_E buffer = lesPays[j];
                    lesPays[j] = lesPays[j + 1];
                    lesPays[j + 1] = buffer;
                    flag = false;
                }
            }
            if(flag ) {
                break;
            }
        }
        return lesPays;
    }
    public Pays_U_E [] trierParHabitant() {
        for (int i = 0; i < lesPays.length - 1 ; i++) {
            boolean flag = true;
            for (int j = 0; j < lesPays.length - 1  - i; j++) {
                if(lesPays[j].getNhab() > lesPays[j + 1].getNhab()) {
                    Pays_U_E buffer = lesPays[j];
                    lesPays[j] = lesPays[j + 1];
                    lesPays[j + 1] = buffer;
                    flag = false;
                }
            }
            if(flag ) {
                break;
            }
        }
        return lesPays;
    }
    public Pays_U_E [] trierParSuperficie() {
        for (int i = 0; i < lesPays.length - 1 ; i++) {
            boolean flag = true;
            for (int j = 0; j < lesPays.length - 1  - i; j++) {
                if(lesPays[j].getSuperficie() > lesPays[j + 1].getSuperficie()) {
                    Pays_U_E buffer = lesPays[j];
                    lesPays[j] = lesPays[j + 1];
                    lesPays[j + 1] = buffer;
                    flag = false;
                }
            }
            if(flag ) {
                break;
            }
        }
        return lesPays;
    }
    public Pays_U_E [] trierParDensite() {
        for (int i = 0; i < lesPays.length - 1 ; i++) {
            boolean flag = true;
            for (int j = 0; j < lesPays.length - 1  - i; j++) {
                if(lesPays[j].getdensite() > lesPays[j + 1].getdensite()) {
                    Pays_U_E buffer = lesPays[j];
                    lesPays[j] = lesPays[j + 1];
                    lesPays[j + 1] = buffer;
                    flag = false;
                }
            }
            if(flag ) {
                break;
            }
        }
        return lesPays;
    }
    public int SuperficieTotal() {
        int TotalSuperficie = 0;
        for (Pays_U_E Pays: lesPays){
            TotalSuperficie += Pays.getSuperficie();
        }
       return TotalSuperficie;
    }
    public int NbHabitantE_U(){
        int NbHabitantEU = 0;
        for (Pays_U_E Pays: lesPays){
            NbHabitantEU += Pays.getNhab();
        }
        return NbHabitantEU;
    }
    public int NbHabitantkmca(){
        int NbHabitantkm = 0;
        for (Pays_U_E Pays: lesPays){
            NbHabitantkm += Pays.getdensite();
        }
        return NbHabitantkm;
    }
    public Pays_U_E [] AnneeDAdhesion() {
        for (int i = 0; i < lesPays.length - 1 ; i++) {
            boolean flag = true;
            for (int j = 0; j < lesPays.length - 1  - i; j++) {
                if(lesPays[j].getAnnee_adhesion() > lesPays[j + 1].getAnnee_adhesion()) {
                    Pays_U_E buffer = lesPays[j];
                    lesPays[j] = lesPays[j + 1];
                    lesPays[j + 1] = buffer;
                    flag = false;
                }
            }
            if(flag ) {
                break;
            }
        }
        return lesPays;
    }

}
