import java.util.ArrayList;

public class Enclos {
    private String nom;
    private int capaciteMax;
    private ArrayList<Animal> animaux;
    private double superficie;
    private String localite;

    public Enclos(String nom, int capaciteMax, double superficie, String localite) {
        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.superficie = superficie;
        this.localite = localite;
        this.animaux = new ArrayList<>();
    }

    public boolean estPlein() {
        return animaux.size() >= capaciteMax;
    }

    public void ajouterAnimal(Animal a) throws EnclosPleinException {
        if (estPlein()) {
            throw new EnclosPleinException();
        }
        animaux.add(a);
    }

    public void enleverAnimal(Animal a) {
        animaux.remove(a);
    }


    public String getNom() {
        return nom;
    }

    public int getCapaciteMax() {
        return capaciteMax;
    }

    public ArrayList<Animal> getAnimaux() {
        return animaux;
    }

    public double getSuperficie() {
        return superficie;
    }

    public String getLocalite() {
        return localite;
    }
}
