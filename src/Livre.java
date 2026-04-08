import java.time.LocalDate;
import java.time.LocalDateTime;

public class Livre extends Document implements Empruntable{
    private int nombrePages;
    private String editeur;
    private String genre;

    final static int DUREE_EMPRUNT_JOURS=21;

    public Livre(){
        super();
    }

    public Livre(String titre, String auteur, String ISBN,int nombrePages,String editeur,String genre) {
        super(titre, auteur, ISBN);
        this.nombrePages=nombrePages;
        this.editeur=editeur;
        this.genre=genre;
    }

    @Override
    public String getTypeDocument() {
        return "Livre ";
    }

    @Override
    public void afficherDettails() {
        System.out.println(super.getInfoBase());
        System.out.println("nombre de pages : "+this.nombrePages);
        System.out.println("editeur : "+this.editeur);
        System.out.println("genre : "+this.genre);
        System.out.println("Duree Emprunt :"+DUREE_EMPRUNT_JOURS);
    }

    @Override
    public void emprunter(String nomEmprunteur) throws LivreIndisponibleException {
        if(!isDisponible()){
            throw new LivreIndisponibleException(getTitre()," Deja emprunter par "+getEmprunteur());
        }
        setDisponible(false);
        setEmprunteur(nomEmprunteur);
        setDateEmprunt(LocalDate.now());
        setDateRetourPrevue(LocalDate.now().plusDays(DUREE_EMPRUNT_JOURS));
        System.out.println("Livre "+getTitre()+" emprunté par "+nomEmprunteur+" le "+LocalDate.now()+" date de retoure prevue est : "+getDateRetourPrevue());
    }

    public LocalDate getDateRetourPrevue(){
        return LocalDate.now().plusDays(DUREE_EMPRUNT_JOURS);
    }

    @Override
    public void retourner(LocalDate dateRetour) {
        setDisponible(true);
        System.out.println("Livre "+getTitre()+" retourner par "+this.getEmprunteur()+" Le : "+dateRetour);
        setEmprunteur(null);
        setDateEmprunt(null);
        setDateRetourPrevue(null);
    }

    @Override
    public boolean estDisponible() {
        return isDisponible();
    }

    @Override
    public int getDureeEmpruntMaximale() {
        return DUREE_EMPRUNT_JOURS;
    }

    public long getNombrePages() {
        return nombrePages;
    }

    public void setNombrePages(int nombrePages) {
        this.nombrePages = nombrePages;
    }

    public String getEditeur() {
        return editeur;
    }

    public void setEditeur(String editeur) {
        this.editeur = editeur;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
