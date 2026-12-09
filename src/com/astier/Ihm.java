package com.astier;

import clavier.In;

public class Ihm {
    static LesPays_U_E gestionUE = new LesPays_U_E();
    static void main(String[] args) {
        int choix = 0;

        System.out.println("===== MENU UNION EUROPEENNE =====");
        System.out.println("\n1 - Lister les pays par ordre alphabetique");
        System.out.println("2 - Lister les pays par ordre alphabetique des capitales");
        System.out.println("3 - Lister les pays par nombre d'habitants croissant");
        System.out.println("4 - Lister les pays par superficie croissante");
        System.out.println("5 - Lister les pays par densite croissante");
        System.out.println("0 - Quitter");
        System.out.print("Votre choix : ");
        choix = In.readInteger();


        for (int i = 0; i < 0; i++) {
            
        }
        switch (choix) {
            case 1:
                gestionUE.trierParNom();
                affichage();
               //  = new String("Lister les pays par ordre alphabetique ");
                break;
            case 2:
                gestionUE.trierParCapitale();
                affichage();
               //  = new String("Lister les pays par ordre alphabetique des capitales "); kfkjfjfjf
                break;
            case 3:
              //   = new String(" ");
                break;
            case 4:
             //    = new String("Jeudi ");
                break;
            case 5:
               //  = new String("Vendredi ");




        }
    }

    public static void affichage() {
        for (int i = 0; i < gestionUE.lesPays.length; i++) {
            System.out.println(gestionUE.lesPays[i].getCapital());
        }
    }
}


