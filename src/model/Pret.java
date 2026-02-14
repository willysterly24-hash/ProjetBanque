
package model;

public class Pret {

    private int idClient;
    private String numeroCompte;
    private double montant;
    private String typePret;
    private int duree;
    private double taux;
    private double mensualite;
    private double restant;

    public Pret(int idClient, String numeroCompte, double montant,
                String typePret, int duree, double taux, double mensualite) {

        this.idClient = idClient;
        this.numeroCompte = numeroCompte;
        this.montant = montant;
        this.typePret = typePret;
        this.duree = duree;
        this.taux = taux;
        this.mensualite = mensualite;
        this.restant = montant;
    }

    public String toFile() {
        return idClient + ";" + numeroCompte + ";" + montant + ";" +
               typePret + ";" + duree + ";" + taux + ";" +
               mensualite + ";" + restant;
    }
}

