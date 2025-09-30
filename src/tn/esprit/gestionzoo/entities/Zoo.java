package tn.esprit.gestionzoo.entities;

public class Zoo {
    protected Animal[] animals;
    protected String name;
    protected String city;
    protected final int nbrCages = 25;
    protected int compteur;

    public Zoo(String name, String city) {
        this.animals = new Animal[nbrCages];
        this.name = name;
        this.city = city;
        this.compteur = 0;
    }
    public String getName() {
        return name;
    }

    public int getCompteur() {
        return compteur;
    }
    public void setName(int compteur) {
        if(this.name == null) {
            this.name="zoo name vide";
        }
        else {
            this.name=name;
        }

        }


    Zoo() {
        this.animals = new Animal[nbrCages];
        this.compteur = 0;
    }

    void displayZoo() {
        System.out.println("tn.esprit.gestionzoo.entities.Zoo: " + name + " located in " + city + ", with " + nbrCages + " cages.");
    }

    boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            return false;
        }
        for (int i = 0; i < compteur; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return false;
            }
 {
                return false;
            }
        }
        animals[compteur] = animal;
        compteur++;
        return true;
    }


    void displayAnimal() {
        if (compteur == 0) {
            System.out.println("no animals");
        } else {
            for (int i = 0; i < compteur; i++) {
                animals[i].displayAnimal();
            }
        }
    }

    int searchAnimal(Animal animal) {
        for (int i = 0; i < compteur; i++) {
            if (animals[i].equals(animal)) {
                return i;
            }
        }
        return -1;
    }

    boolean removeAnimal(Animal animal) {
        for (int i = 0; i < compteur; i++) {
            if (animals[i].equals(animal)) {
                for (int j = i; j < compteur - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[compteur - 1] = null;
                compteur--;
                return true;
            }
        }
        return false;
    }

    boolean isZooFull() {
        return compteur >= nbrCages;
    }

    Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.compteur >= z2.compteur) {
            return z1;
        } else {
            return z2;
        }
    }
}
