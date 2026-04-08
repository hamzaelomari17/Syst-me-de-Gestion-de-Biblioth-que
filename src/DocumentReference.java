import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DocumentReference extends Document implements Consultable {
    private String typeReference;
    private int volume;
    private boolean enConsultation;
    private String consultantActuel;
    private LocalDateTime dateConsultation;

    public DocumentReference(String titre, String auteur, String ISBN , String typeReference, int volume) {
        super(titre, auteur, ISBN);
        this.typeReference = typeReference;
        this.volume = volume;
        this.enConsultation=false;
    }

    @Override
    public void consulterSurPlace(String nomConsultant) throws LivreIndisponibleException{
        if(estEnConsultation()){
            throw new LivreIndisponibleException(getTitre(),"Deja en consultation par "+getConsultantActuel());
        }
        this.enConsultation=true;
        this.consultantActuel=nomConsultant;
        this.dateConsultation=LocalDateTime.now();
        System.out.println("Document "+getTitre()+" est en consultation par :"+nomConsultant+" Le "+LocalDate.now());
    }

    @Override
    public String getInfoConsultation() {
        if(dateConsultation == null){
            return "Aucune Consultation enregistrée";
        }
        return "Dernier consultant: " + consultantActuel + " ; Date: " + dateConsultation.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Override
    public boolean estEnConsultation() {
        return enConsultation;
    }

    public void terminerConsultation() {
        if(!enConsultation){
            System.out.println(getTitre()+" n'est pas en Consultation ");
            return;
        }
        this.enConsultation=false;
        System.out.println(getTitre()+" est termine la consultation ");
    }

    @Override
    public String getTypeDocument() {
        return "Ce Document est un document Reference ";
    }

    @Override
    public void afficherDettails() {
        System.out.println("___________Document Reference : _____");
        System.out.println(super.getInfoBase());
        System.out.println("Type Reference : "+typeReference);
        System.out.println("Volume :  "+this.volume);
    }

    public String getTypeReference() {
        return typeReference;
    }

    public void setTypeReference(String typeReference) {
        this.typeReference = typeReference;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean isEnConsultation() {
        return enConsultation;
    }

    public void setEnConsultation(boolean enConsultation) {
        this.enConsultation = enConsultation;
    }

    public String getConsultantActuel() {
        return consultantActuel;
    }

    public void setConsultantActuel(String consultantActuel) {
        this.consultantActuel = consultantActuel;
    }

    public LocalDateTime getDateConsultation() {
        return dateConsultation;
    }

    public void setDateConsultation(LocalDateTime dateConsultation) {
        this.dateConsultation = dateConsultation;
    }
}
