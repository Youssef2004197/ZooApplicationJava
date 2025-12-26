import java.time.LocalDate;
import java.util.Scanner;

public class MenuZoo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Zoo zoo = new Zoo();
        boolean quitter = false;

        while (!quitter) {
            System.out.println("\n----- MENU ZOO -----");
            System.out.println("1. Ajouter un enclos");
            System.out.println("2. Ajouter un animal");
            System.out.println("3. Déplacer un animal");
            System.out.println("4. Supprimer un animal");
            System.out.println("5. Afficher tous les animaux");
            System.out.println("6. Rechercher un animal par ID");
            System.out.println("7. Quitter");

            int choix ;
            while(true){
                System.out.print("Choisissez une option : ");
                if(!sc.hasNextInt()){
                    System.out.println("Saisie invalide .");
                    sc.nextLine();
                    continue;
                }
                choix=sc.nextInt();
                sc.nextLine();
                break ;
            }

            switch (choix) {
                case 1:
                    System.out.print("Nom de l'enclos : ");
                    String nomEnclos = sc.nextLine();

                    int capacite;
                    while (true) {
                        System.out.print("Capacité max : ");
                        if (!sc.hasNextInt()) {
                            System.out.println("Saisie invalide. Entrez un entier !");
                            sc.nextLine();
                            continue;
                        }
                        capacite = sc.nextInt();
                        sc.nextLine();
                        break;
                    }

                    double superficie;
                    while (true) {
                        System.out.print("Superficie : ");

                        if (!sc.hasNextDouble()) {
                            System.out.println("Saisie invalide. Entrez un nombre !");
                            sc.nextLine();
                            continue;
                        }

                        superficie = sc.nextDouble();
                        sc.nextLine();
                        break;
                    }

                    System.out.print("Localité : ");
                    String localite = sc.nextLine();

                    Enclos e = new Enclos(nomEnclos, capacite, superficie, localite);
                    zoo.ajouterEnclos(e);
                    System.out.println("Enclos ajouté !");
                    break;


                case 2:
                    System.out.print("Nom de l'animal : ");
                    String nomAnimal = sc.nextLine();


                    System.out.print("Date de naissance (YYYY-MM-DD) : ");
                    LocalDate date = LocalDate.parse(sc.nextLine());

                    System.out.print("Type d'animal (Mammifere/Oiseau/Reptile) : ");
                    String type = sc.nextLine();

                    System.out.print("Nom de l'enclos : ");
                    String enclosNom = sc.nextLine();

                    Animal animal = null;

                    if (type.equalsIgnoreCase("Mammifere")) {

                        System.out.print("Espèce (carnivore/herbivore) : ");
                        String espece = sc.nextLine();

                        animal = new Mammifere( nomAnimal, date, espece);
                    }

                    else if (type.equalsIgnoreCase("Oiseau")) {

                        double envergure;
                        while (true) {
                            System.out.print("Envergure : ");

                            if (!sc.hasNextDouble()) {
                                System.out.println("Saisie invalide. Entrez un nombre !");
                                sc.nextLine();
                                continue;
                            }

                            envergure = sc.nextDouble();
                            sc.nextLine();
                            break;
                        }

                        animal = new Oiseau(nomAnimal, date, envergure);
                    }

                    else if (type.equalsIgnoreCase("Reptile")) {

                        boolean venimeux;
                        while (true) {
                            System.out.print("Venimeux (true/false) : ");

                            if (!sc.hasNextBoolean()) {
                                System.out.println("Saisie invalide. Tapez true ou false !");
                                sc.nextLine();
                                continue;
                            }

                            venimeux = sc.nextBoolean();
                            sc.nextLine();
                            break;
                        }

                        animal = new Reptile( nomAnimal, date, venimeux);
                    }

                    try {
                        zoo.getEnclos().get(enclosNom).ajouterAnimal(animal);
                        System.out.println("Animal ajouté !");
                    } catch (EnclosPleinException exception) {
                        System.out.println(exception);
                    }

                    break;

                case 3:
                    int idAnimal ;
                    while (true) {
                        System.out.print("ID de l'animal à déplacer : ");

                        if (!sc.hasNextInt()) {
                            System.out.println("Saisie invalide. Tapez un entier !");
                            sc.nextLine();
                            continue;
                        }

                        idAnimal = sc.nextInt();
                        sc.nextLine();
                        break;
                    }
                    System.out.print("Enclos source : ");
                    String source = sc.nextLine();
                    System.out.print("Enclos destination : ");
                    String destination = sc.nextLine();
                    try {
                        zoo.deplacerAnimal(idAnimal, source, destination);
                        System.out.println("Animal déplacé !");
                    } catch (Exception exception) {
                        System.out.println(exception);
                    }
                    break;

                case 4:
                    System.out.print("Nom de l'animal à supprimer : ");
                    String nomS = sc.nextLine();
                    System.out.print("Enclos : ");
                    String encloS = sc.nextLine();

                    Enclos es = zoo.getEnclos().get(encloS);

                    if (es == null) {
                        System.out.println("Enclos non trouvé !");
                        break;
                    }

                    try {
                        Animal sup = null;
                        for (Animal a : es.getAnimaux()) {
                            if (a.getNom().equalsIgnoreCase(nomS)) {
                                sup = a;
                                break;
                            }
                        }

                        if (sup == null) {
                            throw new AnimalNonTrouveException();
                        }

                        es.enleverAnimal(sup);
                        System.out.println("Animal supprimé !");

                    } catch (AnimalNonTrouveException exception) {
                        System.out.println(exception);
                    }

                    break;


                case 5:
                    zoo.afficherTousLesAnimaux();
                    break;

                case 6:
                    int idRecherche ;
                    while (true) {
                        System.out.print("ID de l'animal à recherché : ");

                        if (!sc.hasNextInt()) {
                            System.out.println("Saisie invalide. Tapez un entier !");
                            sc.nextLine();
                            continue;
                        }

                        idRecherche = sc.nextInt();
                        sc.nextLine();
                        break;
                    }
                    sc.nextLine();
                    boolean trouve = false;
                    for (Enclos en : zoo.getEnclos().values()) {
                        for (Animal a : en.getAnimaux()) {
                            if (a.getId() == idRecherche) {
                                a.afficherInfos();
                                trouve = true;
                                break;
                            }
                        }
                        if (trouve) break;
                    }
                    if (!trouve) System.out.println("Animal non trouvé !");
                    break;

                case 7:
                    quitter = true;
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Option invalide !");
            }
        }

        sc.close();
    }
}
