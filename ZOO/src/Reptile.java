import java.time.LocalDate;

public class Reptile extends Animal implements Carnivore, Herbivore {
    private boolean venimeux;

    public Reptile( String nom, LocalDate dateNaissance, boolean venimeux) {
        super( nom, dateNaissance);
        this.venimeux = venimeux;
    }

    public boolean getVenimeux() {
        return venimeux;
    }

    public void setVenimeux(boolean venimeux) {
        this.venimeux = venimeux;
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
        System.out.println("Venimeux : " + venimeux);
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

