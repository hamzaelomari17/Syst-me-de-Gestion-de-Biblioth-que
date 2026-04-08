import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class RetourEnRetardException extends Exception{
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    private int joursRetard;
    private double amende;

    public RetourEnRetardException(LocalDate dateRetourPrevue,LocalDate dateRetourEffective){
        super("Retour en retard de : "+ ChronoUnit.DAYS.between(dateRetourPrevue,dateRetourEffective));
        this.dateRetourEffective=dateRetourEffective;
        this.dateRetourPrevue=dateRetourPrevue;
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

    public int getJoursRetard() {
        return joursRetard;
    }

    public void setJoursRetard(int joursRetard) {
        this.joursRetard = joursRetard;
    }

    public double getAmende() {
        return amende;
    }

    public void setAmende(double amende) {
        this.amende = amende;
    }
}