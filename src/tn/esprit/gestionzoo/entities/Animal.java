package tn.esprit.gestionzoo.entities;

class Animal {

    protected String family;
    protected String name;
    protected int age;
    protected boolean isMammal;


    public Animal(String family, String name, int age, boolean isMammal) {
        Zoo zoo = new Zoo();
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }
    Animal(){}


    public String getFamily() {
        return family;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isMammal() {
        return isMammal;
    }

    public void setAge(String family)
        {
        if(this.age<0){
            this.age=0;
        }
        else{
            this.age=age;
        }



    }
    void displayAnimal() {
        System.out.println("tn.esprit.gestionzoo.entities.Animal: " + name + " | Family: " + family +
                " | Age: " + age + " | Mammal: " + isMammal);
    }
}
