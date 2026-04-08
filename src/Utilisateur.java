import java.time.LocalDate;
import java.util.ArrayList;

public class Utilisateur {
    private String nom;
    private String prenom;
    private String numeroMembre;
    private LocalDate dateInscription;
    ArrayList<Emprunt> empruntsEnCours;
    ArrayList<Emprunt> historiqueEmprunts;
    ArrayList<Double> amendes;

    private final static int LIMITE_EMPRUNTS=5;

    public Utilisateur(String nom,String prenom,String numeroMembre) {
        this.nom=nom;
        this.prenom=prenom;
        this.numeroMembre=numeroMembre;
        dateInscription=LocalDate.now();
        empruntsEnCours=new ArrayList<>();
        historiqueEmprunts=new ArrayList<>();
        amendes=new ArrayList<>();
    }

    public void ajouterEmprunt(Emprunt emprunt) throws LimiteEmpruntDepasseeException{
        if(empruntsEnCours.size()>LIMITE_EMPRUNTS){
            throw new LimiteEmpruntDepasseeException(getNom()+" "+getPrenom(),LIMITE_EMPRUNTS,empruntsEnCours.size());
        }
        else{
            empruntsEnCours.add(emprunt);
            historiqueEmprunts.add(emprunt);
        }
    }

    public void retirerEmprunt(Emprunt emprunt){
        empruntsEnCours.remove(emprunt);
    }

    public void ajouterAmende(double montant){
        amendes.add(montant);
    }

    public double getTotalAmendes(){
        double somme=0;
        for (double i : amendes){
            somme+=i;
        }
        return somme;
    }

    public int getNombreEmpruntsEnCours(){
        return empruntsEnCours.size();
    }

    public void afficherInfos(){
        System.out.println("nom : "+this.nom);
        System.out.println("prenom : "+this.prenom);
        System.out.println("numero de membre : "+this.numeroMembre);
        System.out.println("date inscription : "+this.dateInscription);
        System.out.println("nombre emprunts en cours : "+getNombreEmpruntsEnCours());
    }

    public void afficherHistorique(){
        System.out.println("L'historique d'emprunts : ");
        for (Emprunt e: historiqueEmprunts){
            e.afficherDetails();
        }
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumeroMembre() {
        return numeroMembre;
    }

    public void setNumeroMembre(String numeroMembre) {
        this.numeroMembre = numeroMembre;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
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

    public ArrayList<Double> getAmendes() {
        return amendes;
    }

    public void setAmendes(ArrayList<Double> amendes) {
        this.amendes = amendes;
    }
}
