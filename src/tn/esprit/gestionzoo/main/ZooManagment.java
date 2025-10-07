package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

import java.util.Scanner;

class ZooManagement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String zooName;

        do {
            System.out.print("Enter the zoo name: ");
            zooName = input.nextLine().trim();
            if (zooName.isEmpty()) {
                System.out.println("Enter a valid zoo name!");
            }
        } while (zooName.isEmpty());

        Zoo myZoo = new Zoo(zooName, "Tunis");

        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tiger = new Animal("Felidae", "tiger", 5, true);

        myZoo.addAnimal(lion);
        myZoo.addAnimal(tiger);

        myZoo.displayZoo();
        myZoo.displayAnimal();

        int index1 = myZoo.searchAnimal(lion);
        System.out.println("Lion index: " + index1);

        Animal lion2 = new Animal("Felidae", "Lion", 5, true);
        boolean added = myZoo.addAnimal(lion2);
        System.out.println("Trying to add Lion2 again: " + added);

        boolean removed = myZoo.removeAnimal(lion);
        System.out.println("Lion removed: " + removed);

        if (myZoo.isZooFull()) {
            System.out.println("The zoo is full.");
        } else {
            System.out.println("There is space in the zoo.");
        }

        Zoo zoo2 = new Zoo("Another tn.esprit.gestionzoo.entities.Zoo", "CityB");
        zoo2.addAnimal(new Animal("Canidae", "Wolf", 4, true));

        Zoo biggerZoo = myZoo.comparerZoo(myZoo, zoo2);
        System.out.println("tn.esprit.gestionzoo.entities.Zoo with more animals: " + biggerZoo.name);
        Aquatic a1 = new Aquatic();
        Dolphin d1 = new Dolphin();
        Penguin p1 = new Penguin();

        Dolphin d2 = new Dolphin("Flippy", 5, "Ocean", 25.5f);
        Penguin p2 = new Penguin("Pingo", 3, "Antarctica", 12.3f);
        Terrestrial t1 = new Terrestrial("Lion", 7, 4);

        System.out.println(d2);
        System.out.println(p2);
        System.out.println(t1);

        System.out.println("\n--- Swimming Test ---");
        a1.swim();
        d2.swim();
        p2.swim();
        input.close();
    }
}
