public class LimiteEmpruntDepasseeException extends Exception {
    private int limiteMaximale;
    private int empruntsActuels;
    private String nomUtilisateur;
    public LimiteEmpruntDepasseeException(String nomUtilisateur,int limiteMaximale,int empruntsActuels) {
        super(nomUtilisateur+"est deppaser la limite d'emrunts qui est :"+limiteMaximale);
        this.limiteMaximale=limiteMaximale;
        this.empruntsActuels=empruntsActuels;
        this.nomUtilisateur=nomUtilisateur;
    }

    public int getLimiteMaximale(){
        return limiteMaximale;
    }

    public int getEmpruntsActuels(){
        return empruntsActuels;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }
}