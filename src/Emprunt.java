import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;

public class Emprunt {
    private Document document;
    private Utilisateur utilisateur;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    private boolean estTermine;

    public Emprunt(Document document, Utilisateur utilisateur, int dureeJour){
        this.document=document;
        this.utilisateur=utilisateur;
        this.dateEmprunt=LocalDate.now();
        this.dateRetourPrevue=dateEmprunt.plusDays(dureeJour);
        this.dateRetourEffective=null;
        this.estTermine=false;
    }

    public void terminerEmprunt(LocalDate dateRetour) throws RetourEnRetardException{
        if(dateRetour.isAfter(dateRetourPrevue)){
            throw new RetourEnRetardException(dateRetourPrevue, dateRetour);
        }
        this.dateRetourEffective = dateRetour;
        this.estTermine = true;
    }

    public long calculerRetard(){
        if(dateRetourEffective == null || dateRetourEffective.isBefore(dateRetourPrevue)){
            return 0;
        }
        return ChronoUnit.DAYS.between(dateRetourPrevue, dateRetourEffective);
    }

   public boolean estEnRetard(){
       return ChronoUnit.DAYS.between(LocalDate.now(), dateRetourPrevue) < 0;
   }

   public void afficherDetails(){
        document.afficherDettails();
        utilisateur.afficherInfos();
        System.out.println("date Emprunt"+dateEmprunt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("date Retour Prevue"+dateRetourPrevue.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
       System.out.println("date Retour Effective: " + (dateRetourEffective != null ? dateRetourEffective.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "Non encore retourne"));
   }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public void setDateRetourPrevue(LocalDate dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public LocalDate getDateRetourEffective() {
        return dateRetourEffective;
    }

    public void setDateRetourEffective(LocalDate dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }

    public boolean isEstTermine() {
        return estTermine;
    }

    public void setEstTermine(boolean estTermine) {
        this.estTermine = estTermine;
    }
}
