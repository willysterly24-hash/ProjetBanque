package Banque;

import javax.swing.*;
import service.*;
import model.Client;

public class BanqueUI extends JFrame {

    public BanqueUI() {

        setTitle("Gestion Bancaire");
        setSize(350, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton b1 = new JButton("Créer Client");
        JButton b2 = new JButton("Créer Compte");
        JButton b3 = new JButton("Dépôt");
        JButton b4 = new JButton("Retrait");
        JButton b5 = new JButton("Solde");
        JButton b6 = new JButton("Demande de Prêt");
        JButton b7 = new JButton("Rembourser Prêt");

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);
        panel.add(b5);
        panel.add(b6);
        panel.add(b7);

        add(panel);

        b1.addActionListener(e -> creerClient());
        b2.addActionListener(e -> creerCompte());
        b3.addActionListener(e -> depot());
        b4.addActionListener(e -> retrait());
        b5.addActionListener(e -> solde());
        b6.addActionListener(e -> pret());
        b7.addActionListener(e -> rembourser());
    }

    // ================= ACTIONS =================

    private void creerClient() {
        String nom = JOptionPane.showInputDialog("Nom");
        String prenom = JOptionPane.showInputDialog("Prénom");
        String type = JOptionPane.showInputDialog("Type (SALARIE / PARTICULIER / SOCIETE)").toUpperCase();
        double revenus = Double.parseDouble(JOptionPane.showInputDialog("Revenus"));
        int age = Integer.parseInt(JOptionPane.showInputDialog("Age"));

        int id = ClientService.genererId();
        Client c = new Client(id, nom, prenom, type, revenus, age);
        ClientService.save(c);

        JOptionPane.showMessageDialog(this, "Client créé avec ID : " + id);
    }

    private void creerCompte() {
        String num = JOptionPane.showInputDialog("Numéro de compte");
        int id = Integer.parseInt(JOptionPane.showInputDialog("ID client"));
        String type = JOptionPane.showInputDialog("Type (COURANT / EPARGNE / SOCIETE)").toUpperCase();
        double solde = Double.parseDouble(JOptionPane.showInputDialog("Solde initial"));

        boolean ok = CompteService.create(num, id, type, solde);
        JOptionPane.showMessageDialog(this,
                ok ? "Compte créé avec succès." : "Création refusée.");
    }

    private void depot() {
        String num = JOptionPane.showInputDialog("Numéro de compte");
        double m = Double.parseDouble(JOptionPane.showInputDialog("Montant"));

        boolean ok = CompteService.updateSolde(num, m);
        JOptionPane.showMessageDialog(this,
                ok ? "Dépôt effectué." : "Erreur dépôt.");
    }

    private void retrait() {
        String num = JOptionPane.showInputDialog("Numéro de compte");
        double m = Double.parseDouble(JOptionPane.showInputDialog("Montant"));

        boolean ok = CompteService.updateSolde(num, -m);
        JOptionPane.showMessageDialog(this,
                ok ? "Retrait effectué." : "Solde insuffisant.");
    }

    private void solde() {
        String num = JOptionPane.showInputDialog("Numéro de compte");
        double s = CompteService.soldeCompte(num);

        if (s < 0)
            JOptionPane.showMessageDialog(this, "Compte introuvable.");
        else
            JOptionPane.showMessageDialog(this,
                    String.format("Solde : %.2f", s));
    }

    private void pret() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("ID client"));
        Client c = ClientService.find(id);

        if (c == null) {
            JOptionPane.showMessageDialog(this, "Client introuvable.");
            return;
        }

        double m = Double.parseDouble(JOptionPane.showInputDialog("Montant"));
        int d = Integer.parseInt(JOptionPane.showInputDialog("Durée (mois)"));

        PretService.demander(c, m, d);
    }

    private void rembourser() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("ID client"));
        PretService.rembourser(id);
    }
}
