import java.time.LocalDate;

public abstract class Document {
    private String titre;
    private String auteur;
    private String ISBN;
    private LocalDate dateAcquisition;
    private boolean disponible;
    private String emprunteur;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;

    public Document(){

    }

    public Document(String titre,String auteur,String ISBN){
        this.titre=titre;
        this.auteur=auteur;
        this.ISBN=ISBN;
        this.disponible=true;
        this.dateAcquisition=LocalDate.now();
    }

    public abstract String getTypeDocument();
    public abstract void afficherDettails();

    public String getInfoBase(){
        return  "titre : "+this.titre+
                "\nauteur : "+this.auteur+
                "\n ISBN : "+this.ISBN+
                "\n dateAcquisition : " +this.dateAcquisition+
                "\n emprunteur : " +this.emprunteur;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public LocalDate getDateAcquisition() {
        return dateAcquisition;
    }

    public void setDateAcquisition(LocalDate dateAcquisition) {
        this.dateAcquisition = dateAcquisition;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getEmprunteur() {
        return emprunteur;
    }

    public void setEmprunteur(String emprunteur) {
        this.emprunteur = emprunteur;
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

    @Override
    public String toString() {
        return "Document{" +
                "titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", dateAcquisition=" + dateAcquisition +
                ", disponible=" + disponible  +
                ", emprunteur='" + emprunteur + '\'' +
                ", dateEmprunt=" + dateEmprunt +
                ", dateRetourPrevue=" + dateRetourPrevue +
                '}';
    }
}
