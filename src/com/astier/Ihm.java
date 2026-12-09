package com.astier;

import clavier.In;

public class Ihm {
    static LesPays_U_E gestionUE = new LesPays_U_E();
    static void main(String[] args) {
        int choix = 0;

        System.out.println(" MENU UNION EUROPEENNE ");
        System.out.println("0 - Quitter");
        System.out.println("\n1 - Lister les pays par ordre alphabetique");
        System.out.println("2 - Lister les pays par ordre alphabetique des capitales");
        System.out.println("3 - Lister les pays par nombre d'habitants croissant");
        System.out.println("4 - Lister les pays par superficie croissante");
        System.out.println("5 - Lister les pays par densite croissante");
        System.out.println("6 - le pays le plus peuplé");
        System.out.println("7 - le pays ayant la plus grande superficiel");
        System.out.println("8 - pour afficher la superficie totale de l'Union Européenne");
        System.out.println("9 - pour afficher le nombre d'habitants de l'Union Européenne");
        System.out.println("10 - pour afficher le nombre d'habitants au mètre carré de l'Union Européenne");
        System.out.println("11 - pour lister les adhésions par année ");
        System.out.print("Votre choix : ");
        choix = In.readInteger();


        for (int i = 0; i < 0; i++) {
            
        }
        switch (choix) {
            case 0:
                return;
            case 1:
                gestionUE.trierParNom();
                affichage();
                break;
            case 2:
                gestionUE.trierParCapitale();
                affichage();
                break;
            case 3:
                gestionUE.trierParHabitant();
                affichage();
                break;
            case 4:
                gestionUE.trierParSuperficie();
                affichage();
                break;
            case 5:
                gestionUE.trierParDensite();
                affichage();
                break;
            case 6:
                gestionUE.trierParHabitant();
                System.out.println("Le Pays le plus peuplé est " + gestionUE.lesPays[gestionUE.lesPays.length-1].getNom());
                break;
            case 7:
                gestionUE.trierParSuperficie();
                System.out.println("Le Pays avec la plus grande superficie est " + gestionUE.lesPays[gestionUE.lesPays.length-1].getNom());
                break;
            case 8:
                System.out.println("La superficie total de l'union européenne est de " + gestionUE.SuperficieTotal() + " km²");
                break;
            case 9:
                System.out.println("Le nombre d'habitant de l'union européenne s'élève à " + gestionUE.NbHabitantE_U() + " d'habitants");
                break;
            case 10:
                System.out.println("Le nombre d'habitants au métre carré s'élève à " + gestionUE.NbHabitantkmca() + " habitants au km²");
                break;
            case 11:
                gestionUE.AnneeDAdhesion();
                affichage();
                break;
        }
    }

    public static void affichage() {
        System.out.println("| \t\t Pays\t\t    |\t   Capital \t   | \t   NHab   \t   |\tSuperficie     |\t  Densité      |  Année d'adhesion | ");
        for (int i = 0; i < gestionUE.lesPays.length; i++) {
            System.out.printf("|\t%-20s|\t%-15s|\t%-15s|\t%-15s|\t%-15s|\t%-15s|\n",gestionUE.lesPays[i].getNom(),
                    gestionUE.lesPays[i].getCapital(), gestionUE.lesPays[i].getNhab() + " hab", gestionUE.lesPays[i].getSuperficie() + " km²",gestionUE.lesPays[i].getdensite() , gestionUE.lesPays[i].getAnnee_adhesion());

        }
    }
}


