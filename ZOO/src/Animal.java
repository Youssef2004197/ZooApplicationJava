import java.time.LocalDate;

public abstract class Animal {
    private static int compteurId = 1;
    private int id;
    private String nom;
    private LocalDate dateNaissance;

    public Animal(String nom, LocalDate dateNaissance) {
        this.id = compteurId++;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public int calculAge() {
        int anneeActuelle = LocalDate.now().getYear();
        int anneeNaissance = dateNaissance.getYear();
        int moisActuel = LocalDate.now().getMonthValue();
        int moisNaissance = dateNaissance.getMonthValue();
        int jourActuel = LocalDate.now().getDayOfMonth();
        int jourNaissance = dateNaissance.getDayOfMonth();

        int age = anneeActuelle - anneeNaissance;
        if (moisActuel < moisNaissance || (moisActuel == moisNaissance && jourActuel < jourNaissance)) {
            age--;
        }

        return age;
    }
    public abstract void crier();
    public abstract void manger();
    public abstract void afficherInfos();
}
