package Banque;
//import java.util.Scanner;
import model.Client;
import service.*;




import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BanqueUI().setVisible(true);
        });
    }
}

/*public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choix;
        do {
            
        	System.out.println(
        			  "\n1.Client 2.Compte 3.Dépôt 4.Retrait 5.Solde 6.Prêt 7.Afficher Clients & Comptes 8.Rembourser prêt 0.Quitter"
        			);


            choix = sc.nextInt();

            switch (choix) {
                case 1 -> creerClient();
                case 2 -> creerCompte();
                case 3 -> depot();
                case 4 -> retrait();
                case 5 -> solde();
                case 6 -> pret();
                case 7 -> CompteService.afficherClientsAvecComptes();
                case 8 -> rembourser();


            }
        } while (choix != 0);
    }

  
    static void creerClient() {
        sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Prénom : ");
        String prenom = sc.nextLine();

        System.out.print("Type (SALARIE / PARTICULIER / SOCIETE) : ");
        String type = sc.nextLine().toUpperCase();

        System.out.print("Revenus mensuels : ");
        double r = sc.nextDouble();

        System.out.print("Age : ");
        int a = sc.nextInt();

        int id = ClientService.genererId();
        Client cl = new Client(id, nom, prenom, type, r, a);

        ClientService.save(cl);
        System.out.println("Client créé avec ID : " + id);
    }


   
    static void creerCompte() {

        System.out.print("Numéro de compte : ");
        String num = sc.next();

        System.out.print("ID client : ");
        int id = sc.nextInt();

        System.out.print("Type de compte (COURANT / EPARGNE / SOCIETE) : ");
        String type = sc.next().toUpperCase();

        System.out.print("Solde initial : ");
        double solde = sc.nextDouble();

        boolean ok = CompteService.create(num, id, type, solde);

        if (ok) {
            System.out.println("Compte créé avec succès.");
        } else {
            System.out.println("Erreur : création du compte refusée.");
        }
    }




    
    static void depot() {
        System.out.print("Numéro compte : ");
        String n = sc.next();

        System.out.print("Montant : ");
        double m = sc.nextDouble();

        if (CompteService.updateSolde(n, m))
            System.out.println("Dépôt effectué.");
        else
            System.out.println("Erreur dépôt.");
    }

    
    static void retrait() {
        System.out.print("Numéro compte : ");
        String n = sc.next();

        System.out.print("Montant : ");
        double m = sc.nextDouble();

        if (CompteService.updateSolde(n, -m))
            System.out.println("Retrait effectué.");
        else
            System.out.println("Solde insuffisant.");
    }


   
    static void solde() {

        System.out.print("Numéro de compte : ");
        String num = sc.next();

        double s = CompteService.soldeCompte(num);

        if (s == -1)
            System.out.println("Compte introuvable.");
        else
            System.out.printf("Solde :%.2f%n " , s);
    }


    static void pret() {
        System.out.print("ID client : ");
        Client c = ClientService.find(sc.nextInt());
        if (c == null) return;

        System.out.print("Montant : ");
        double m = sc.nextDouble();
        System.out.print("Durée (mois) : ");
        PretService.demander(c, m, sc.nextInt());
    }

static void rembourser() {
    System.out.print("ID client : ");
    int id = sc.nextInt();
    PretService.rembourser(id);
}
}*/

