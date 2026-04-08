import java.time.LocalDate;
import java.time.LocalDateTime;

public class Revue extends Document implements Empruntable{
    private int numeroEdition;
    private String mois;
    private int annee;

    final static int DUREE_EMPRUNT_JOURS=7;

    public Revue(){

    }

    public Revue(String titre, String auteur, String ISBN, int numeroEdition, String mois, int annee) {
        super(titre, auteur, ISBN);
        this.numeroEdition = numeroEdition;
        this.mois = mois;
        this.annee = annee;
    }

    @Override
    public String getTypeDocument() {
        return "Revue";
    }

    @Override
    public void afficherDettails() {
        System.out.println(super.getInfoBase());
        System.out.println("numero d'edition :"+this.numeroEdition);
        System.out.println("mois : "+this.mois);
        System.out.println("annes : "+this.annee);
        System.out.println("Duree emprunt : "+DUREE_EMPRUNT_JOURS);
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
        System.out.println("Revue "+getTitre()+" emprunté par "+nomEmprunteur+", à retourner le "+LocalDate.now()+" date de retoure prevue est : "+getDateRetourPrevue());
    }
    public LocalDate getDateRetourPrevue(){
        return LocalDate.now().plusDays(DUREE_EMPRUNT_JOURS);
    }
    @Override
    public void retourner(LocalDate dateRetour) {
        setDisponible(true);
        System.out.println("Revue "+getTitre()+" Retourner par "+getEmprunteur()+" Le : "+dateRetour);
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
}
