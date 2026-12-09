
package com.astier; // Package dans lequel se trouve la classe

// Déclaration de la classe Pays_U_E
public class Pays_U_E {

    // Déclaration des attributs privés de la classe

    private String nom;              // Nom du pays
    private String capital;          // Capitale du pays
    private double nhab;             // Nombre d'habitants du pays
    private int superficie;          // Superficie du pays en km²
    private int annee_adhesion;      // Année d'adhésion du pays à l'Union européenne


    // Constructeur : permet de créer un pays avec ses différentes informations
    public Pays_U_E(String nom, String capital, double nhab,
                    int superficie, int annee_adhesion) {

        // Affectation des paramètres aux attributs de la classe
        this.nom = nom;
        this.capital = capital;
        this.nhab = nhab;
        this.superficie = superficie;
        this.annee_adhesion = annee_adhesion;
    }

    // SETTERS : permettent de modifier les valeurs des attributs

    // Modifie le nom du pays
    public void setNom(String nom) {
        this.nom = nom;
    }

    // Modifie la capitale du pays
    public void setCapital(String capital) {
        this.capital = capital;
    }

    // Modifie le nombre d'habitants
    public void setNhab(double nhab) {
        this.nhab = nhab;
    }

    // Modifie la superficie du pays
    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    // Modifie l'année d'adhésion à l'Union européenne
    public void setAnnee_adhesion(int annee_adhesion) {
        this.annee_adhesion = annee_adhesion;
    }

    // GETTERS : permettent de récupérer les valeurs des attributs

    // Retourne le nom du pays
    public String getNom() {
        return nom;
    }

    // Retourne la capitale du pays
    public String getCapital() {
        return capital;
    }

    // Retourne le nombre d'habitants
    public double getNhab() {
        return nhab;
    }

    // Retourne la superficie du pays
    public int getSuperficie() {
        return superficie;
    }

    // Retourne l'année d'adhésion à l'Union européenne
    public int getAnnee_adhesion() {
        return annee_adhesion;
    }

    // Retourne la densité à l'Union européenne
    public double getdensite(){
        return nhab / superficie;
    }
}
