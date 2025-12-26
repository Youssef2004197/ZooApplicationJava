import java.util.HashMap;

public class Zoo {
    private HashMap<String, Enclos> enclos;

    public Zoo() {
        enclos = new HashMap<>();
    }

    public void ajouterEnclos(Enclos e) {
        enclos.put(e.getNom(), e);
    }

    public void deplacerAnimal(int idAnimal, String nomEnclosSource, String nomEnclosDest)
            throws AnimalNonTrouveException, DeplacementImpossibleException, EnclosPleinException {

        Enclos source = enclos.get(nomEnclosSource);
        Enclos dest = enclos.get(nomEnclosDest);
        if (dest.estPlein()) {
            throw new EnclosPleinException();
        }

        if (source == null || dest == null) {
            throw new DeplacementImpossibleException();
        }

        Animal animal = null;
        for (Animal a : source.getAnimaux()) {
            if (a.getId() == idAnimal) {
                animal = a;
                break;
            }
        }

        if (animal == null) {
            throw new AnimalNonTrouveException();
        }

        source.enleverAnimal(animal);
        dest.ajouterAnimal(animal);
    }


    public void afficherTousLesAnimaux() {
        for (Enclos e : enclos.values()) {
            System.out.println("Enclos : " + e.getNom());
            System.out.println("---------------");
            for (Animal a : e.getAnimaux()) {
                a.afficherInfos();
                System.out.println("---------------");
            }
        }
    }
    public HashMap<String, Enclos> getEnclos() {
        return enclos;
    }

}

