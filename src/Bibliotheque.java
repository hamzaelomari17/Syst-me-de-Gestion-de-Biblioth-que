import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class Bibliotheque {
    private String nomBibliotheque;
    ArrayList<Document> catalogue;
    ArrayList<Utilisateur> utilisateurs;
    ArrayList<Emprunt> empruntsEnCours;
    ArrayList<Emprunt> historiqueEmprunts;

    public Bibliotheque(String nomBibliotheque){
        this.nomBibliotheque=nomBibliotheque;
        catalogue=new ArrayList<>();
        utilisateurs=new ArrayList<>();
        empruntsEnCours=new ArrayList<>();
        historiqueEmprunts=new ArrayList<>();
    }

    public void ajouterDocument(Document doc){
        catalogue.add(doc);
    }

    public boolean retirerDocument(String isbn){
        for(Document doc : catalogue){
            if (doc.getISBN().equals(isbn)) {
                if (doc.isDisponible()) {
                    catalogue.remove(doc);
                    return true;
                }
                return false;
            }
        }
        System.out.println("Le Document n'est pas existe !");
        return false;
    }

    public ArrayList<Document> rechercherParTitre(String titre){
        ArrayList<Document> docs=new ArrayList<>();
        for (Document doc:catalogue){
            if(doc.getTitre().equalsIgnoreCase(titre)){
                docs.add(doc);
            }
        }
        return docs;
    }

    public ArrayList<Document> rechercherParAuteur(String auteur){
        ArrayList<Document> docs=new ArrayList<>();
        for (Document doc:catalogue){
            if(doc.getAuteur().equalsIgnoreCase(auteur)){
                docs.add(doc);
            }
        }
        return docs;
    }

    public Document rechercherParISBN(String isbn){
        for (Document doc:catalogue){
            if(doc.getISBN().equalsIgnoreCase(isbn)){
                return doc;
            }
        }
        return null;
    }

    public void afficherCatalogue(){
        System.out.println("________Le Catalogue: ______________");
        for(Document doc:catalogue){
            System.out.println(doc.getInfoBase());
        }
    }

    public void afficherDocumentsDisponibles(){
        for(Document doc:catalogue){
            if(doc.isDisponible()){
                System.out.println(doc.getInfoBase());
            }
        }
    }

    public void ajouterUtilisateur(Utilisateur user){
        utilisateurs.add(user);
    }

    public Utilisateur rechercherUtilisateur(String numeroMembre){
        for(Utilisateur user:utilisateurs){
            if(user.getNumeroMembre().equalsIgnoreCase(numeroMembre)){
                return user;
            }
        }
        return null;
    }

    public void afficherUtilisateurs(){
        for(Utilisateur u:utilisateurs){
            u.afficherInfos();
        }
    }

    public void emprunterDocument(String numeroMembre, String isbn) throws LimiteEmpruntDepasseeException{
         Utilisateur user=rechercherUtilisateur(numeroMembre);
         if(user==null){
             System.out.println("utilisateur non trouver !");
             return;
         }

         Document document=rechercherParISBN(isbn);
         if (document==null){
             System.out.println("Document non trouver !");
             return;
         }

         if(!(document instanceof Empruntable)){
             System.out.println("Ce document ne peut pas etre emprunte ! ");
             return;
         }
        ((Empruntable)document).emprunter(user.getNom());
         Emprunt emprunt=new Emprunt(document,user,((Empruntable) document).getDureeEmpruntMaximale());

         user.ajouterEmprunt(emprunt);

         empruntsEnCours.add(emprunt);

         historiqueEmprunts.add(emprunt);

         System.out.println("Emprunt Enregistrer avec succe!");

    }

    public void retournerDocument(String numeroMembre, String isbn) throws RetourEnRetardException {

        Emprunt empruntConcerne = null;
        for (Emprunt emprunt : empruntsEnCours) {
            if (emprunt.getUtilisateur().getNumeroMembre().equals(numeroMembre) && emprunt.getDocument().getISBN().equals(isbn)) {
                empruntConcerne = emprunt;
                break;
            }
        }

        if (empruntConcerne == null) {
            System.out.println("Aucun emprunt trouvé pour ce numéro de membre et cet ISBN.");
            return;
        }

        Document document = empruntConcerne.getDocument();
        Utilisateur utilisateur = empruntConcerne.getUtilisateur();

        try {
            empruntConcerne.terminerEmprunt(LocalDate.now());

        } catch (RetourEnRetardException e) {
            utilisateur.ajouterAmende(e.getAmende());
            throw e;
        }

        if (document instanceof Empruntable) {
            ((Empruntable) document).retourner(LocalDate.now());
        }

        empruntsEnCours.remove(empruntConcerne);
        historiqueEmprunts.add(empruntConcerne);

        utilisateur.retirerEmprunt(empruntConcerne);

        System.out.println("Document retourné avec succès!");
        System.out.println("  Document: " + document.getTitre());
        System.out.println("  Utilisateur: " + utilisateur.getNom());
    }


    public void afficherEmpruntsEnCours() {
        System.out.println("\n======= EMPRUNTS EN COURS ==========");
        if (empruntsEnCours.isEmpty()) {
            System.out.println("Aucun emprunt en cours");
        } else {
            for (int i = 0; i < empruntsEnCours.size(); i++) {
                System.out.println("\n--- Emprunt #" + (i + 1) + " ---");
                empruntsEnCours.get(i).afficherDetails();
            }
        }
        System.out.println("============================================");
    }

    public void afficherHistoriqueEmprunts() {
        System.out.println("\n========== HISTORIQUE COMPLET DES EMPRUNTS ==========");
        if (historiqueEmprunts.isEmpty()) {
            System.out.println("Aucun emprunt dans l'historique");
        } else {
            for (int i = 0; i < historiqueEmprunts.size(); i++) {
                System.out.println("\n--- Emprunt " + (i + 1) + " ---");
                historiqueEmprunts.get(i).afficherDetails();
            }
        }
        System.out.println("====================================================");
    }

    public int getNombreTotalDocuments() {
        return catalogue.size();
    }

    public int getNombreDocumentsDisponibles() {
        int count = 0;
        for (Document doc : catalogue) {
            if (doc.isDisponible()) {
                count++;
            }
        }
        return count;
    }

    public int getNombreUtilisateurs() {
        return utilisateurs.size();
    }

    public void afficherStatistiques() {
        System.out.println("\n========== STATISTIQUES ==========");
        System.out.println("Nombre total de documents: " + getNombreTotalDocuments());
        System.out.println("Documents disponibles: " + getNombreDocumentsDisponibles());
        System.out.println("Documents empruntés: " + (getNombreTotalDocuments() - getNombreDocumentsDisponibles()));
        System.out.println("Nombre d'utilisateurs: " + getNombreUtilisateurs());
        System.out.println("Emprunts en cours: " + empruntsEnCours.size());
        System.out.println("Total emprunts (historique): " + historiqueEmprunts.size());
        System.out.println("==================================");
    }

    public String getNomBibliotheque() {
        return nomBibliotheque;
    }

    public void setNomBibliotheque(String nomBibliotheque) {
        this.nomBibliotheque = nomBibliotheque;
    }

    public ArrayList<Document> getCatalogue() {
        return catalogue;
    }

    public void setCatalogue(ArrayList<Document> catalogue) {
        this.catalogue = catalogue;
    }

    public ArrayList<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    public void setUtilisateurs(ArrayList<Utilisateur> utilisateurs) {
        this.utilisateurs = utilisateurs;
    }

    public ArrayList<Emprunt> getEmpruntsEnCours() {
        return empruntsEnCours;
    }

    public void setEmpruntsEnCours(ArrayList<Emprunt> empruntsEnCours) {
        this.empruntsEnCours = empruntsEnCours;
    }

    public ArrayList<Emprunt> getHistoriqueEmprunts() {
        return historiqueEmprunts;
    }

    public void setHistoriqueEmprunts(ArrayList<Emprunt> historiqueEmprunts) {
        this.historiqueEmprunts = historiqueEmprunts;
    }
}
