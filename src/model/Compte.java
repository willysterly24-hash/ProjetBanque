package model;



public class Compte {

    private String numero;
    private int idClient;
    private String type;
    private double solde;
    private String dateOuverture;

    public Compte(String numero, int idClient, String type,
                  double solde, String dateOuverture) {
        this.numero = numero;
        this.idClient = idClient;
        this.type = type;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
    }

    public String getNumero() { return numero; }
    public int getIdClient() { return idClient; }
    public String getType() { return type; }
    public double getSolde() { return solde; }

    public void setSolde(double solde) {
        this.solde = solde;
    }
}

