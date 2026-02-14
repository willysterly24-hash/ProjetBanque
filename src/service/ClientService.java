package service;

import model.Client;
import util.FileManager;

public class ClientService {

  
	public static int genererId() {
	    int max = 0;
	    for (String l : FileManager.read("src/Banque/clients.txt")) {
	        String[] t = l.split(";");
	        if (!t[0].matches("\\d+")) continue;
	        int id = Integer.parseInt(t[0]);
	        if (id > max) max = id;
	    }
	    return max + 1;
	}







	public static void save(Client c) {
	    FileManager.write("src/Banque/clients.txt",
	        c.getId() + ";" +
	        c.getNom() + ";" +
	        c.getPrenom() + ";" +
	        c.getType() + ";" +
	        c.getRevenus() + ";" +
	        c.getAge());
	}



public static Client find(int id) {

    for (String l : FileManager.read("src/Banque/clients.txt")) {

        String[] t = l.split(";");

        // ignorer entête ou lignes invalides
        if (!t[0].matches("\\d+")) continue;
        if (t.length < 6) continue;

        if (Integer.parseInt(t[0]) == id) {
            return new Client(
                Integer.parseInt(t[0]),
                t[1], // nom
                t[2], // prenom
                t[3], // type
                Double.parseDouble(t[4]),
                Integer.parseInt(t[5])
            );
        }
    }
    return null;
}



public static void afficherClients() {

    System.out.println("\n--- LISTE DES CLIENTS ---");

    for (String l : FileManager.read("src/Banque/clients.txt")) {

        String[] t = l.split(";");

        // ignorer entête ou lignes invalides
        if (!t[0].matches("\\d+")) continue;
        if (t.length < 6) continue;

        System.out.println(
            "ID: " + t[0] +
            " | Nom: " + t[1] +
            " | Prénom: " + t[2] +
            " | Type: " + t[3] +
            " | Revenus: " + t[4] +
            " | Age: " + t[5]
        );
    }
}
}
