package projetJavaExam;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class MainSecond {


    private JFrame frame;
    private Clients client;
    private Compte compte;
    private JTextArea output;

    private final Color BLEU = new Color(30, 136, 229);
    private final Color GRIS = new Color(245, 245, 245);
    private final Color NOIR = new Color(33, 33, 33);

    private final String CLIENTS_FILE = "clients.txt";
    private final String COMPTES_FILE = "comptes.txt";
    private final String PRETS_FILE   = "prets.txt";

    public MainSecond() {

        frame = new JFrame("🏦 Système de Gestion Bancaire");
        frame.setSize(800, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(GRIS);

        /* ===== HEADER ===== */
        JLabel title = new JLabel("SYSTÈME BANCAIRE", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(BLEU);
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        frame.add(title, BorderLayout.NORTH);

        /* ===== ZONE TEXTE ===== */
        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Consolas", Font.PLAIN, 14));
        output.setBackground(NOIR);
        output.setForeground(Color.GREEN);
        output.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(output);
        frame.add(scroll, BorderLayout.CENTER);

        /* ===== BOUTONS ===== */
        JPanel panel = new JPanel(new GridLayout(4, 2, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(GRIS);

        JButton btnClient  = creerBouton("Créer Client");
        JButton btnCompte  = creerBouton("Créer Compte");
        JButton btnDepot   = creerBouton("Dépôt");
        JButton btnRetrait = creerBouton("Retrait");
        JButton btnPret    = creerBouton("Demande de prêt");
        JButton btnSolde   = creerBouton("Afficher solde");
        JButton btnQuitter = creerBouton("Quitter");

        panel.add(btnClient);
        panel.add(btnCompte);
        panel.add(btnDepot);
        panel.add(btnRetrait);
        panel.add(btnPret);
        panel.add(btnSolde);
        panel.add(btnQuitter);

        frame.add(panel, BorderLayout.SOUTH);

        /* ===== ACTIONS ===== */
        btnClient.addActionListener(e -> creerClient());
        btnCompte.addActionListener(e -> creerCompte());
        btnDepot.addActionListener(e -> depot());
        btnRetrait.addActionListener(e -> retrait());
        btnPret.addActionListener(e -> demandePret());
        btnSolde.addActionListener(e -> afficherSolde());
        btnQuitter.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    /* ===== STYLE BOUTON ===== */
    private JButton creerBouton(String texte) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(BLEU);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        return btn;
    }

    /* ===== CLIENT ===== */
    private void creerClient() {

        String[] types = {"Salarié", "Particulier", "Société"};
        String type = (String) JOptionPane.showInputDialog(
                frame, "Type de client", "Client",
                JOptionPane.QUESTION_MESSAGE, null, types, types[0]);

        if (type == null) return;

        try {
            String nom = JOptionPane.showInputDialog("Nom :");
            String prenom = JOptionPane.showInputDialog("Prénom :");
            double revenus = Double.parseDouble(JOptionPane.showInputDialog("Revenus / Salaire :"));

            int age = 0;
            if (!type.equals("Société"))
                age = Integer.parseInt(JOptionPane.showInputDialog("Âge :"));

            switch (type) {
                case "Salarié" -> client = new salarie(nom, prenom, revenus, age);
                case "Particulier" -> client = new particulier(nom, prenom, revenus, age);
                case "Société" -> client = new societe(nom, prenom, revenus);
            }

            output.append("✔ Client créé : ID=" + client.getIdClient() +
                    " | " + client.getType() + "\n");

            fichiersUtils.ajouterLigne(
                    CLIENTS_FILE,
                    client.getIdClient() + ";" + client.getNom() + ";" +
                    client.getPrenom() + ";" + client.getType() + ";" +
                    client.getRevenus() + ";" + client.getAge()
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Erreur création client");
        }
    }

    /* ===== COMPTE ===== */
    private void creerCompte() {

        if (client == null) return;

        int num = Integer.parseInt(JOptionPane.showInputDialog("Numéro du compte :"));

        if (client instanceof salarie)
            compte = new compteCourant(num, client.getIdClient(), 0);
        else if (client instanceof particulier)
            compte = new compteEpargne(num, client.getIdClient(), 0);
        else
            compte = new compteSociete(num, client.getIdClient(), 0);

        output.append("✔ Compte créé : " + compte.getTypeCompte() + "\n");

        fichiersUtils.ajouterLigne(
                COMPTES_FILE,
                num + ";" + client.getIdClient() + ";" +
                compte.getTypeCompte() + ";" + compte.getSolde()
        );
    }

    /* ===== OPERATIONS ===== */
    private void depot() {
        double m = Double.parseDouble(JOptionPane.showInputDialog("Montant dépôt :"));
        compte.deposer(m);
        output.append("➕ Dépôt : " + m + " | Solde = " + compte.getSolde() + "\n");
    }

    private void retrait() {
        double m = Double.parseDouble(JOptionPane.showInputDialog("Montant retrait :"));
        if (compte.retirer(m))
            output.append("➖ Retrait OK | Solde = " + compte.getSolde() + "\n");
        else
            output.append("❌ Solde insuffisant\n");
    }

    private void afficherSolde() {
        output.append("\n📄 CLIENT : " + client.getNom() + " " + client.getPrenom() + "\n");
        output.append("💼 COMPTE : " + compte.getTypeCompte() + "\n");
        output.append("💰 SOLDE : " + compte.getSolde() + "\n\n");
    }

    private void demandePret() {

        double montant = Double.parseDouble(JOptionPane.showInputDialog("Montant du prêt :"));
        int duree = Integer.parseInt(JOptionPane.showInputDialog("Durée (mois) :"));

        Pret pret = (client instanceof salarie)
                ? new pretLongTerme(montant, duree)
                : new PretCourTerme(montant, duree);

        if (pret.estValide(client, compte)) {
            compte.deposer(montant);
            output.append("✅ Prêt accepté | Mensualité = "
                    + pret.calculerMensualite() + "\n");

            fichiersUtils.ajouterLigne(
                    PRETS_FILE,
                    client.getIdClient() + ";" + montant + ";" + duree
            );
        } else {
            output.append("❌ Prêt refusé\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainSecond::new);
    }
}
