import java.time.LocalDate;

public class Mammifere extends Animal implements Carnivore, Herbivore {
    private String espece;

    public Mammifere(String nom, LocalDate dateNaissance, String espece) {
        super( nom, dateNaissance);
        this.espece = espece;
    }
    public String getEspece() {
        return espece;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    @Override
    public void crier() {
        System.out.println(" fait un cri de "+super.getNom());
    }

    @Override
    public void manger() {
        if (espece.equalsIgnoreCase("carnivore")) {
            chasser();
        } else if (espece.equalsIgnoreCase("herbivore")) {
            brouter();
        }
    }

    @Override
    public void afficherInfos() {
        System.out.println("ID : " + super.getId());
        System.out.println("Nom : " + super.getNom());
        System.out.println("Espèce : " + espece);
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
