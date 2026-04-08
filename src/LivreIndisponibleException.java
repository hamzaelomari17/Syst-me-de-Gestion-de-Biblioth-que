public class LivreIndisponibleException extends RuntimeException {
    String titreLivre;
    String raison;
    public LivreIndisponibleException(String titreLivre,String raison){
        super(titreLivre+" est indisponible : "+raison);
        this.titreLivre=titreLivre;
        this.raison=raison;
    }
    public String getTitreLivre(){
        return titreLivre;
    }
    public String getRaison(){
        return raison;
    }
}
