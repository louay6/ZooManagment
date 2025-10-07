package zoo;

public class Penguin extends Aquatic {
    private float swimmingDepth;

    public Penguin() {}

    public Penguin(String name, int age, String habitat, float swimmingDepth) {
        super(name, age, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth) {
        this.swimmingDepth = swimmingDepth;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Penguin{" +
                "swimmingDepth=" + swimmingDepth +
                '}';
    }
}
