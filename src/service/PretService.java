package service;

import model.Client;
import model.Pret;
import util.FileManager;
import java.util.List;


public class PretService {

    public static double mensualite(double m, double t, int mois) {
        double tm = t / 12 / 100;
        return (m * tm) / (1 - Math.pow(1 + tm, -mois));
    }

   
    	
    	public static void demander(Client c, double montant, int duree) {

    	    String compte = CompteService.compteClient(c.getId());
    	    if (compte == null) {
    	        System.out.println("Aucun compte pour ce client.");
    	        return;
    	    }

    	    double taux;
    	    String typePret;

    	   
    	    
    	        // ================= SALARIÉ =================
    	        if (c.getType().equals("SALARIE")) {

    	            taux = 7;
    	            typePret = "LONG_TERME";

    	            if (duree > 120 || c.getAge() + duree / 12 > 60) {
    	                System.out.println("Refus : durée ou âge de retraite dépassé.");
    	                return;
    	            }

    	            double mens = mensualite(montant, taux, duree);
    	            double plafond = c.getRevenus() / 3;

    	          
    	            System.out.printf("Mensualité simulée : %.2f%n", mens);
    	            System.out.printf("Plafond autorisé (1/3 salaire) : %.2f%n", plafond);


    	            if (mens > plafond) {
    	                System.out.println("Refus : mensualité supérieure à 1/3 du salaire.");
    	                return;
    	            }

    	            CompteService.updateSolde(compte, montant);

    	            FileManager.write("src/Banque/prets.txt",
    	                c.getId() + ";" + compte + ";" + montant + ";" +
    	                typePret + ";" + duree + ";" + taux + ";" +
    	                mens + ";" + montant
    	            );

    	            System.out.println("Prêt salarié accordé.");

    	        }
    	        // ================= AUTRES CLIENTS =================
    	        else {

    	            taux = c.getType().equals("PARTICULIER") ? 5 : 6;
    	            typePret = "COURT_TERME";

    	            if (duree < 3 || duree > 24) {
    	                System.out.println("Refus : durée invalide.");
    	                return;
    	            }

    	            if (montant > CompteService.soldeClient(c.getId()) * 3) {
    	                System.out.println("Refus : montant dépasse le plafond autorisé.");
    	                return;
    	            }

    	            double mens = mensualite(montant, taux, duree);

    	            CompteService.updateSolde(compte, montant);

    	            FileManager.write("src/Banque/prets.txt",
    	                c.getId() + ";" + compte + ";" + montant + ";" +
    	                typePret + ";" + duree + ";" + taux + ";" +
    	                mens + ";" + montant
    	            );

    	            System.out.println("Prêt court terme accordé.");
    	        }
    	    }




/*private static String compteClient(int idClient) {

    for (String l : FileManager.read("src/Banque/comptes.txt")) {
        String[] t = l.split(";");
        if (Integer.parseInt(t[1]) == idClient) {
            return t[0]; // numéro de compte
        }
    }
    return null;
}*/
    private static String compteClient(int idClient) {

        for (String l : FileManager.read("src/Banque/comptes.txt")) {

            if (l.trim().isEmpty()) continue;

            String[] t = l.split(";");
            if (t.length < 5) continue;

            if (Integer.parseInt(t[1]) == idClient) {
                return t[0]; // numéro de compte
            }
        }
        return null;
    }



    public static void rembourser(int idClient) {

        List<String> lignes = FileManager.read("src/Banque/prets.txt");
        boolean trouve = false;

        try (java.io.FileWriter fw =
             new java.io.FileWriter("src/Banque/prets.txt")) {

            for (String l : lignes) {

                String[] t = l.split(";");

                // garder les lignes invalides ou entête
                if (t.length < 8 || !t[0].trim().matches("\\d+")) {
                    fw.write(l + "\n");
                    continue;
                }

                int id = Integer.parseInt(t[0].trim());

                if (id == idClient) {

                    trouve = true;

                    String compte = t[1].trim();
                    double mensualite =
                        Double.parseDouble(t[6].replace(",", "."));
                    double restant =
                        Double.parseDouble(t[7].replace(",", "."));

                    // débit du compte
                    if (!CompteService.updateSolde(compte, -mensualite)) {
                        System.out.println("Solde insuffisant pour rembourser.");
                        fw.write(l + "\n");
                        continue;
                    }

                    restant -= mensualite;

                    if (restant <= 0) {
                        System.out.println("🎉 Prêt totalement remboursé !");
                        continue; // on ne réécrit pas le prêt
                    }

                    t[7] = String.format(
                        java.util.Locale.US, "%.2f", restant
                    );
                    l = String.join(";", t);

                    System.out.printf(
                        "Remboursement effectué. Nouveau restant : %.2f%n",
                        restant
                    );
                }

                fw.write(l + "\n");
            }

        } catch (Exception e) {
            System.out.println("Erreur lors du remboursement du prêt.");
            return;
        }

        if (!trouve) {
            System.out.println("Aucun prêt trouvé pour ce client.");
        }
    }




private static double round2(double v) {
    return Math.round(v * 100.0) / 100.0;
}

private static boolean pretExistant(int idClient) {

    for (String l : FileManager.read("src/Banque/prets.txt")) {

        if (l == null || l.trim().isEmpty()) continue;

        String[] t = l.split(";");
        if (t.length < 8) continue;

        if (Integer.parseInt(t[0]) == idClient) {
            return true;
        }
    }
    return false;
}
}


