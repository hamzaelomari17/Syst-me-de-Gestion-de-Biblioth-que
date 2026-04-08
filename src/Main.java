import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║    SYSTÈME DE GESTION DE BIBLIOTHÈQUE - DÉMONSTRATION    ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        // ========================================================================
        // 1. CRÉATION ET INITIALISATION
        // ========================================================================
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("1. CRÉATION ET INITIALISATION");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        Bibliotheque bibliotheque = new Bibliotheque("Bibliothèque Municipale de Paris");
        System.out.println("✓ Bibliothèque créée: " + bibliotheque.getNomBibliotheque() + "\n");

        // Créer et ajouter des livres
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", "978-2070612758", 96, "Gallimard", "Conte");
        Livre livre2 = new Livre("1984", "George Orwell", "978-0451524935", 328, "Penguin", "Science-Fiction");

        // Créer et ajouter une revue
        Revue revue1 = new Revue("Science & Vie", "Collectif", "978-2200001", 1245, "Janvier", 2024);

        // Créer et ajouter un document de référence
        DocumentReference docRef1 = new DocumentReference("Encyclopédie Universalis", "Collectif", "978-2852291", "Encyclopédie", 12);

        bibliotheque.ajouterDocument(livre1);
        bibliotheque.ajouterDocument(livre2);
        bibliotheque.ajouterDocument(revue1);
        bibliotheque.ajouterDocument(docRef1);

        // Créer et ajouter des utilisateurs
        Utilisateur user1 = new Utilisateur("Dupont", "Marie", "MEM001");
        Utilisateur user2 = new Utilisateur("Martin", "Pierre", "MEM002");

        bibliotheque.ajouterUtilisateur(user1);
        bibliotheque.ajouterUtilisateur(user2);

        System.out.println("✓ Initialisation terminée!");

        // ========================================================================
        // 2. AFFICHAGE INITIAL
        // ========================================================================
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("2. AFFICHAGE INITIAL");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        bibliotheque.afficherCatalogue();
        bibliotheque.afficherStatistiques();

        // ========================================================================
        // 3. SCÉNARIO 1: EMPRUNTS NORMAUX
        // ========================================================================
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("3. SCÉNARIO 1: EMPRUNTS NORMAUX");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        try {
            System.out.println("→ Marie Dupont emprunte 'Le Petit Prince'");
            bibliotheque.emprunterDocument("MEM001", "978-2070612758");

            System.out.println("\n→ Pierre Martin emprunte 'Science & Vie'");
            bibliotheque.emprunterDocument("MEM002", "978-2200001");

        } catch (LimiteEmpruntDepasseeException e) {
            System.out.println("✗ Erreur: " + e.getMessage());
        }

        bibliotheque.afficherEmpruntsEnCours();

        // DÉMONSTRATION DU POLYMORPHISME
        System.out.println("\n--- DÉMONSTRATION DU POLYMORPHISME ---");
        System.out.println("Affichage détaillé via polymorphisme:");
        System.out.println("(Même méthode afficherDettails(), comportements différents)\n");

        for (Document doc : bibliotheque.getCatalogue()) {
            System.out.println("\n→ Type: " + doc.getTypeDocument());
            doc.afficherDettails();
            System.out.println("---");
        }

        // ========================================================================
        // 4. SCÉNARIO 2: TEST LivreIndisponibleException
        // ========================================================================
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("4. SCÉNARIO 2: TEST LivreIndisponibleException");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        System.out.println("→ Pierre Martin tente d'emprunter 'Le Petit Prince' (déjà emprunté)");
        try {
            bibliotheque.emprunterDocument("MEM002", "978-2070612758");
        } catch (LivreIndisponibleException e) {
            System.out.println("\n✗ EXCEPTION ATTRAPÉE: LivreIndisponibleException");
            System.out.println("   Message: " + e.getMessage());
            System.out.println("   Titre du livre: " + e.getTitreLivre());
            System.out.println("   Raison: " + e.getRaison());
        } catch (LimiteEmpruntDepasseeException e) {
            System.out.println("✗ Erreur limite: " + e.getMessage());
        }

        // ========================================================================
        // 5. SCÉNARIO 3: TEST LimiteEmpruntDepasseeException
        // ========================================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════════");
        System.out.println("5. SCÉNARIO 3: TEST LimiteEmpruntDepasseeException");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        // Créer des livres supplémentaires
        Livre livre3 = new Livre("Les Misérables", "Victor Hugo", "978-1234567890", 500, "Folio", "Classique");
        Livre livre4 = new Livre("L'Étranger", "Albert Camus", "978-2345678901", 150, "Gallimard", "Roman");
        Livre livre5 = new Livre("Candide", "Voltaire", "978-3456789012", 120, "Larousse", "Conte");
        Livre livre6 = new Livre("Germinal", "Émile Zola", "978-4567890123", 600, "Pocket", "Roman");
        Livre livre7 = new Livre("Le Rouge et le Noir", "Stendhal", "978-5678901234", 450, "Flammarion", "Roman");

        bibliotheque.ajouterDocument(livre3);
        bibliotheque.ajouterDocument(livre4);
        bibliotheque.ajouterDocument(livre5);
        bibliotheque.ajouterDocument(livre6);
        bibliotheque.ajouterDocument(livre7);

        Utilisateur user3 = new Utilisateur("Bernard", "Sophie", "MEM003");
        bibliotheque.ajouterUtilisateur(user3);

        System.out.println("→ Sophie Bernard tente d'emprunter 6 documents (limite: 5)...\n");
        try {
            bibliotheque.emprunterDocument("MEM003", "978-0451524935");
            bibliotheque.emprunterDocument("MEM003", "978-1234567890");
            bibliotheque.emprunterDocument("MEM003", "978-2345678901");
            bibliotheque.emprunterDocument("MEM003", "978-3456789012");
            bibliotheque.emprunterDocument("MEM003", "978-4567890123");

            System.out.println("\n✓ 5 emprunts effectués avec succès!");
            System.out.println("→ Sophie Bernard tente un 6ème emprunt...\n");

            bibliotheque.emprunterDocument("MEM003", "978-5678901234");

        } catch (LimiteEmpruntDepasseeException e) {
            System.out.println("\n✗ EXCEPTION ATTRAPÉE: LimiteEmpruntDepasseeException");
            System.out.println("   Message: " + e.getMessage());
            System.out.println("   Utilisateur: " + e.getNomUtilisateur());
            System.out.println("   Limite maximale: " + e.getLimiteMaximale());
            System.out.println("   Emprunts actuels: " + e.getEmpruntsActuels());
        }

        // ========================================================================
        // 6. SCÉNARIO 4: TEST RetourEnRetardException
        // ========================================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════════");
        System.out.println("6. SCÉNARIO 4: TEST RetourEnRetardException");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        System.out.println("→ Simulation d'un emprunt en retard...");
        Livre livreRetard = new Livre("Le Comte de Monte-Cristo", "Alexandre Dumas", "978-6789012345", 1200, "Livre de Poche", "Aventure");
        bibliotheque.ajouterDocument(livreRetard);

        try {
            // Simuler un emprunt effectué il y a 30 jours
            LocalDate dateEmpruntPassee = LocalDate.now().minusDays(30);
            LocalDate dateRetourPrevuePassee = dateEmpruntPassee.plusDays(21);

            // Forcer l'emprunt manuellement
            livreRetard.setDisponible(false);
            livreRetard.setEmprunteur("Marie Dupont");
            livreRetard.setDateEmprunt(dateEmpruntPassee);
            livreRetard.setDateRetourPrevue(dateRetourPrevuePassee);

            Emprunt empruntRetard = new Emprunt(livreRetard, user1, 21);
            empruntRetard.setDateEmprunt(dateEmpruntPassee);
            empruntRetard.setDateRetourPrevue(dateRetourPrevuePassee);
            bibliotheque.getEmpruntsEnCours().add(empruntRetard);
            user1.getEmpruntsEnCours().add(empruntRetard);

            System.out.println("   Emprunt créé le: " + dateEmpruntPassee);
            System.out.println("   Retour prévu le: " + dateRetourPrevuePassee);
            System.out.println("   Date actuelle: " + LocalDate.now());
            System.out.println("\n→ Marie Dupont retourne le livre aujourd'hui (EN RETARD)...\n");

            bibliotheque.retournerDocument("MEM001", "978-6789012345");

        } catch (RetourEnRetardException e) {
            System.out.println("✗ EXCEPTION ATTRAPÉE: RetourEnRetardException");
            System.out.println("   Message: " + e.getMessage());
            System.out.println("   Date retour prévue: " + e.getDateRetourPrevue());
            System.out.println("   Date retour effective: " + e.getDateRetourEffective());
            System.out.println("   Jours de retard: " + e.getJoursRetard());
            System.out.println("   Amende: " + String.format("%.2f€", e.getAmende()));
            System.out.println("\n   ⚠ L'amende a été ajoutée au compte de l'utilisateur");
        }

        // ========================================================================
        // 7. SCÉNARIO 5: CONSULTATION SUR PLACE
        // ========================================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════════");
        System.out.println("7. SCÉNARIO 5: CONSULTATION SUR PLACE");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        try {
            System.out.println("→ Pierre Martin consulte l'Encyclopédie Universalis sur place");
            docRef1.consulterSurPlace("Pierre Martin");

            System.out.println("\n→ Informations de consultation:");
            System.out.println("   " + docRef1.getInfoConsultation());
            System.out.println("   En consultation: " + (docRef1.estEnConsultation() ? "Oui" : "Non"));

            System.out.println("\n→ Fin de la consultation");
            docRef1.terminerConsultation();
            System.out.println("   En consultation: " + (docRef1.estEnConsultation() ? "Oui" : "Non"));

        } catch (LivreIndisponibleException e) {
            System.out.println("✗ Erreur: " + e.getMessage());
        }

        // ========================================================================
        // 8. SCÉNARIO 6: RECHERCHE
        // ========================================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════════");
        System.out.println("8. SCÉNARIO 6: RECHERCHE DANS LE CATALOGUE");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        // Recherche par titre
        System.out.println("→ Recherche par titre: 'Le Petit Prince'");
        ArrayList<Document> resultats = bibliotheque.rechercherParTitre("Le Petit Prince");
        if (resultats.isEmpty()) {
            System.out.println("   Aucun résultat trouvé.");
        } else {
            for (Document doc : resultats) {
                System.out.println("   ✓ Trouvé: " + doc.getTitre() + " - " + doc.getAuteur());
            }
        }

        // Recherche par auteur
        System.out.println("\n→ Recherche par auteur: 'George Orwell'");
        resultats = bibliotheque.rechercherParAuteur("George Orwell");
        if (resultats.isEmpty()) {
            System.out.println("   Aucun résultat trouvé.");
        } else {
            for (Document doc : resultats) {
                System.out.println("   ✓ Trouvé: " + doc.getTitre() + " - " + doc.getAuteur());
            }
        }

        // Recherche par ISBN
        System.out.println("\n→ Recherche par ISBN: '978-2070612758'");
        Document docTrouve = bibliotheque.rechercherParISBN("978-2070612758");
        if (docTrouve != null) {
            System.out.println("   ✓ Trouvé: " + docTrouve.getTitre() + " - " + docTrouve.getAuteur());
        } else {
            System.out.println("   Aucun résultat trouvé.");
        }

        // ========================================================================
        // 9. SCENARIO 7: RETOURS NORMAUX
        // ========================================================================
        System.out.println("\n\n═══════════════════════════════════════════════════════════");
        System.out.println("9. SCÉNARIO 7: RETOURS NORMAUX");
        System.out.println("═══════════════════════════════════════════════════════════\n");

        try {
            System.out.println("→ Marie Dupont retourne 'Le Petit Prince'");
            bibliotheque.retournerDocument("MEM001", "978-2070612758");

            System.out.println("\n→ Pierre Martin retourne 'Science & Vie'");
            bibliotheque.retournerDocument("MEM002", "978-2200001");

        } catch (RetourEnRetardException e) {
            System.out.println("✗ Retour en retard: " + e.getMessage());
        }

        System.out.println("\n--- Catalogue mis à jour ---");
        bibliotheque.afficherCatalogue();

        // ========================================================================
        // 10. AFFICHAGE FINAL
        // ========================================================================
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("10. AFFICHAGE FINAL - RÉCAPITULATIF");
        System.out.println("═══════════════════════════════════════════════════════════");

        bibliotheque.afficherHistoriqueEmprunts();
        bibliotheque.afficherStatistiques();

        System.out.println("\n--- Informations des utilisateurs ---\n");
        for (Utilisateur user : bibliotheque.getUtilisateurs()) {
            user.afficherInfos();
            System.out.println("Total amendes: " + String.format("%.2f€", user.getTotalAmendes()));
            System.out.println("---");
        }
    }
}