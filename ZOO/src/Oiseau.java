import java.time.LocalDate;

public class Oiseau extends Animal implements Carnivore, Herbivore {
    private double envergure;

    public Oiseau( String nom, LocalDate dateNaissance, double envergure) {
        super( nom, dateNaissance);
        this.envergure = envergure;
    }

    public double getEnvergure() {
        return envergure;
    }

    public void setEnvergure(double envergure) {
        this.envergure = envergure;
    }

    @Override
    public void crier() {
        System.out.println(" fait un cri de "+super.getNom());
    }

    @Override
    public void manger() {
        chasser();
        brouter();
    }

    @Override
    public void afficherInfos() {
        System.out.println("ID : " + super.getId());
        System.out.println("Nom : " + super.getNom());
        System.out.println("Envergure : " + envergure + " m");
        System.out.println("Âge : " + super.calculAge() + " ans");
        manger();
        crier();
    }

    @Override
    public void chasser() {
        System.out.println(super.getNom() + " chasse sa proie !");
    }

    @Override
    public void brouter() {
        System.out.println(super.getNom() + " broute de la végétation !");
    }
}
