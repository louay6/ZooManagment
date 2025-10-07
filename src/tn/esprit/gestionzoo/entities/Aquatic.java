package zoo;

public class Aquatic extends Animal {
    protected String habitat;

    public Aquatic() {}

    public Aquatic(String name, int age, String habitat) {
        super(name, age);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Aquatic{" +
                "habitat='" + habitat + '\'' +
                '}';
    }
}
