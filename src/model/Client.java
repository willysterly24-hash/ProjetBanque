
package model;


public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String type;
    private double revenus;
    private int age;

    public Client(int id, String nom, String prenom,
                  String type, double revenus, int age) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.type = type;
        this.revenus = revenus;
        this.age = age;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getType() { return type; }
    public double getRevenus() { return revenus; }
    public int getAge() { return age; }
}


