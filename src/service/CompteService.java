package service;




import model.Client;
import util.FileManager;

import java.time.LocalDate;
import java.util.List;


public class CompteService {

   
	
	public static boolean create(String num, int idClient,
            String typeCompte, double solde) {

Client c = ClientService.find(idClient);
if (c == null) return false;

typeCompte = typeCompte.toUpperCase();

if (!(
(c.getType().equals("SALARIE") && typeCompte.equals("COURANT")) ||
(c.getType().equals("PARTICULIER") && typeCompte.equals("EPARGNE")) ||
(c.getType().equals("SOCIETE") && typeCompte.equals("SOCIETE"))
)) {
System.out.println("Type de compte non autorisé");
return false;
}

String date = java.time.LocalDate.now().toString();

FileManager.write("src/Banque/comptes.txt",
num + ";" + idClient + ";" + typeCompte + ";" + solde + ";" + date);

return true;
}


    private static boolean typeAutorise(String typeClient, String typeCompte) {
        return (typeClient.equals("SALARIE") && typeCompte.equals("COURANT")) ||
               (typeClient.equals("PARTICULIER") && typeCompte.equals("EPARGNE")) ||
               (typeClient.equals("SOCIETE") && typeCompte.equals("SOCIETE"));
    }
    
    
    public static boolean updateSolde(String num, double montant) {

        List<String> lignes = FileManager.read("src/Banque/comptes.txt");
        boolean ok = false;

        try (java.io.FileWriter fw =
             new java.io.FileWriter("src/Banque/comptes.txt")) {

            for (String l : lignes) {
                String[] t = l.split(";");

                if (t[0].equals(num)) {
                    double solde = Double.parseDouble(t[3]);

                    if (solde + montant < 0) {
                        System.out.println("Solde insuffisant.");
                        return false;
                    }

                    t[3] = String.valueOf(solde + montant);
                    l = String.join(";", t);
                    ok = true;
                }

                fw.write(l + "\n");
            }

        } catch (Exception e) {
            System.out.println("Erreur mise à jour solde.");
            return false;
        }

        return ok;
    }




    public static double soldeClient(int idClient) {

        double total = 0;

        for (String l : FileManager.read("src/Banque/comptes.txt")) {

            String[] t = l.split(";");

            // 🔒 ignorer en-tête et lignes invalides
            if (t.length < 5) continue;
            if (!t[1].matches("\\d+")) continue;

            if (Integer.parseInt(t[1]) == idClient) {
                total += Double.parseDouble(t[3]);
            }
        }
        return total;
    }





    public static void afficherComptesClient(int idClient) {

        boolean trouve = false;

        for (String l : FileManager.read("src/Banque/comptes.txt")) {

            String[] t = l.split(";");

            // 🔒 ignorer en-tête et lignes invalides
            if (t.length < 5) continue;
            if (!t[1].matches("\\d+")) continue;

            if (Integer.parseInt(t[1]) == idClient) {

                System.out.println(
                    "  - Compte: " + t[0] +
                    " | Type: " + t[2] +
                    " | Solde: " + t[3] +
                    " | Ouvert le: " + t[4]
                );
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("  Aucun compte.");
        }
    }



public static void afficherClientsAvecComptes() {

    for (String l : FileManager.read("src/Banque/clients.txt")) {

        String[] t = l.split(";");

        if (!t[0].matches("\\d+")) continue;
        if (t.length < 6) continue;

        int id = Integer.parseInt(t[0]);

        System.out.println("\nClient ID: " + id +
            " | " + t[1] + " " + t[2] +
            " | Type: " + t[3]);

        afficherComptesClient(id);
    }
}


public static String typeCompte(String numCompte) {

    for (String l : FileManager.read("src/Banque/comptes.txt")) {

        if (l == null || l.trim().isEmpty()) continue;

        String[] t = l.split(";");
        if (t.length < 5) continue;

        if (t[0].equals(numCompte)) {
            return t[2]; // type du compte
        }
    }
    return null;
}


public static double soldeCompte(String numero) {

    for (String l : FileManager.read("src/Banque/comptes.txt")) {
        String[] t = l.split(";");

        if (t.length < 5) continue;

        if (t[0].equals(numero)) {
            return Double.parseDouble(t[3]);
        }
    }
    return -1;
}



public static String compteClient(int idClient) {

    for (String l : FileManager.read("src/Banque/comptes.txt")) {

        String[] t = l.split(";");

        // 🔒 ignorer en-tête ou lignes invalides
        if (t.length < 5) continue;
        if (!t[1].matches("\\d+")) continue;

        if (Integer.parseInt(t[1]) == idClient) {
            return t[0]; // numéro de compte
        }
    }
    return null;
}
}


