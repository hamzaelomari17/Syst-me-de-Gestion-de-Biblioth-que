import java.time.LocalDate;

public interface Empruntable {
    public void emprunter(String nomEmprunteur) throws LivreIndisponibleException;
    public void retourner(LocalDate dateRetour);
    public boolean estDisponible();
    public int getDureeEmpruntMaximale();
}
